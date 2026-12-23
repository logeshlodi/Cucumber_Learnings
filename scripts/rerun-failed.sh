#!/usr/bin/env bash
# Re-run only the scenarios that failed in the last run.
#
# Cucumber's rerun plugin writes target/cucumber-reports/rerun.txt with one
# "classpath:features/file.feature:line" entry per failed scenario. The JUnit
# Platform engine takes those entries, comma separated, in cucumber.features.
# Extra arguments go to Maven, for example: scripts/rerun-failed.sh -Pall
set -euo pipefail

cd "$(dirname "$0")/.."
rerun_file="target/cucumber-reports/rerun.txt"

if [[ ! -s "$rerun_file" ]]; then
  echo "No failed scenarios to re-run ($rerun_file is missing or empty)."
  exit 0
fi

features="$(tr -s ' \r\n' ',' < "$rerun_file" | sed 's/^,//; s/,$//')"
echo "Re-running: $features"
# Every lesson tag is allowed here, because the file already names exactly which scenarios to run.
exec ./mvnw --batch-mode --no-transfer-progress test \
  "-Dcucumber.filter.tags=not @wip" \
  "-Dcucumber.features=$features" "$@"
