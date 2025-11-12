package logger;

public class WarnHandler extends Handler {

	@Override
	protected boolean canHandle(Level level) {
		return level == Level.WARN;
	}
}
