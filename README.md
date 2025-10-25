# Blockstream Submission

Minimal tests for Block 680000.
- UI header check: verifies the page shows "25 of ... Transactions".
- API filter: prints txids from the first 25 with exactly 1 input and 2 outputs.

## Run
```bash
mvn -q -Dheadless=false test
```
