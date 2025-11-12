package logger;

public class FatalHandler extends Handler {

	@Override
	protected boolean canHandle(Level level) {
		return level == Level.FATAL;
	}
}
