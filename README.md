# Community Health-Centre

CSA09 · Assignment 1 · CO1  
Rohit P · 1925260050

The Java prototype registers patients, assigns tokens, schedules consultations,
selects the next patient and calculates a bill. Emergency patients take priority,
followed by seniors aged 60 or above and then other patients in arrival order.

## Run with Java 21

From the repository root, using PowerShell:

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$sources = Get-ChildItem q10/src -Recurse -Filter *.java | ForEach-Object FullName
javac -d build $sources
java -cp build app.Main
java -cp build app.Checks
```

The demo prints queue order, a tele-consultation booking, two bill amounts and
the centre summary. The checks print one line per test and fail with an assertion
if a result differs from the expectation.

To run the question examples after compiling the prototype:

```powershell
$examples = Get-ChildItem q0*/*.java | ForEach-Object FullName
javac -cp build -d build $examples
1..9 | ForEach-Object {
    $n = '{0:D2}' -f $_
    java -cp build "Q$n" "q$n/input.txt"
}
```

## Results by question

| Folder | Topic | Result |
| --- | --- | --- |
| q01 | Objects and responsibilities | Patient and doctor created |
| q02 | Data representation | Jagged slots and decimal fee printed |
| q03 | Queue logic | Emergency, senior, regular |
| q04 | Constructors | Patient and doctor linked by a booking |
| q05 | Static members | Two tokens issued |
| q06 | Inheritance | Three category priorities printed |
| q07 | Dispatch | Overridden priority and overloads demonstrated |
| q08 | Interfaces | Notice and urgent flag printed |
| q09 | Validation | Negative age rejected |
| q10 | Integrated prototype | Demo and 15 checks passed |

Each example has input and output evidence. The q10 demo and checks use the
scenarios documented in q10/input.txt. See q10/output.txt and q10/tests.txt for
the captured results. Assignment1-Report.pdf contains the design reasoning,
pseudocode, diagram, test table and limitations.

The prototype stores data in memory. Token uniqueness is limited to one JVM.
Eligibility is supplied as a test flag and would require verification in a real
centre. Scheduling and clinical triage need stronger controls before deployment.
