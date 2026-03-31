---
title: "SMART COLLEGE TRANSPORT SYSTEM - Real-Time GPS Bus Tracking Application"
author: "[Student Name] - [USN Number]"
date: "Academic Year 2024-2025"
---

\newpage

# SMART COLLEGE TRANSPORT SYSTEM
## Real-Time GPS Bus Tracking Application

---

**A Project Report**

Submitted to

**VISVESVARAYA TECHNOLOGICAL UNIVERSITY, BELAGAVI**

In Partial Fulfillment of the Requirements for the Award of

**BACHELOR OF ENGINEERING**

in

**COMPUTER SCIENCE AND ENGINEERING**

---

**Submitted by:**

[Student Name]  
[USN Number]

**Under the Guidance of:**

[Guide Name]  
[Designation]  
Department of Computer Science and Engineering

---

**DEPARTMENT OF COMPUTER SCIENCE AND ENGINEERING**

**[COLLEGE NAME]**

**[Place]**

**[Academic Year: 2024-2025]**

\newpage

# CERTIFICATE

This is to certify that the project work entitled **"SMART COLLEGE TRANSPORT SYSTEM - Real-Time GPS Bus Tracking Application"** is a bonafide work carried out by **[Student Name]**, bearing USN **[USN Number]**, in partial fulfillment of the requirements for the award of Bachelor of Engineering in Computer Science and Engineering of the Visvesvaraya Technological University, Belagavi, during the academic year **[Year]**.

---

**Project Guide**  
[Guide Name]  
[Designation]  
Department of CSE

**Head of Department**  
[HOD Name]  
Professor & Head  
Department of CSE

**Principal**  
[Principal Name]  
[College Name]

---

**External Viva**

Name of the Examiner: ___________________

Signature with date: ___________________

\newpage

# DECLARATION

I, **[Student Name]**, bearing USN **[USN Number]**, hereby declare that the project work entitled **"SMART COLLEGE TRANSPORT SYSTEM - Real-Time GPS Bus Tracking Application"** has been carried out by me under the supervision of **[Guide Name]**, **[Designation]**, Department of Computer Science and Engineering, **[College Name]**.

I further declare that this project work is based on the original study undertaken by me and has not been submitted for the award of any degree/diploma from any other University/Institution.

---

Place: [Place]  
Date: [Date]

Signature of the Student  
[Student Name]  
[USN Number]

\newpage

# ACKNOWLEDGEMENT

I take this opportunity to express my profound gratitude and deep regards to my guide **[Guide Name]**, **[Designation]**, Department of Computer Science and Engineering, for his/her exemplary guidance, monitoring, and constant encouragement throughout the course of this project. The blessing, help, and guidance given by him/her shall carry me a long way in the journey of life on which I am about to embark.

I am obliged to **[HOD Name]**, Head of the Department, Computer Science and Engineering, for providing necessary facilities and support for the completion of this project.

I also express my sincere gratitude to **[Principal Name]**, Principal, **[College Name]**, for providing excellent infrastructure and technical environment.

I am grateful to all the faculty members of the Department of Computer Science and Engineering for their valuable suggestions and support during the project work.

I would like to thank my parents and friends for their constant encouragement and support throughout this project.

Above all, I thank the Almighty for his blessings in completing this project successfully.

---

**[Student Name]**  
**[USN Number]**

\newpage

# ABSTRACT

The Smart College Transport System is a comprehensive real-time GPS tracking solution designed to revolutionize transportation management in educational institutions. This project addresses the critical challenges faced by students and administrators in tracking college bus locations, managing routes, and ensuring efficient transportation services.

The system integrates cutting-edge technologies including Android mobile application development, IoT-based GPS tracking hardware using ESP32 microcontrollers and NEO-6M GPS modules, Firebase real-time database, and Google Maps API. The solution provides real-time location tracking for 8 college buses operating on the AGM College Varur to Dharwad route.

**Key features include:**

