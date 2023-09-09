package OtherClasses;

public enum Languages {
    CZECH("Čeština"), ENGLISH("English");

    private final String language;

    Languages(String language) {
        this.language = language;
    }

    @Override
    public String toString() {
        return language;
    }

    public String getName() {
        return name();
    }
}
