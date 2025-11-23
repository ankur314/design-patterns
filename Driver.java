import behavioral.observer.AuctionItem;
import behavioral.observer.AuditLogger;
import behavioral.observer.BiddingScreenUpdator;
import behavioral.observer.EmailNotifier;
import behavioral.strategy.ShippingService;
import behavioral.strategy.ShippingStrategies;
import behavioral.strategy.StandardShipping;
import creational.builder.UserProfile;
import creational.builder.UserProfileBuilder;
import creational.factory.Channels;
import creational.factory.NotificationFactory;
import creational.factory.NotificationInterface;
import creational.singleton.ConfigurationManager;
import structural.adapter.*;
import structural.facade.FileFormat;
import structural.facade.VideoConverterFacade;

public class Driver {

    public static void main (String[] args) {
        // FACTORY PATTERN
//        NotificationFactory notificationFactory = new NotificationFactory(Channels.PUSH_NOTIFICATION);
//        notificationFactory.send();

        // SINGLETION PATTERN
//        ConfigurationManager configurationManager = ConfigurationManager.getInstance();

        // BUILDER PATTERN
//        UserProfile userProfile = new UserProfileBuilder("ankur314", "ankur@gmail.com")
//                .setPhone(8008008001L)
//                .setBio("Software Engineer")
//                .setProfilePictureUrl("http://example.com")
//                .build();
//
//        System.out.println(userProfile.toString());

        // STRATEGY PATTERN
//        ShippingService shippingService = new ShippingService(new StandardShipping());
//        System.out.println(shippingService.calculateShippingCost(10));

        // OBSERVER PATTERN
//        AuctionItem auctionItem = new AuctionItem(100);
//        EmailNotifier emailNotifier = new EmailNotifier("ankur@gmail.com", "Price change",
//                "The price has changed for the auction item", auctionItem.getBidPrice());
//        auctionItem.subscribe(emailNotifier);
//
//        AuditLogger auditLogger = new AuditLogger(auctionItem.getBidPrice());
//        auctionItem.subscribe(auditLogger);
//
//        BiddingScreenUpdator biddingScreenUpdator = new BiddingScreenUpdator(auctionItem.getBidPrice());
//        auctionItem.subscribe(biddingScreenUpdator);
//
//
//        auctionItem.setBidPrice(50);
//

        // ADAPTER PATTERN
//        LoggerInterface logger = new LegacyLoggerAdapter();
//        logger.log("DB connection successful !!", LoggingLevels.INFO);

        // FACADE PATTERN
        VideoConverterFacade videoConverterFacade = new VideoConverterFacade();
        videoConverterFacade.convertVideo("xyz", FileFormat.OGGCodec);

    }
}
