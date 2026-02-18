package logging;

public interface ILogger {
    void info(String message);
    void warn(String message);
    void error(String message);
    void pass(String message);
    void fail(String message);
    void fail(Throwable t);
}
