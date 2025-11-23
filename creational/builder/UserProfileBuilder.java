package creational.builder;

public class UserProfileBuilder {

    private final String username;
    private final String email;
    private long phone;
    private String bio;
    private String profilePictureUrl;
    private String privacySetting;

    public UserProfileBuilder(String username, String email) {
        this.username = username;
        this.email = email;
    }

    public UserProfileBuilder setPhone(long phone) {
        this.phone = phone;
        return this;
    }

    public UserProfileBuilder setBio(String bio) {
        this.bio = bio;
        return this;
    }

    public UserProfileBuilder setProfilePictureUrl(String profilePictureUrl) {
        this.profilePictureUrl = profilePictureUrl;
        return this;
    }

    public UserProfileBuilder setPrivacySetting(String privacySetting) {
        this.privacySetting = privacySetting;
        return this;
    }

    public UserProfile build() {
        return new UserProfile(username, email, phone, bio, profilePictureUrl, privacySetting);
    }
}
