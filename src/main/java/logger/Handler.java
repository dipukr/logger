package logger;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class Handler {

	protected Handler next;
	protected List<Appender> appenders = new CopyOnWriteArrayList<>();
	
	public void subsribe(Appender observer) {
		appenders.add(observer);
	}
	
	public void notifyObservers(Message message) {
		for (Appender appender: appenders)
			appender.append(message);
	}
	
	public void handle(Message message) {
		if (canHandle(message.level()))
			notifyObservers(message);
		if (next != null)
			next.handle(message);
	}
	
	public void setNext(Handler next) {
		this.next = next;
	}
	
	protected abstract boolean canHandle(Level level);
}
