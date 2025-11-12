package logger;

public class ErrorHandler extends Handler {

	@Override
	protected boolean canHandle(Level level) {
		return level == Level.ERROR;
	}
}
