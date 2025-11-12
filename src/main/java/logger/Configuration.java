package logger;

public class Configuration {

	private static final Handler info = new InfoHandler();
	private static final Handler warn = new WarnHandler();
	private static final Handler error = new ErrorHandler();
	private static final Handler debug = new DebugHandler();
	private static final Handler fatal = new FatalHandler();
	
	public static Handler build() {
		debug.setNext(info);
		info.setNext(warn);
		warn.setNext(error);
		error.setNext(fatal);
		return debug;
	}
	
	public static void addAppenderForLevel(Level level, Appender appender) {
		switch (level) {
			case INFO -> info.subsribe(appender);
			case WARN -> warn.subsribe(appender);
			case ERROR -> error.subsribe(appender);
			case DEBUG -> debug.subsribe(appender);
			case FATAL -> fatal.subsribe(appender);
		}
	}
}
