package parabank.utils;

public enum LoginCredentials {

    PARABANK_VALID_USERNAME("TESTAUTO"),
    PARABANK_VALID_PASSWORD("TESTAUTO12345!."),

    PARABANK_INVALID_USERNAME(""),
    PARABANK_INVALID_PASSWORD("");

    private final String text;

    LoginCredentials(final String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text;
    }
}