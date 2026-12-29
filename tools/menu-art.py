# Rysuje logo menu głównego i dwa kwadratowe przyciski.  python3 tools/menu-art.py  (z katalogu repo, wymaga Pillow)
import random
from PIL import Image, ImageDraw
OUT='kubejs/assets/custom-menu/textures/gui/'
hx=lambda s:tuple(int(s[i:i+2],16) for i in(0,2,4))+(255,)
F={
'Y':["XX..XX"]*5+["XXXXXX",".XXXX."]+["..XX.."]*6,
'O':[".XXXX.","XXXXXX"]+["XX..XX"]*9+["XXXXXX",".XXXX."],
'U':["XX..XX"]*11+["XXXXXX",".XXXX."],
'N':["XX...XX"]*2+["XXX..XX"]*2+["XXXX.XX"]*2+["XXXXXXX"]+["XX.XXXX"]*2+["XX..XXX"]*2+["XX...XX"]*2,
'G':[".XXXX.","XXXXXX","XX..XX","XX....","XX....","XX....","XX.XXX","XX.XXX","XX..XX","XX..XX","XX..XX","XXXXXX",".XXXX."],
'W':["XX....XX"]*4+["XX.XX.XX"]*6+["XXXXXXXX","XXXXXXXX",".XX..XX."],
'I':["XX"]*13,
'L':["XX..."]*11+["XXXXX"]*2,
'C':[".XXXX.","XXXXXX","XX..XX"]+["XX...."]*7+["XX..XX","XXXXXX",".XXXX."]}
WORD='YOUNGWILCY'
W,H=196,66
im=Image.new('RGBA',(W,H));d=ImageDraw.Draw(im)
TOP=13                                     # górna krawędź tabliczki
def box(x0,y0,x1,y1,c):                    # prostokąt ze ściętymi rogami
    d.rectangle((x0+1,y0,x1-1,y1),fill=c);d.rectangle((x0,y0+1,x1,y1-1),fill=c)
box(0,TOP,W-1,H-1,hx('16121f'))
box(1,TOP+1,W-2,H-3,hx('b06a34'))
box(1,TOP+1,W-2,H-5,hx('f0b04f'))
d.line((3,TOP+1,W-4,TOP+1),fill=hx('ffe9a0'))
box(4,TOP+4,W-5,H-7,hx('16121f'))
sky=[hx(c) for c in('2a2350','43306b','6a3f7d','97507f','c5667a','e88a6d','f7b56a')]
X0,X1,Y0,Y1=5,W-6,TOP+5,H-8
for y in range(Y0,Y1+1):
    t=(y-Y0)/(Y1-Y0)*(len(sky)-1.01);i=int(t);f=t-i
    for x in range(X0,X1+1):
        im.putpixel((x,y),sky[i+(1 if f>.8 or f>.45 and (x+y)%2==0 else 0)])
random.seed(5)
for _ in range(34):
    im.putpixel((random.randint(X0,X1),random.randint(Y0,Y0+14)),random.choice([hx('fff3d6'),hx('b9a8e0')]))
