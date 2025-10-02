public class Elev {
    private String nume;

    public Elev(String nume) {
        this.nume = nume;
    }

    public void invata(String materie) {
        System.out.println("Elevul " + nume + " învață materia: " + materie + ".");
    }

}



