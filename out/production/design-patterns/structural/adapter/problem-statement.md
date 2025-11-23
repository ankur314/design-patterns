Your new application framework expects all logging components to adhere to a modern Logger interface with a standardized method logMessage(String message, LogLevel level).

However, you must integrate an existing, widely-used, third-party logging library (LegacyLogger) that has an older, incompatible interface.

Problem Statement
Design a system using the Adapter Pattern to integrate the LegacyLogger so that your new application code can use it seamlessly through the modern Logger interface.

1. Define the Target Interface (Logger) that your new application expects.

2. Define the Adaptee (LegacyLogger) which is the existing, incompatible class.

3. Create the Adapter class that bridges the two by converting the modern calls into legacy calls.

4. The Client code must only interact with the modern Logger interface.