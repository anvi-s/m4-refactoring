package theater;

/**
 * Represents a theatrical play with a name and a type (e.g., tragedy, comedy).
 */

public class Play {

    private String name;
    private String type;

    public Play(String name, String type) {
        this.setName(name);
        this.setType(type);
    }

    /**
     * Returns the name of the play.
     * @return the play's name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
