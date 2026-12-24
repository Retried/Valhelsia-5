// priority: 0

/**
 * @file Restricts "/vs perf-test" to operators.
 *
 * The command can create thousands of ships at once and, unlike the other /vs commands in
 * Valkyrien Skies 2.4.12, it has no permission check. It can be removed once the fork checks
 * permissions itself.
 */

ServerEvents.command(event => {
  if (event.commandName != 'vs' || !/\bperf-test\b/.test(event.input)) return;
  if (event.parseResults.context.source.hasPermission(2)) return;

  event.parseResults.context.source.sendFailure(Text.of('/vs perf-test: tylko dla operatorów'));
  event.cancel();
});
