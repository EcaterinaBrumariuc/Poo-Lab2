public class Lectie {
    private Profesor profesor;
    private Elev elev;

    public Lectie(Profesor profesor, Elev elev) {
        this.profesor = profesor;
        this.elev = elev;
    }

    public void incepe() {
        System.out.println("Lecția a început!");
        profesor.preda();
        elev.invata(profesor.getMaterie());
        System.out.println("Lecția s-a încheiat.");
    }
}
