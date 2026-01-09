package oncall.exception;

public enum ErrorMessage {
    INVALID("유효하지 않은 입력 값입니다. 다시 입력해 주세요.");

    private final String message;
    private static final String ERROR_PREFIX = "[ERROR] ";

    ErrorMessage(String message){
        this.message = ERROR_PREFIX + message;
    }

    public String getMessage() {
        return message;
    }
}
