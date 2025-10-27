# Test Assignment Documentation

## Background and Technical Specifications

I did my task on a personal laptop that is old and limited in resources (4 GB RAM), so I was not able to install any IDE, especially IntelliJ IDEA, because it is quite resource-intensive. Therefore, I wasn’t able to perform any exploratory testing of the communication between the compiler and the IDE, including the representation of warnings and errors.  

For running the tasks, I used the terminal, and for editing the code, I used a text editor. Although I manually checked the code style, there might still be a few inconsistencies, as it's possible I missed some details.

**Environment**

- Kotlin:        2.0.21
- Groovy:        3.0.24
- Gradle:        8.14
- Launcher JVM:  17.0.16 (Ubuntu 17.0.16+8-Ubuntu-0ubuntu122.04.1)
- Daemon JVM:    Compatible with Java 21, any vendor, nativeImageCapable=false (from gradle/gradle-daemon-jvm.properties)
- OS:            Linux 6.16.3-76061603-generic amd64


## Approach

Below is the approach I used for exploratory testing of **`when` feature** to identify and write additional tests(besides reading the documentation).

- To make the process more systematic and less chaotic, I decided to start with a clear scope. I chose two files as the foundation for this approach: `/compiler/frontend/../diagnostics/Errors.java` and `/compiler/fir/checkers/gen/../fir/analysis/diagnostics/FirNonSuppressibleErrorNames.kt`. It served as a starting point for scoped exploratory testing and initial calibration. I reviewed unique errors and warnings one by one.

- For each type of error or warning, if it was unfamiliar to me, I looked for additional information to better understand it. Once I became familiar with a specific diagnostic, I determined whether:
  - it directly relates to the `when` feature logic and is encapsulated there (**Case A**), or  
  - it relates to another feature but can be used near or inside the `when` feature (**Case B**).

- For **Case B**, I tried to think from a user's perspective, considering my current experience working with a large and somewhat messy project. I evaluated how likely it would be to introduce such issues in real development, for example, comparing enums with the same names in different packages or forgetting a `return` statement in a large structure. Even if an error is not directly related to the `when` feature, if it’s likely to appear in real code that uses `when` and could cause issues in the front-end compiler, I considered it a candidate for testing.

- All diagnostics identified as **Case A** were included in further process by default, because they directly relate to the `when` feature. Diagnostics that match **Case B** were selected based on their practical likelihood of occurring in real-world scenarios.

- As soon as a diagnostic was chosen for testing, the first step was to check whether it was already covered by existing tests. I limited the search scope to the `when` folder inside `diagnostics/tests` and skipped the `diagnostics/testsWithStdLib` folder, since it contained only a few `when` tests. If I found a test containing this diagnostic, I tried to understand the existing coverage and considered how I could make it more complete.

- If the diagnostic (or a similar one) was already present in existing tests, I added new test cases to the corresponding files. If it was not present and wasn’t related to any existing test, I created a new test file. 

- For each chosen diagnostic, I focused on two scenarios to guide test creation:  
  1. how to reproduce the exact same error, and  
  2. how to modify the code into a similar situation that should be compiled correctly, without producing any warnings or errors.

- Once I finished reviewing all unique errors in the mentioned files, the next **phase** of exploratory testing was a **brainstorming phase**. At that point, I already had a solid mental context of how the `when` feature is used, so I began writing additional test cases freely, without limitations. Some of these brainstormed tests were later refined and included in the final package.

- In the **final stage**, I visited the [JetBrains issue tracker](https://youtrack.jetbrains.com/issues/KT). I filtered issues by **Kotlin**, **when**, and selected those that were **open** and **recently reported**. I went through many issues, and two of them inspired me to write additional tests. These specific issues are explicitly referenced in the test files I provided.

- Next steps: If I had more resource capacity, I would invest more time in deepening the exploratory testing, with a particular focus on cross-feature interactions and on edge cases, and on interactions with the IDE if I had one.

## FIR Tags

Despite multiple test runs, FIR tags were not generated automatically on my machine in new files.  
After confirming with the team that this part is not critical to the core assignment, I chose not to prioritize resolving this issue in favor of focusing on diagnostic coverage.

## AI Usage Disclaimer

To speed up my understanding of the project, its specifics, and its depth, I used AI tools. I also used them to validate some of my ideas and to quickly clarify certain details about errors or concepts that were not immediately clear to me within a short timeframe.  

All ideas, test scenarios, and code were created by me. The full implementation is the result of my own work. AI was used only as a support tool, not for writing the solution itself.
