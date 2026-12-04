# Data Analyzer

**Marcus Wiggs** · CSC262 Java Programming · Module 4, Problem 2

Data Analyzer reads numbers from a text file, stores them in an `ArrayList<Double>`, and prints their sum. The first entry tells the program how many values to read. If the file is missing or contains invalid data, the program displays an error and asks for another filename.

## Run in GitHub Codespaces

Open the terminal in the folder containing [DataAnalyzer.java](DataAnalyzer.java) and the three input files. Compile and run the program:

```bash
javac DataAnalyzer.java && java DataAnalyzer
```

Enter `input1.txt`, `input3.txt`, and `input2.txt` in that order. Enter the valid file last because the program exits after printing the sum.

## Test cases

| Input file | Declared count | Values | Expected result |
| --- | ---: | --- | --- |
| [input1.txt](input1.txt) | 4 | `1`, `2`, `three`, `4` | Prints `File contents invalid.` when it reads `three`. |
| [input3.txt](input3.txt) | 5 | `1`, `2`, `3`, `4` | Prints `File contents invalid.` when the fifth value is missing. |
| [input2.txt](input2.txt) | 4 | `1`, `2`, `3`, `4` | Prints `The sum is 10.0` and exits. |

### Sample run

```text
Please enter the file name: input1.txt
File contents invalid.
Please enter the file name: input3.txt
File contents invalid.
Please enter the file name: input2.txt
The sum is 10.0
```

## How it works

`nextInt()` reads the declared count. The `ArrayList<Double>` starts empty, so the loop uses that count as its limit. Each time `nextDouble()` reads a number, `values.add()` appends it to the list. After the file passes validation, a for-each loop adds the values and prints the total.

### Exception handling

A missing value causes `nextDouble()` to throw `NoSuchElementException`. Text in place of a number causes `InputMismatchException`, a subclass of `NoSuchElementException`. The same catch block in `main()` handles both cases. The final `hasNext()` call checks for extra data after the program reads the declared number of values.

*Adapted from the Chapter 7 `DataAnalyzer.java` example.*