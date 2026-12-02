# Data Analyzer

**Marcus Wiggs** · CSC262 Java Programming · Module 4, Problem 2

Data Analyzer reads a text file, adds the values it contains, and prints the sum. The first entry in the file declares how many values follow. If the file is missing or the data is invalid, the program displays an error and asks for another filename.

## Run in GitHub Codespaces

From the directory containing [DataAnalyzer.java](DataAnalyzer.java) and the three input files, run:

```bash
javac DataAnalyzer.java && java DataAnalyzer
```

Enter the filenames in the order shown below. Use the valid file last because the program exits after printing the sum.

## Test cases

| Input file | Count | Values | Expected result |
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

## How the exception handling works

`nextInt()` reads the count and `nextDouble()` reads each value. The program calls both methods directly so that `main()` can catch `NoSuchElementException` if a value is missing. Text in place of a number throws `InputMismatchException`. The same catch block handles it because it is a subclass of `NoSuchElementException`. The final `hasNext()` call checks for extra data after all expected values have been read.

*Adapted from the Chapter 7 DataAnalyzer example.*