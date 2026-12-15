# Candidate report
Name:
Time spent:

## Baseline reproduction
Commands, observed failures, architecture:

## Root causes and changes
For each ticket: symptom, evidence, root cause, change, tradeoff.

issue: incorrect inventory quantity after reservation
Root Cause: Addition operator used instead of subtraction
Resolution: Replaced addition with subtraction
Impact: Incorrect Stock level and potential overselling 
Validation: InventoryServiceTest#reservesStock.

issue: boundary condition defect
root Cause: incorrect comparsion. >= used instead of >
Resolution: Replaced >= with just >
validation InventoryServiceTest#reservesStock

issue: missing Input validation
Root Cause: negative numbers and zero is not evaluated before retrieving from the database.
Resolution: evaluate negative numbers and zero before product pulled out from the database.

issue: Incorrect inventory value calculation.
root cause: addition was used instead of multiplication.
Resolution: replaced addition with multiplication.


## Verification
Maven tests:
Database migration:
HTTP smoke checks:
Docker startup/restart:
CI (hosted or local equivalent):

## Remaining risks and unfinished work

## Git commits
