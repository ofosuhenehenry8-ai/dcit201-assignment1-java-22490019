 DCIT 201 - QUESTION 4: ABSTRACTION (STUDENT NOTIFICATION SERVICE)

Name: Henry Ofosuhene 22490019  
Link: https://github.com/ofosuhenehenry8-ai/dcit201-assignment1-java-22490019

Files

1. Notification.java - the abstract notification class.
2. Schedulable.java - the interface for scheduling.
3. SmsNotification.java - SMS notifications.
4. EmailNotification.java - email notifications.
5. PushNotification.java - push notifications.
6. NotificationService.java - adds, sends and schedules notifications.
7. TestQ4.java - a test program demonstrating the requirements.

How to compile and run

1. Save all the Java files in the same folder.
2. Open a terminal/command prompt in that folder.
3. Run: javac *.java
4. Run: java TestQ4

The code uses an abstract class with private final fields and a final send()
method, three subclasses that override getChannel(), isValidRecipient() and
getCost(), the Schedulable interface for SMS and email, and a service class
that keeps a List<Notification>.
