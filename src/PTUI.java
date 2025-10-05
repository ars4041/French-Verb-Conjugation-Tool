import java.util.*;

public class PTUI {

    private static Scanner scan;

    private static Model model;

    private static Set<Verb> verbCheck;

    private static Map<String, Verb> verbs;

    public static void init(String fileName) {
        scan = new Scanner(System.in);
        model = new Model(fileName);
        verbCheck = model.getVerbCheck();
        verbs = model.getVerbs();
    }

    public static void jeInput() {
        System.out.print("Enter je conjugation: ");
        String je = scan.nextLine();
        model.setJeAnswer(je);
    }

    public static void tuInput() {
        System.out.print("Enter tu conjugation: ");
        String tu = scan.nextLine();
        model.setTuAnswer(tu);
    }

    public static void ilInput() {
        System.out.print("Enter il conjugation: ");
        String il = scan.nextLine();
        model.setIlAnswer(il);
    }

    public static void nousInput() {
        System.out.print("Enter nous conjugation: ");
        String nous = scan.nextLine();
        model.setNousAnswer(nous);
    }

    public static void vousInput() {
        System.out.print("Enter vous conjugation: ");
        String vous = scan.nextLine();
        model.setVousAnswer(vous);
    }

    public static void ilsInput() {
        System.out.print("Enter ils conjugation: ");
        String ils = scan.nextLine();
        model.setIlsAnswer(ils);
    }

    public static void conjugationInput() {
        jeInput();
        tuInput();
        ilInput();
        nousInput();
        vousInput();
        ilsInput();
    }

    public static boolean checkJe() {
        return false;
    }

    public static int checkConjugations() {
        return 0;
    }

    public static boolean selectVerb() {
        System.out.println("Enter a verb");
        String verbName = scan.nextLine();
        verbName = verbName.toLowerCase();
        boolean verbFound = model.setCurrentVerb(verbName);
        if (verbFound) {
            System.out.println("Selected verb: " + verbName);
        }
        else {
            System.out.println("Verb not found");
        }
        return verbFound;
    }

    public static void runPTUI() {
        System.out.println("PTUI for French verb conjugations");
        boolean run = true;
        boolean selection = false;
        boolean conjugated = false;
        while (run) {
            while (!selection) {
                selection = selectVerb();
            }
            if (!conjugated) {
                conjugationInput();
                conjugated = true;
            }
        }
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java Model <filename>");
            return;
        }
        String fileName = args[0];
        init(fileName);
        runPTUI();
    }

}