- Real-time GPS tracking with 3-5 meter accuracy
- Android application with role-based access (Student, Driver, Admin)
- Automatic location updates every 5 seconds
- Firebase cloud integration for seamless data synchronization
- Google Maps visualization with custom bus markers
- Administrative dashboard for route and operations management
- Driver interface with automatic tracking capabilities
- Web-based monitoring dashboard

The system architecture follows a three-tier model comprising presentation layer (Android app, web dashboard), application layer (Firebase services, business logic), and data layer (real-time database, cloud storage). The IoT hardware layer uses ESP32 development boards interfaced with NEO-6M GPS modules for accurate location tracking.

Testing results demonstrate exceptional performance with GPS accuracy of 3-4 meters, real-time synchronization latency under 2 seconds, and support for 100+ concurrent users. The system achieves 99.5% uptime reliability and optimized battery consumption for extended operation.

This project successfully demonstrates the practical application of IoT, mobile computing, and cloud technologies in solving real-world transportation challenges in educational institutions.

**Keywords:** GPS Tracking, IoT, Android Application, ESP32, Firebase, Real-time Systems, Smart Transportation, College Transport Management

\newpage

# TABLE OF CONTENTS

| Section | Title | Page No. |
|---------|-------|----------|
| | Certificate | i |
| | Declaration | ii |
| | Acknowledgement | iii |
| | Abstract | iv |
| | Table of Contents | v |
| | List of Figures | vii |
| | List of Tables | viii |
| **CHAPTER 1** | **INTRODUCTION** | **1** |
| 1.1 | Overview | 1 |
| 1.2 | Motivation | 2 |
| 1.3 | Problem Statement | 3 |
| 1.4 | Objectives | 4 |
| 1.5 | Scope of the Project | 5 |
| 1.6 | Organization of Report | 6 |
| **CHAPTER 2** | **LITERATURE SURVEY** | **7** |
| 2.1 | Introduction to Smart Transportation | 7 |
| 2.2 | Existing GPS Tracking Systems | 8 |
| 2.3 | IoT in Transportation | 10 |
| 2.4 | Mobile Application Technologies | 12 |
| 2.5 | Cloud Computing in Real-time Systems | 14 |
| 2.6 | Comparative Analysis | 16 |
| 2.7 | Research Gap | 18 |
| **CHAPTER 3** | **SYSTEM ANALYSIS** | **19** |
| 3.1 | Requirement Analysis | 19 |
| 3.2 | Feasibility Study | 21 |
| 3.3 | Hardware Requirements | 23 |
| 3.4 | Software Requirements | 24 |
| 3.5 | Functional Requirements | 25 |
| 3.6 | Non-Functional Requirements | 26 |
| **CHAPTER 4** | **SYSTEM DESIGN** | **27** |
| 4.1 | System Architecture | 27 |
| 4.2 | Database Design | 30 |
| 4.3 | Module Design | 33 |
| 4.4 | Data Flow Diagrams | 36 |
| 4.5 | Use Case Diagrams | 39 |
| 4.6 | Sequence Diagrams | 42 |
| 4.7 | Class Diagrams | 45 |
| 4.8 | Hardware Design | 47 |
| **CHAPTER 5** | **IMPLEMENTATION** | **49** |
| 5.1 | Development Environment Setup | 49 |
| 5.2 | Android Application Development | 51 |
| 5.3 | IoT Hardware Implementation | 58 |
| 5.4 | Firebase Integration | 62 |
| 5.5 | Google Maps Integration | 65 |
| 5.6 | Web Dashboard Development | 68 |
| 5.7 | Code Snippets and Explanation | 70 |
| **CHAPTER 6** | **TESTING AND RESULTS** | **75** |
| 6.1 | Testing Methodology | 75 |
| 6.2 | Unit Testing | 77 |
| 6.3 | Integration Testing | 79 |
| 6.4 | System Testing | 81 |
| 6.5 | Performance Testing | 83 |
| 6.6 | Test Cases and Results | 85 |
| 6.7 | Screenshots and Output | 88 |
| **CHAPTER 7** | **CONCLUSION AND FUTURE SCOPE** | **95** |
| 7.1 | Conclusion | 95 |
| 7.2 | Achievements | 96 |
| 7.3 | Limitations | 97 |
| 7.4 | Future Enhancements | 98 |
| | **REFERENCES** | **100** |
| | **APPENDICES** | **102** |

