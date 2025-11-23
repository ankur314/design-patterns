You are developing the backend for a social media platform. You need to create UserProfile objects. Every profile requires a Username and Email, but many other settings are optional and can be applied in any order (or not at all).

Problem Statement

Design a system to create an immutable UserProfile object where:

1. Username and Email are mandatory fields.

2. Fields like Phone Number, Bio, Profile Picture URL, and Privacy Settings are optional.

3. The client code must be able to set the optional fields in an easy-to-read, chained manner.

4. Once created, the UserProfile object must be immutable (i.e., its fields cannot be changed).