public class Main {
    public static void main(String[] args) {
        Profesor prof = new Profesor("Braga Mihail", "Matematică");
        Elev elev = new Elev("Ion");
        Lectie lectie = new Lectie(prof, elev);

        lectie.incepe();
    }
}
