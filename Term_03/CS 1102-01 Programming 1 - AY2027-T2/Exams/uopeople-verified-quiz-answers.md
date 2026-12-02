---
inclusion: always
---

# UoPeople CS 1102 — Verified Answer Bank

Answers below are **confirmed by graded attempts** unless marked otherwise.

## Attempt log

| Attempt | Type | Score | Notes |
|---|---|---|---|
| 1 | Unit 1 quiz (5 q) | 5/5 (100%) | All confirmed correct by user |
| 2 | Unit 2 quiz (5 q) | 5/5 (100%) | All confirmed correct by user |
| 3 | Unit 3 quiz (5 q) | 5/5 (100%) | All confirmed correct by user |
| 4 | Networking quiz (15 q) | 15/15 (100%) | All confirmed correct by user |

## Attempt 1 — Unit 1 quiz: errors and main method (5 q)

| # | Question (topic) | Answer given | Result |
|---|---|---|---|
| 1 | Syntax errors are usually detected by the ___ during compilation | Compiler | CONFIRMED CORRECT |
| 2 | Variable declared but not initialized before use causes a ___ | Syntax error | CONFIRMED CORRECT |
| 3 | What happens if the main method is missing in a Java program | It will cause a "Main method not found" error | CONFIRMED CORRECT |
| 4 | Which statement about runtime errors is correct | They can be fixed using a debugger | CONFIRMED CORRECT |
| 5 | What stops a syntactically correct Java program from running | Incorrect main method signature | CONFIRMED CORRECT |

## Attempt 2 — Unit 2 quiz: variable scope (5 q)

| # | Question (topic) | Answer given | Result |
|---|---|---|---|
| 1 | Variables declared within a loop are destroyed after the loop ___ | ends | CONFIRMED CORRECT |
| 2 | A variable declared inside a method has ___ scope | local | CONFIRMED CORRECT |
| 3 | Output of `for(int i=0; i<3; i++) { } System.out.print(i);` | Error | CONFIRMED CORRECT |
| 4 | Variables declared inside a method are accessible only within that method (T/F) | True | CONFIRMED CORRECT |
| 5 | Output of `int x = 5; if(x > 3) x++; System.out.print(x);` | 6 | CONFIRMED CORRECT |

## Attempt 3 — Unit 3 quiz: data link layer, CSMA/CD, CRC, ARQ (5 q)

| # | Question (topic) | Answer given | Result |
|---|---|---|---|
| 1 | Information in a data link layer frame header | Source and destination MAC addresses | CONFIRMED CORRECT |
| 2 | Before transmitting, a CSMA/CD device listens for | Silence on the channel | CONFIRMED CORRECT |
| 3 | Primary advantage of CRC over other error detection | Higher error detection capability | CONFIRMED CORRECT |
| 4 | How the receiver detects errors using CRC | By performing division operation | CONFIRMED CORRECT |
| 5 | ARQ techniques can automatically fix errors in corrupted packets (T/F) | FALSE | CONFIRMED CORRECT |

## Attempt 4 — Networking quiz: CSMA/CD, flow control, TCP, OSI, media, multiplexing (15 q)

| # | Question (topic) | Answer given | Result |
|---|---|---|---|
| 1 | Purpose of the CSMA/CD backoff algorithm | To randomize retransmission attempts after collisions | CONFIRMED CORRECT |
| 2 | Primary purpose of flow control | To regulate the flow of data between sender and receiver | CONFIRMED CORRECT |
| 3 | Function of the TCP protocol | To provide reliable, connection-oriented communication | CONFIRMED CORRECT |
| 4 | Physical layer deals with logical addressing and routing (T/F) | FALSE | CONFIRMED CORRECT |
| 5 | Primary consideration for transmission media with limited physical space | Size and flexibility of the transmission media | CONFIRMED CORRECT |
| 6 | Function of the Ethernet NIC | To provide a physical connection to the network | CONFIRMED CORRECT |
| 7 | Primary purpose of data communications | To transfer data between devices | CONFIRMED CORRECT |
| 8 | Scenario where multiplexing is most beneficial | When there is limited bandwidth available | CONFIRMED CORRECT |
| 9 | Multiplexing combines multiple signals into one channel (T/F) | TRUE | CONFIRMED CORRECT |
| 10 | Network technology commonly using CSMA/CD | Ethernet | CONFIRMED CORRECT |
| 11 | Characteristic of a stateful firewall | Maintains information about active connections | CONFIRMED CORRECT |
| 12 | Protocol for dynamically assigning IP addresses | DHCP | CONFIRMED CORRECT |
| 13 | Fiber optic cables immune to electromagnetic interference (T/F) | TRUE | CONFIRMED CORRECT |
| 14 | Example of a WAN technology | 4G LTE | CONFIRMED CORRECT |
| 15 | What CRC is primarily used for | Error detection | CONFIRMED CORRECT |

## Notes

- The key treats an uninitialized local variable as a "syntax error" (it is a compile-time error), not a runtime or logical error.
- A missing main method is answered as the "Main method not found" error, not "runtime error".
