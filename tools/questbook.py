#!/usr/bin/env python3
"""Narzędzie do książki z questami. Zasady: docs/questbook.pl.md

  python3 tools/questbook.py check [rozdział ...] [--data FOLDER]
  python3 tools/questbook.py outline PLIK.snbt
  python3 tools/questbook.py find TEKST --data FOLDER
"""
import argparse
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
QUESTS = ROOT / "config/ftbquests/quests"

# nazwa pliku: (numer, grupa)
CHAPTERS = {
    "start": (1, 1), "jedzenie": (2, 1), "budowanie": (3, 1),
    "create": (4, 2), "immersive_engineering": (5, 2), "mekanism": (6, 2),
    "pneumaticcraft": (7, 2), "ae2": (8, 2), "automatyzacja": (9, 2),
    "magia": (10, 3), "swiat_i_walka": (11, 3), "kolonie": (12, 3),
    "statki": (13, 3), "wymiary": (14, 3), "kosmos": (15, 3),
    "trofea": (16, 4),
}
# Kolekcja: wszystkie questy są dostępne od razu, a środkowy zależy od każdego z nich.
COLLECTIONS = {"trofea"}
TASKS = {"item", "checkmark", "kill", "dimension", "advancement"}
MAX_REWARD = 32
PLACEHOLDER = "Ten rozdział jest jeszcze pisany."


class SnbtError(Exception):
    pass


class Parser:
    """SNBT w odmianie FTB: przecinki między elementami są opcjonalne."""

    def __init__(self, text):
        self.s, self.i = text, 0

    def error(self, message):
        raise SnbtError(f"wiersz {self.s.count(chr(10), 0, self.i) + 1}: {message}")

    def skip(self):
        while self.i < len(self.s) and self.s[self.i] in " \t\r\n,":
            self.i += 1

    def peek(self):
        self.skip()
        if self.i >= len(self.s):
            self.error("niespodziewany koniec pliku")
        return self.s[self.i]

    def string(self):
        quote, out = self.s[self.i], []
        self.i += 1
        while True:
            if self.i >= len(self.s) or self.s[self.i] == "\n":
                self.error("niezamknięty cudzysłów")
            c = self.s[self.i]
            self.i += 1
            if c == "\\":
                out.append({"n": "\n", "t": "\t"}.get(self.s[self.i], self.s[self.i]))
                self.i += 1
            elif c == quote:
                return "".join(out)
            else:
                out.append(c)

    def value(self):
        c = self.peek()
        if c == "{":
            self.i += 1
            out = {}
            while self.peek() != "}":
                key = self.string() if self.s[self.i] in "\"'" else self.word()
                if self.peek() != ":":
                    self.error(f"brak dwukropka po {key!r}")
                self.i += 1
                if key in out:
                    self.error(f"powtórzony klucz {key!r}")
                out[key] = self.value()
            self.i += 1
            return out
        if c == "[":
            self.i += 1
            if re.match(r"[BIL];", self.s[self.i:self.i + 2]):
                self.i += 2
            out = []
            while self.peek() != "]":
                out.append(self.value())
            self.i += 1
            return out
        if c in "\"'":
            return self.string()
        word = self.word()
        if word in ("true", "false"):
            return word == "true"
        if re.fullmatch(r"[-+]?\d+[bslBSL]?", word):
            return int(word.rstrip("bslBSL"))
        if re.fullmatch(r"[-+]?(\d+\.?\d*|\.\d+)([eE][-+]?\d+)?[dfDF]?", word):
            return float(word.rstrip("dfDF"))
        self.error(f"nieznana wartość {word!r} (tekst musi być w cudzysłowie)")

    def word(self):
        m = re.compile(r"[A-Za-z0-9_.+-]+").match(self.s, self.i)
        if not m:
            self.error(f"nieoczekiwany znak {self.s[self.i]!r}")
        self.i = m.end()
        return m[0]


def load(path):
    p = Parser(Path(path).read_text(encoding="utf-8"))
    out = p.value()
    p.skip()
    if p.i != len(p.s):
        p.error("tekst po końcu pliku")
    return out


def item_id(value):
    return value.get("id", "") if isinstance(value, dict) else value


def table(folder, name):
    return [l.split("\t") for l in (folder / name).read_text(encoding="utf-8").splitlines()]


