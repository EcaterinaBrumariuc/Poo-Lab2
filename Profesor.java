public class Profesor {
        private String nume;
        private String materie;

        public Profesor(String nume, String materie) {
            this.nume = nume;
            this.materie = materie;
        }

        public void preda() {
            System.out.println("Profesorul " + nume + " începe să predea materia " + materie + ".");
        }

        public String getMaterie() {
            return materie;
        }


}
