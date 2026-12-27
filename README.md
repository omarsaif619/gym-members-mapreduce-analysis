
# Gym Members Exercise Data Analysis Using Apache Hadoop MapReduce

## Project Overview
This project analyses gym members' exercise data using Apache Hadoop MapReduce and Java to evaluate workout performance across different exercise categories.

## Project Objectives
- Calculate total calories burned by workout type.
- Calculate average workout session duration.
- Calculate average heart rate by workout type.

## Technologies Used
- Apache Hadoop
- Hadoop Distributed File System (HDFS)
- Java
- MapReduce
- Cloudera QuickStart VM
- Linux

## Dataset
Source: Kaggle

https://www.kaggle.com/code/priyanshu594/analysis-on-exercise-dataset/input

The input dataset used in this implementation contains 199 data records and 15 attributes in a tab-separated format.

## Project Files
- gymmembersmapper.java
- gymmebersreducer.java
- gymmembersdriver.java
- results.txt
- README.md

## Data Preparation

Prepare the dataset as a tab-separated file named gym_members_exercise_tracking.csv.

Create the HDFS input directory:

    hdfs dfs -mkdir -p /user/cloudera/gym_members/input

Upload the dataset:

    hdfs dfs -put gym_members_exercise_tracking.csv /user/cloudera/gym_members/input/

## Compilation

    javac -classpath "$(hadoop classpath)" -d . gymmembersdriver.java gymmebersreducer.java gymmembersmapper.java

## JAR File Creation

    jar -cvf gymmembers.jar *.class

## MapReduce Execution

    hadoop jar gymmembers.jar gymmembersdriver /user/cloudera/gym_members/input /user/cloudera/gym_members/output

## Display Results

    hdfs dfs -cat /user/cloudera/gym_members/output/part-r-00000

## Final Results

| Workout Type | Total Calories Burned | Average Duration (Hours) | Average BPM |
|---|---:|---:|---:|
| Cardio | 51583 | 1.23 | 147.26 |
| HIIT | 40136 | 1.30 | 145.79 |
| Strength | 45103 | 1.24 | 144.88 |
| Yoga | 46047 | 1.27 | 146.46 |

## Execution Summary
- Input records: 201
- Valid records processed: 199
- Output groups: 4
- Map completion: 100%
- Reduce completion: 100%
- Failed shuffles: 0

## Conclusion
The project successfully demonstrates the use of Hadoop MapReduce for analysing exercise data and identifying workout performance patterns based on calories burned, session duration and heart rate.

## Academic Purpose
Developed as part of the Big Data module mini project at Middle East College.
