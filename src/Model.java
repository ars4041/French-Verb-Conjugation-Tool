import java.io.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Model {

    private final Set<Verb> verbCheck = new HashSet<>();

    private final Map<String, Verb> verbs = new HashMap<String, Verb>();

    private Verb currentVerb;

    private String jeAnswer;

    private String tuAnswer;

    private String ilAnswer;

    private String nousAnswer;

    private String vousAnswer;

    private String ilsAnswer;

    public Model(String fileName) {
        File file = new File(fileName);
        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                Verb verb = new Verb(line);
                this.verbCheck.add(verb);
                this.verbs.put(verb.getVerb(), verb);
            }
            reader.close();
            currentVerb = null;
        }
        catch (FileNotFoundException fnfException) {
            System.out.println("Error: file not found");
        }
        catch (IOException ioException) {
            System.out.println("Error: problem reading file");
        }
    }

    public boolean setCurrentVerb(String verbString) {
        Verb tempVerb = new Verb(verbString, true);
        if (this.verbCheck.contains(tempVerb)) {
            this.currentVerb = this.verbs.get(verbString);
            return true;
        }
        return false;
    }

    public Verb getCurrentVerb() {
        return this.currentVerb;
    }

    public Set<Verb> getVerbCheck() {
        return this.verbCheck;
    }

    public Map<String, Verb> getVerbs() {
        return this.verbs;
    }

    public void setJeAnswer(String answer) {
        this.jeAnswer = answer;
    }

    public void setTuAnswer(String answer) {
        this.tuAnswer = answer;
    }

    public void setIlAnswer(String answer) {
        this.ilAnswer = answer;
    }

    public void setNousAnswer(String answer) {
        this.nousAnswer = answer;
    }

    public void setVousAnswer(String answer) {
        this.vousAnswer = answer;
    }

    public void setIlsAnswer(String answer) {
        this.ilsAnswer = answer;
    }

    public String getJeAnswer() {
        return this.jeAnswer;
    }

    public String getTuAnswer() {
        return this.tuAnswer;
    }

    public String getIlAnswer() {
        return this.ilAnswer;
    }

    public String getNousAnswer() {
        return this.nousAnswer;
    }

    public String getVousAnswer() {
        return this.vousAnswer;
    }

    public String getIlsAnswer() {
        return this.ilsAnswer;
    }

    public boolean jeCheck() {
        if (this.currentVerb == null) {
            return false;
        }
        if (this.currentVerb.getJe().equals(this.jeAnswer)) {
            return true;
        }
        return false;
    }

    public boolean tuCheck() {
        if (this.currentVerb == null) {
            return false;
        }
        if (this.currentVerb.getTu().equals(this.tuAnswer)) {
            return true;
        }
        return false;
    }

    public boolean ilCheck() {
        if (this.currentVerb == null) {
            return false;
        }
        if (this.currentVerb.getIl().equals(this.ilAnswer)) {
            return true;
        }
        return false;
    }

    public boolean nousCheck() {
        if (this.currentVerb == null) {
            return false;
        }
        if (this.currentVerb.getNous().equals(this.nousAnswer)) {
            return true;
        }
        return false;
    }

    public boolean vousCheck() {
        if (this.currentVerb == null) {
            return false;
        }
        if (this.currentVerb.getVous().equals(this.vousAnswer)) {
            return true;
        }
        return false;
    }

    public boolean ilsCheck() {
        if (this.currentVerb == null) {
            return false;
        }
        if (this.currentVerb.getIls().equals(this.ilsAnswer)) {
            return true;
        }
        return false;
    }

}