# FTB Library pokazuje cały wiersz jako czerwony błąd, gdy trafi na zły znak & albo {.
BAD_FORMAT = re.compile(r"(?<!\\)[&§](?!#[0-9A-Fa-f]{6}|[0-9a-fk-or])|(?<!\\)\{")


def check_text(texts, where, errors):
    for t in texts:
        if isinstance(t, str) and not re.fullmatch(r"\{(@pagebreak|image:[^{}]+)\}", t) and BAD_FORMAT.search(t):
            errors.append(f"{where}: zwykły znak & lub {{ zapisz jako \\\\& lub \\\\{{ w {t!r}")


class Data:
    def __init__(self, folder):
        self.items = {r[0]: r[1:] for r in table(folder, "items.tsv")}
        self.recipes, self.loot = {}, {}
        for item, kind, recipe in table(folder, "recipes.tsv"):
            self.recipes.setdefault(item, []).append((kind, recipe))
        for item, loot in table(folder, "loot.tsv"):
            self.loot.setdefault(item, []).append(loot)
        self.tags = {}
        for tag, item in table(folder, "tags.tsv"):
            self.tags.setdefault(tag, set()).add(item)
        self.entities, self.dimensions, self.advancements = (
            {r[0] for r in table(folder, n + ".txt")} for n in ("entities", "dimensions", "advancements"))


def check(name, data):
    errors, warnings = [], []
    number, group = CHAPTERS[name]
    prefix = f"51{number:02d}00000000"
    try:
        c = load(QUESTS / "chapters" / f"{name}.snbt")
    except (OSError, SnbtError) as e:
        return [str(e)], [], 0
    for key, want in (("id", prefix + "0000"), ("group", f"510000000000{group:02d}00"),
                      ("order_index", number), ("filename", name)):
        if c.get(key) != want:
            errors.append(f"{key} musi mieć wartość {want!r}, jest {c.get(key)!r}")

    def item(value, where):
        i = item_id(value)
        if i == "itemfilters:tag":
            tag = value.get("tag", {}).get("value") if isinstance(value, dict) else None
            if data and tag not in data.tags:
                errors.append(f"{where}: nie ma tagu {tag!r}")
        elif data and i not in data.items:
            errors.append(f"{where}: nie ma przedmiotu {i!r}")
        return i

    item(c.get("icon", ""), "ikona rozdziału")
    check_text([c.get("title"), *c.get("subtitle", [])], "rozdział", errors)
    quests, seen, deps, places = c.get("quests", []), set(), {}, {}
    for q in quests:
        qid = str(q.get("id", ""))
        where = f"{qid} „{q.get('title', '?')}”"

        def new_id(value, pattern, what):
            if not re.fullmatch(prefix + pattern, str(value)):
                errors.append(f"{where}: {what} ma zły identyfikator {value!r}")
            if value in seen:
                errors.append(f"{where}: powtórzony identyfikator {value!r}")
            seen.add(value)

        new_id(qid, r"(?!00)[0-9A-F]{2}00", "quest")
        if not q.get("title"):
            errors.append(f"{where}: brak tytułu")
        text = q.get("description")
        check_text([q.get("title"), q.get("subtitle"), *(text or []), *(t.get("title") for t in q.get("tasks", []))], where, errors)
        if not isinstance(text, list) or not any(isinstance(t, str) and t.strip() for t in text):
            errors.append(f"{where}: brak opisu")
        elif PLACEHOLDER in text:
            errors.append(f"{where}: został tekst zastępczy")
        elif sum(len(t) for t in text) > 700:
            warnings.append(f"{where}: opis ma ponad 700 znaków")
        if "icon" in q:
            item(q["icon"], where + ", ikona")
        for d in q.get("dependencies", []):
            deps.setdefault(qid, []).append(d)
        x, y = float(q.get("x", 0)), float(q.get("y", 0))
        for (px, py), other in places.items():
            if max(abs(px - x), abs(py - y)) < 1:
                errors.append(f"{where}: nachodzi na {other}")
        places[(x, y)] = where
        if not q.get("tasks"):
            errors.append(f"{where}: brak zadania")
        for t in q.get("tasks", []):
            new_id(t.get("id"), r"(?!00)[0-9A-F]{2}1[0-9A-F]", "zadanie")
            if str(t.get("id"))[:14] != qid[:14]:
                errors.append(f"{where}: zadanie {t.get('id')} ma numer innego questa")
            kind = t.get("type")
            if kind not in TASKS:
                errors.append(f"{where}: niedozwolony typ zadania {kind!r}")
            elif kind == "item":
                if t.get("consume_items"):
                    errors.append(f"{where}: zadanie nie może zabierać przedmiotów")
                i = item(t.get("item", ""), where)
                if data and i in data.items and i not in data.recipes:
                    found = ", ".join(data.loot.get(i, [])[:3])
                    warnings.append(f"{where}: {i} nie ma receptury" + (f", jest w łupach: {found}" if found else " ani łupu") + "; sprawdź ręcznie")
            elif data and kind != "checkmark":
                key, known = {"kill": ("entity", data.entities), "dimension": ("dimension", data.dimensions),
                              "advancement": ("advancement", data.advancements)}[kind]
                if t.get(key) not in known:
                    errors.append(f"{where}: {key} {t.get(key)!r} nie istnieje")
        for r in q.get("rewards", []):
            new_id(r.get("id"), r"(?!00)[0-9A-F]{2}2[1-9A-F]", "nagroda")
            if r.get("type") != "item":
                errors.append(f"{where}: nagrodą może być tylko type: \"item\"")
                continue
            item(r.get("item", ""), where + ", nagroda")
            if not 1 <= r.get("count", 1) <= MAX_REWARD:
                errors.append(f"{where}: nagroda może mieć od 1 do {MAX_REWARD} sztuk")
        if not q.get("rewards"):
            errors.append(f"{where}: brak nagrody")

    ids = {str(q.get("id")) for q in quests}
    done, active = set(), set()

    def visit(i):
        if i in active:
            errors.append(f"{i}: zależności tworzą pętlę")
        elif i not in done:
            active.add(i)
            for d in deps.get(i, []):
                if d in ids:
                    visit(d)
                else:
                    errors.append(f"{i}: zależność {d} nie jest questem z tego rozdziału")
            active.discard(i)
            done.add(i)

    for i in ids:
        visit(i)
    errors += check_lines(quests)
    roots = [q for q in quests if not q.get("dependencies")]
    if name in COLLECTIONS:
        final = quests[0] if quests else {}
        if set(final.get("dependencies", [])) != ids - {final.get("id")}:
            errors.append("pierwszy quest kolekcji musi zależeć od wszystkich pozostałych")
        if final.get("progression_mode") != "linear":
            errors.append("pierwszy quest kolekcji musi mieć progression_mode: \"linear\", inaczej da się go odhaczyć za wcześnie")
    elif len(roots) != 1:
        warnings.append(f"rozdział ma {len(roots)} questów bez zależności, zwykle powinien być jeden")
    return errors, warnings, len(quests)


