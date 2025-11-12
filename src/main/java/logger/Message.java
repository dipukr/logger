package logger;

public class Message {

	private Level level;
	private String message;
	private long time;
	
	public Message(Level level, String message, long time) {
		this.level = level;
		this.message = message;
		this.time = time;
	}
	
	public Level level() {
		return level;
	}
	
	public String message() {
		return message;
	}
	
	public long time() {
		return time;
	}
	
}
