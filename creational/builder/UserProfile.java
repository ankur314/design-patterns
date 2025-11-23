package creational.builder;

public class UserProfile {

    private final String username;
    private final String email;
    private final long phone;
    private final String bio;
    private final String profilePictureUrl;
    private final String privacySetting;

    public UserProfile(String username, String email, long phone, String bio, String profilePictureUrl, String privacySetting) {
        this.username = username;
        this.email = email;
        this.phone = phone;
        this.bio = bio;
        this.profilePictureUrl = profilePictureUrl;
        this.privacySetting = privacySetting;
    }

    @Override
    public String toString() {
        return "UserProfile{" +
                "username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", phone=" + phone +
                ", bio='" + bio + '\'' +
                ", profilePictureUrl='" + profilePictureUrl + '\'' +
                ", privacySetting='" + privacySetting + '\'' +
                '}';
    }
}