def check_lines(quests):
    """Linie zależności nie mogą się przecinać ani przechodzić przez ikony innych questów."""
    spot = {q["id"]: (float(q.get("x", 0)), float(q.get("y", 0)), float(q.get("size", 1))) for q in quests}
    name = {q["id"]: f"„{q.get('title', '?')}”" for q in quests}
    lines = [(d, q["id"]) for q in quests for d in q.get("dependencies", []) if d in spot]

    def side(a, b, c):
        return (b[0] - a[0]) * (c[1] - a[1]) - (b[1] - a[1]) * (c[0] - a[0])

    def distance(p, a, b):
        dx, dy = b[0] - a[0], b[1] - a[1]
        length = dx * dx + dy * dy
        t = max(0, min(1, ((p[0] - a[0]) * dx + (p[1] - a[1]) * dy) / length)) if length else 0
        return ((p[0] - a[0] - t * dx) ** 2 + (p[1] - a[1] - t * dy) ** 2) ** 0.5

    errors = []
    for n, (a, b) in enumerate(lines):
        label = f"linia {name[a]} - {name[b]}"
        for i, p in spot.items():
            # Ikona ma promień 0,5; reszta to odstęp, żeby linia jej nie dotykała.
            if i not in (a, b) and distance(p, spot[a], spot[b]) < p[2] / 2 + 0.12:
                errors.append(f"{label} przechodzi przez ikonę {name[i]}")
        for c, d in lines[n + 1:]:
            if {a, b} & {c, d}:
                continue
            pa, pb, pc, pd = spot[a], spot[b], spot[c], spot[d]
            if side(pa, pb, pc) * side(pa, pb, pd) < 0 and side(pc, pd, pa) * side(pc, pd, pb) < 0:
                errors.append(f"{label} przecina linię {name[c]} - {name[d]}")
    return errors


