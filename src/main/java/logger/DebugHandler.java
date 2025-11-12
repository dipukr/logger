package logger;

public class DebugHandler extends Handler  {

	@Override
	protected boolean canHandle(Level level) {
		return level == Level.DEBUG;
	}
}
