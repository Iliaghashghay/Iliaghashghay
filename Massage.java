import java.sql.Timestamp;
import java.util.ArrayList;

public class Massage {
    Integer chat_id;
    Integer massage_id;
    Timestamp massage_time;
    String massage_content;
    ArrayList<Members> members;
}
