You are developing the real-time backend for an online auction house. When the price of an item changes (a new bid is placed), several services need to be instantly updated.

Problem Statement
Design a system to instantly notify multiple downstream services whenever the price of an auction item changes.

1. Define the Subject as the AuctionItem class, which holds the current bid price.

2. Define Observer services that need the update. Implement at least three:

3. EmailNotifier: Sends an email to the bidder.

4. AuditLogger: Writes the price change to a database log.

5. BiddingScreenUpdater: Updates the price displayed on the web interface.

6. The AuctionItem must maintain a list of attached observers and notify them automatically when its price is updated via a setPrice() method.