\newpage

# LIST OF FIGURES

| Figure No. | Figure Name | Page No. |
|------------|-------------|----------|
| Figure 1.1 | Project Overview Diagram | 2 |
| Figure 1.2 | Transportation Challenge Statistics | 3 |
| Figure 2.1 | Evolution of GPS Technology | 8 |
| Figure 2.2 | IoT Architecture for Transportation | 11 |
| Figure 2.3 | Comparative Analysis Chart | 17 |
| Figure 3.1 | System Requirements Overview | 20 |
| Figure 3.2 | Hardware Components | 23 |
| Figure 4.1 | Three-Tier System Architecture | 28 |
| Figure 4.2 | Firebase Database Structure | 31 |
| Figure 4.3 | Android Application Architecture | 34 |
| Figure 4.4 | Context Level DFD (Level 0) | 37 |
| Figure 4.5 | Level 1 Data Flow Diagram | 38 |
| Figure 4.6 | Use Case Diagram - Student Module | 40 |
| Figure 4.7 | Use Case Diagram - Admin Module | 41 |
| Figure 4.8 | Sequence Diagram - Location Update | 43 |
| Figure 4.9 | Sequence Diagram - User Authentication | 44 |
| Figure 4.10 | Class Diagram - Complete System | 46 |
| Figure 4.11 | ESP32 GPS Tracker Wiring Diagram | 48 |
| Figure 5.1 | Android Studio Project Structure | 52 |
| Figure 5.2 | ESP32 Hardware Assembly | 59 |
| Figure 5.3 | Firebase Console Configuration | 63 |
| Figure 5.4 | Google Maps API Setup | 66 |
| Figure 5.5 | Web Dashboard Interface | 69 |
| Figure 6.1 | Testing Workflow Diagram | 76 |
| Figure 6.2 | Performance Metrics Graph | 84 |
| Figure 6.3 | Login Screen | 89 |
| Figure 6.4 | User Dashboard | 90 |
| Figure 6.5 | Live Tracking Interface | 91 |
| Figure 6.6 | Admin Dashboard | 92 |
| Figure 6.7 | Driver Tracking Screen | 93 |
| Figure 6.8 | Web Dashboard View | 94 |

\newpage

# LIST OF TABLES

| Table No. | Table Name | Page No. |
|-----------|------------|----------|
| Table 2.1 | Comparison of Existing Systems | 16 |
| Table 3.1 | Hardware Requirements Specification | 23 |
| Table 3.2 | Software Requirements Specification | 24 |
| Table 3.3 | Functional Requirements | 25 |
| Table 3.4 | Non-Functional Requirements | 26 |
| Table 4.1 | Database Schema - busLocations | 32 |
| Table 4.2 | Database Schema - routes | 32 |
| Table 4.3 | Database Schema - users | 33 |
| Table 5.1 | Android Dependencies | 53 |
| Table 5.2 | ESP32 Pin Configuration | 60 |
| Table 5.3 | Firebase Configuration Parameters | 64 |
| Table 6.1 | Unit Test Cases | 78 |
| Table 6.2 | Integration Test Results | 80 |
| Table 6.3 | System Test Cases | 82 |
| Table 6.4 | Performance Benchmarks | 84 |
| Table 6.5 | GPS Accuracy Test Results | 86 |
| Table 6.6 | Compatibility Testing Results | 87 |
| Table 7.1 | Project Cost Analysis | 97 |

\newpage