for x in range(X0,X1+1):                    # wzgórza za napisem
    h=[3,4,6,7,6,4,3,5,8,9,7,5][(x//5)%12];d.line((x,Y1-h,x,Y1),fill=hx('5a3b72'));im.putpixel((x,Y1-h),hx('7a4d85'))
for cx,cy in((2,TOP+2),(W-4,TOP+2),(2,H-7),(W-4,H-7)):d.rectangle((cx,cy,cx+1,cy+1),fill=hx('7a4527'))
# napis
K=2;GAP=2
w=sum(len(F[c][0])*K+GAP*K for c in WORD)-GAP*K
m=Image.new('L',(W,H));x=(W-w)//2;ty=TOP+12
for c in WORD:
    for j,r in enumerate(F[c]):
        for i,b in enumerate(r):
            if b=='X':ImageDraw.Draw(m).rectangle((x+i*K,ty+j*K,x+i*K+1,ty+j*K+1),fill=255)
    x+=(len(F[c][0])+GAP)*K
on=lambda x,y:0<=x<W and 0<=y<H and m.getpixel((x,y))>0
hgt=13*K
for y in range(H):
    for x in range(W):
        if not on(x,y) and any(on(x+a,y+b) for a in(-1,0,1) for b in(-3,-2,-1,0,1)):im.putpixel((x,y),hx('16121f'))
for y in range(H):
    for x in range(W):
        if on(x,y):
            t=(y-ty)/hgt
            c='fffaf0' if t<.5 else 'ffd98a' if t<.78 else 'f7b04e'
            if .5<=t<.54:c='ffeec0'
            if not on(x,y+1):c='c9763a' if t>.5 else 'd9c1dc'
            im.putpixel((x,y),hx(c))
        elif on(x,y-1):im.putpixel((x,y),hx('8a4a35'))
def spr(img,rows,x,y,pal,flip=False):
    for j,r in enumerate(rows):
        for i,c in enumerate(r[::-1] if flip else r):
            if c in pal:img.putpixel((x+i,y+j),hx(pal[c]))
pal=dict(w='e6e0e0',a='b5abb0',g='a49aa3',k='16121f',n='2d2433',t='c9c1c4',c='c0444d')
wolf=["..............a.a.","..............www.",".............wwkww","t............wwwwn","tt.wwwwwwwwwwwcww.",".twwwwwwwwwwwwccc.","..wwwwwwwwwwwww...","..wwggggggggwww...","..ww.ww..ww.ww....","..g..g...g..g....."]
def outlined(rows):
    w=max(map(len,rows))+2;g=[['.']*w for _ in range(len(rows)+2)]
    for j,r in enumerate(rows):
        for i,c in enumerate(r):
            if c!='.':
                for a in(-1,0,1):
                    for b in(-1,0,1):
                        if abs(a)+abs(b)<2 and g[j+1+b][i+1+a]=='.':g[j+1+b][i+1+a]='k'
    for j,r in enumerate(rows):
        for i,c in enumerate(r):
            if c!='.':g[j+1][i+1]=c
    return [''.join(r) for r in g]
wo=outlined(wolf)[:-1]
spr(im,wo,14,TOP-10,pal);spr(im,wo,W-34,TOP-10,pal,True)
im.save(OUT+'youngwilcy.png',optimize=True)

# przyciski: ta sama ramka co pozostałe, ikona na środku
star=Image.open('kubejs/assets/kubejs/textures/item/youngwilcy_star.png').convert('RGBA').crop((0,0,32,32))
star=star.crop(star.getbbox())
if star.width>25:star=star.resize((star.width*25//star.width,star.height*25//star.width),Image.LANCZOS)
book=["..kkkkkkkkkkkkkk..",".krrrrrrrrrrrrrrk.",".krRRRRRRRRRRRRrk.",".krRRRRRyyRRRRRrk.",".krRRRRRyyRRRRRrk.",".krRRRRyyyyRRRRrk.",".krRyyyyyyyyyyRrk.",".krRRyyyyyyyyRRrk.",".krRRRyyyyyyRRRrk.",".krRRRyyyyyyRRRrk.",".krRRyyyRRyyyRRrk.",".krRRyyRRRRyyRRrk.",".krRRRRRRRRRRRRrk.",".krrrrrrrrrrrrrrk.",".krwwwwwwwwwwwwwk.",".krwggggggggggggk.",".krrrrrrrrrrrrrrk.","..kkkkkkkkkkkkkk.."]
bk=Image.new('RGBA',(18,18));spr(bk,book,0,0,dict(k='16121f',r='7d2f45',R='a8434f',y='ffd36b',w='fff6dc',g='d9c1a8'))
for hov in('','hover-'):
    for name,icon in(('pack',star),('modlist',bk)):
        a=Image.open(OUT+f'accessibility-{hov}button.png').convert('RGBA')
        ImageDraw.Draw(a).rectangle((6,10,28,28),fill=a.getpixel((8,25)))
        ImageDraw.Draw(a).rectangle((9,7,28,10),fill=a.getpixel((8,25)))
        a.alpha_composite(icon,((35-icon.width)//2,(35-icon.height)//2))
        a.save(OUT+f'{name}-{hov}button.png',optimize=True)
