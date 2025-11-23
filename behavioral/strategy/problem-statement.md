You are building the checkout process for an e-commerce platform. The final shipping cost needs to be calculated based on the user's chosen shipping method. The method of calculation may change over time (e.g., adding promotional rates, new carrier logic), but the Order object responsible for calculating the total must remain stable.

Problem Statement

Design a system to calculate the shipping cost for an order where:

1. The core object (Order) should have a method calculateTotalShipping().

2. The calculation logic must be defined by separate, interchangeable classes (strategies).

3. Implement at least three calculation strategies:

4. Standard Shipping: A simple flat rate (e.g., $5.00).

5. Express Shipping: A calculation based on a simple formula involving item weight (e.g., $10.00 + $2.00 per unit of weight).

6. Free Shipping: Always returns $0.00.

The Order object (the Context) must be able to change its active shipping strategy at runtime.

UML Diagram

![img.png](img.png)