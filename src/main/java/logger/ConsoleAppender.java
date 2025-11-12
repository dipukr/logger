package logger;

public class ConsoleAppender implements Appender {
	
	private Formatter formatter;
	
	public ConsoleAppender(Formatter formatter) {
		this.formatter = formatter;
	}

	@Override
	public void append(Message message) {
		System.out.println(formatter.format(message));
	}
}
