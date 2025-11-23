You are developing a large-scale enterprise application that needs to load configuration parameters (database credentials, API keys, feature flags) from a central file at startup. Once loaded, these parameters must be accessible by all modules (logging, database access, networking) but never allowed to change or be re-read by multiple concurrent threads, which would waste resources.

Problem Statement 

Design a thread-safe ConfigurationManager class that ensures:

1. Only one instance of the manager can ever exist in the Java Virtual Machine (JVM).

2. The configuration data is loaded only once the first time the manager is accessed.

3. All parts of the application can retrieve the configuration data (e.g., getApiUrl()).

4. The entire process is thread-safe to prevent two threads from trying to load the configuration file simultaneously.