package logger;

public class Logger {
	
	private static final Logger INSTANCE = new Logger();
	private Handler handlers;
	
	private Logger() {
		this.handlers = Configuration.build();
	}
	
	public static Logger getInstance() {
		return INSTANCE;
	}
	
	public void log(Level level, String what) {
		Message message = new Message(level, what, System.currentTimeMillis());
		handlers.handle(message);
	}
	
	public void info(String message)  {log(Level.INFO, message);}
	public void warn(String message)  {log(Level.WARN, message);}
	public void error(String message) {log(Level.ERROR, message);}
	public void debug(String message) {log(Level.DEBUG, message);}
	public void fatal(String message) {log(Level.FATAL, message);}
}
