
/** Тип матчу спортивної ліги. */
public enum MatchKind {
    LEAGUE("Чемпіонат"),
    PLAYOFF("Плей-оф");

    private final String label;

    MatchKind(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
