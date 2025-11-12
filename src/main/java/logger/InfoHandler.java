package logger;

public class InfoHandler extends Handler {

	@Override
	protected boolean canHandle(Level level) {
		return level == Level.INFO;
	}
}
