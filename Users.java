import java.util.ArrayList;

public class Users {
    private String username;
    private String displayname;
    String password;
    String bio;
    ArrayList<Follow_Unfollow> followUnfollows;
    Privacy privacy;
    ArrayList<Posts> posts;
    Integer followers_count;
    Integer followings_count;
    ArrayList<Manage_users> Manage_users;
    ArrayList<Massage>  Massages;

    private boolean isMute;
    private boolean isActive;

    public Users(String username, String displayname, String password,Privacy privacy) {
        this.username = username;
        this.displayname = displayname;
        this.bio = "";
        this.password = password;
        this.privacy = privacy;
        this.followUnfollows = new ArrayList<>();
        this.posts = new ArrayList<>();
        this.Manage_users = new ArrayList<>();
        this.Massages = new ArrayList<>();
        this.followers_count = 0;
        this.followings_count = 0;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getDisplayname() {
        return displayname;
    }
    public void setDisplayname(String displayname) {
        this.displayname = displayname;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getBio() {
        return bio;
    }
    public void setBio(String bio) {
        this.bio = bio;
    }
    public Privacy getPrivacy() {
        return privacy;
    }
    public void setPrivacy(Privacy privacy) {
        this.privacy = privacy;
    }


    public void updateProfile(String newDisplayname, String newBio) {
        this.displayname = newDisplayname;
        this.bio = newBio;
    }
    public boolean changePassword(String oldPassword, String newPassword) {
        if (this.password.equals(oldPassword)) {
            this.password = newPassword;
            return true;
        }
        return false;
    }
    public boolean authenticate(String inputPassword) {
        return this.password.equals(inputPassword);
    }
    public boolean isValidUser() {
        return username != null && !username.isEmpty() &&
                password != null && password.length() >= 6;
    }

    public void mute(){
        this.isMute = true;
    }

    public void unMute(){
        this.isMute = false;
    }

    public void remove(){
        this.isActive = false;
    }


}
