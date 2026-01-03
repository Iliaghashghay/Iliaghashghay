import java.util.ArrayList;

public class Admin extends Users {
    ArrayList<Manage_posts> manage_post;
    ArrayList<Manage_users> manage_users;

    public Admin(String username, String displayname, String password) {
        super(username, displayname, password, Privacy.PUBLIC);
        this.manage_post = new ArrayList<>();
        this.manage_users = new ArrayList<>();
    }

    public void muteUser(Users user) {
        user.mute();
        manage_users.add(new Manage_users(user, Manage_user.mute));
    }

    public void removeUser(Users user) {
        user.remove();
        manage_users.add(new Manage_users(user, Manage_user.remove));
    }

}
