public class Verb {

    private String line;

    private String verb;

    private String translation;

    private String je;

    private String tu;

    private String il;

    private String nous;

    private String vous;

    private String ils;

    private boolean isApostrif;

    public Verb(String line) {
        this.line = line;

        int ind = 0;
        while (line.charAt(ind) != '–') {
            ind++;
        }
        this.verb = line.substring(0,ind - 1);
        line = line.substring(ind + 2);
        ind = 0;
        while (line.charAt(ind) != ':') {
            ind++;
        }
        this.translation = line.substring(0,ind);
        line = line.substring(ind + 2);
        String[] conjugations = line.split(",");
        this.je = conjugations[0];
        this.tu = conjugations[1].substring(1);
        this.il = conjugations[2].substring(1);
        this.nous = conjugations[3].substring(1);
        this.vous = conjugations[4].substring(1);
        this.ils = conjugations[5].substring(1);

        this.isApostrif = this.je.startsWith("j'");

    }

    public Verb(String verb, boolean isSelection) {
        this.verb = verb;
    }

    public String getVerb() {
        return this.verb;
    }

    public String getTranslation() {
        return this.translation;
    }

    public String getJe() {
        return this.je;
    }

    public String getTu() {
        return this.tu;
    }

    public String getIl() {
        return this.il;
    }

    public String getNous() {
        return this.nous;
    }

    public String getVous() {
        return this.vous;
    }

    public String getIls() {
        return this.ils;
    }

    public boolean getIsApostrif() {
        return this.isApostrif;
    }

    @Override
    public String toString() {
        return this.line;
    }

    @Override
    public boolean equals(Object other) {
        boolean result = false;
        if (other instanceof Verb) {
            Verb otherVerb = (Verb) other;
            if (this.verb.equals(otherVerb.getVerb())) {
                result = true;
            }
        }
        return result;
    }

    @Override
    public int hashCode() {
        return this.verb.hashCode();
    }
}
