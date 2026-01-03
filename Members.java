public class Members extends Users{
    Integer massage_count;
    String member_role;
    String member_nickname;

    public Members(String username, String displayname, String password, Privacy privacy) {
        super(username, displayname, password, privacy);
    }
}