def check_rewards(data):
    """Nagroda nie może sama zaliczyć zadania z questa, którego gracz mógł jeszcze nie zrobić."""
    quests = {}
    for name in CHAPTERS:
        for q in load(QUESTS / "chapters" / f"{name}.snbt").get("quests", []):
            quests[q["id"]] = (name, q)

    def finished(i, out):
        if i in quests and i not in out:
            out.add(i)
            for d in quests[i][1].get("dependencies", []):
                finished(d, out)
        return out

    tasks = []
    for i, (name, q) in quests.items():
        for t in q.get("tasks", []):
            if t.get("type") == "item":
                wanted = item_id(t["item"])
                if wanted == "itemfilters:tag":
                    accepted = data.tags.get(t["item"]["tag"]["value"], set()) if data else set()
                else:
                    accepted = {wanted}
                tasks.append((i, f"{name} „{q.get('title')}”", accepted, t.get("count", 1)))
    errors = []
    for i, (name, q) in quests.items():
        done = finished(i, set())
        for r in q.get("rewards", []):
            for other, where, accepted, count in tasks:
                if other not in done and item_id(r.get("item", "")) in accepted and r.get("count", 1) >= count:
                    errors.append(f"{name} „{q.get('title')}”: nagroda {item_id(r['item'])} sama zalicza zadanie z questa {where}")
    return errors


def cmd_check(args):
    data = Data(Path(args.data)) if args.data else None
    if not data:
        print("Bez --data sprawdzam tylko format, nie przedmioty i receptury.")
    failed = False
    for name in args.chapters or CHAPTERS:
        if name not in CHAPTERS:
            sys.exit(f"Nie ma rozdziału {name!r}. Dostępne: {', '.join(CHAPTERS)}")
        errors, warnings, count = check(name, data)
        failed |= bool(errors)
        print(f"{name}: questów {count}, błędów {len(errors)}, ostrzeżeń {len(warnings)}")
        for line in errors:
            print("  BŁĄD ", line)
        for line in warnings:
            print("  UWAGA", line)
    if not failed:
        errors = check_rewards(data)
        failed = bool(errors)
        for line in errors:
            print("BŁĄD ", line)
    sys.exit(failed)


def cmd_outline(args):
    """Kolejność i przedmioty z rozdziału dowolnej paczki, bez tekstów."""
    quests = load(args.file).get("quests", [])
    names, depth = {}, {}
    by_id = {q["id"]: q for q in quests}
    for q in quests:
        what = [str(item_id(t.get("item", "")) or t.get("entity") or t.get("dimension") or t.get("advancement") or t.get("type")) for t in q.get("tasks", [])]
        names[q["id"]] = " + ".join(what) or "(bez zadania)"

    def level(i, path=()):
        if i not in depth:
            depth[i] = 1 + max((level(d, path + (i,)) for d in by_id[i].get("dependencies", []) if d in by_id and d not in path), default=-1)
        return depth[i]

    for q in sorted(quests, key=lambda q: (level(q["id"]), q.get("y", 0), q.get("x", 0))):
        after = [names[d] for d in q.get("dependencies", []) if d in names]
        print(f"{depth[q['id']]:3}  {names[q['id']]}" + (f"   <- {'; '.join(after)}" if after else ""))


def cmd_find(args):
    data, text = Data(Path(args.data)), args.text.lower()
    for i, names in data.items.items():
        if text in i or any(text in n.lower() for n in names):
            recipes = data.recipes.get(i, [])
            print(i, "|", " | ".join(names), "|", ", ".join(sorted({k for k, _ in recipes})[:4]) or "bez receptury",
                  "| łup: " + ", ".join(data.loot[i][:2]) if i in data.loot else "")


p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
s = p.add_subparsers(required=True)
a = s.add_parser("check"); a.add_argument("chapters", nargs="*"); a.add_argument("--data"); a.set_defaults(run=cmd_check)
a = s.add_parser("outline"); a.add_argument("file"); a.set_defaults(run=cmd_outline)
a = s.add_parser("find"); a.add_argument("text"); a.add_argument("--data", required=True); a.set_defaults(run=cmd_find)
args = p.parse_args()
args.run(args)
