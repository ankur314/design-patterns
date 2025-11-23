You are building a notification service for a software company. Your system needs to send alerts via different channels (Email, SMS, Push Notification), but the core logic that triggers the alert should not care about the specific channel implementation details.

Problem Statement
1. Design a system that allows clients to request an alert for a user, where the specific type of alert (the product) is determined by the configuration of the client.

2. Define a common interface for notifications.

3. Create concrete implementations for Email, SMS, and Push Notifications.

4. Create an abstract NotificationCreator that defines the method for creating a notification.

5. Create specific creator subclasses (factories) like EmailNotificationCreator and SMSNotificationCreator.

6. The client code should only interact with the creator's interface, not the concrete product classes.


UML Diagram

![img.png](img.png)