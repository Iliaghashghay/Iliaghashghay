import java.security.Timestamp;
import java.util.ArrayList;

public class Posts {
    String post_title;
    Integer post_id;
    String author_id;
    Integer likes;
    ArrayList<Comment> comments;
    Timestamp timestamp;
    String caption;
    String category;
    Integer share;
    Integer repost;
    String repost_date;
    Visability visability;
    ArrayList<Manage_posts> Manage_post;
}
