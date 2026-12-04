"""Writes the test results and the JaCoCo coverage of a CareFlow CI run
to the run summary page (and prints them in the log).

Usage: python3 .github/scripts/ci_report.py 70
The 70% rule itself is enforced by the jacoco-maven-plugin (mvn verify);
this script only reports the numbers.
"""
import glob
import os
import sys
import xml.etree.ElementTree as ET

MINIMUM = float(sys.argv[1]) if len(sys.argv) > 1 else 70.0
lines = []

# ---- Test results (Surefire XML files) ----
suites = []
for path in sorted(glob.glob("target/surefire-reports/TEST-*.xml")):
    root = ET.parse(path).getroot()
    suites.append((
        root.get("name", "?").replace("com.careflow.", ""),
        int(root.get("tests", 0)),
        int(root.get("failures", 0)) + int(root.get("errors", 0)),
        int(root.get("skipped", 0)),
        float(root.get("time", 0)),
    ))

if suites:
    total = sum(s[1] for s in suites)
    failed = sum(s[2] for s in suites)
    skipped = sum(s[3] for s in suites)
    passed = total - failed - skipped
    icon = "✅" if failed == 0 else "❌"
    lines.append(f"## {icon} Tests: {passed} passed, {failed} failed, {skipped} skipped (total {total})\n")
    lines.append("| Test class | Tests | Failed | Skipped | Time (s) |")
    lines.append("|---|---|---|---|---|")
    for name, tests, fails, skips, secs in suites:
        lines.append(f"| {name} | {tests} | {fails} | {skips} | {secs:.2f} |")
    lines.append("")
else:
    lines.append("## Tests: no test results found\n")

# ---- Coverage (JaCoCo XML report) ----
report = "target/site/jacoco/jacoco.xml"
if os.path.exists(report):
    root = ET.parse(report).getroot()
    totals = {c.get("type"): (int(c.get("covered")), int(c.get("missed"))) for c in root.findall("counter")}

    def pct(kind):
        covered, missed = totals.get(kind, (0, 0))
        return 100.0 * covered / (covered + missed) if covered + missed else 0.0

    line_pct = pct("LINE")
    icon = "✅" if line_pct >= MINIMUM else "❌"
    lines.append(f"## {icon} Coverage: {line_pct:.1f}% of lines (minimum {MINIMUM:.0f}%)\n")
    lines.append("| Counter | Coverage |")
    lines.append("|---|---|")
    for kind, label in [("LINE", "Lines"), ("BRANCH", "Branches"), ("INSTRUCTION", "Instructions"),
                        ("METHOD", "Methods"), ("CLASS", "Classes")]:
        lines.append(f"| {label} | {pct(kind):.1f}% |")
    lines.append("")
else:
    lines.append("## Coverage: no JaCoCo report found\n")

text = "\n".join(lines)
print(text)
summary = os.environ.get("GITHUB_STEP_SUMMARY")
if summary:
    with open(summary, "a", encoding="utf-8") as f:
        f.write(text + "\n")
