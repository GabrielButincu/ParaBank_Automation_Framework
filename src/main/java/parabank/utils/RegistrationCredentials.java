package parabank.utils;

public enum RegistrationCredentials {

    PARABANK_VALID_USERNAME("TESTAUTO12345!."),
    PARABANK_VALID_PASSWORD("TESTAUTO");


    private final String text;

    RegistrationCredentials(final String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text;
    }
}

