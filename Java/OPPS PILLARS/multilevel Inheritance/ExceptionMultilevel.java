public class ExceptionMultilevel {
    static class AppException extends Exception { }
    static class DbException extends AppException { }
    static class ConnectionException extends DbException { }

    static void connect() throws ConnectionException { throw new ConnectionException(); }

    public static void main(String[] args) {
        try {
            connect();
        } catch (AppException e) {                  // top parent catches the grandchild
            System.out.println("Caught: " + e.getClass().getSimpleName());
        }
    }
}
