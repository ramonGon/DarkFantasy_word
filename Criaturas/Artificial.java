package DarkFantasyUniverse.Criaturas;

public class Artificial extends Criatura{
    private static String caracteristicas ="Criaturas creadas por manos mortales o deidades olvidadas,\n" +
            " pero que han trascendido su propósito original. Algunos fueron diseñados como herramientas,\n" +
            " guardianes o armas de guerra, pero su conciencia emergente los llevó a cuestionar su existencia,\n" +
            " y muchos ahora recorren el mundo como entidades autónomas y peligrosas.\n" +
            " Su lógica fría puede ser aún más aterradora que la más cruel de las mentes demoníacas.";

    public Artificial(String nombre, String desccripcion, int puntosVida, int nivel) {
        super(nombre, desccripcion, puntosVida, nivel);
    }

    public Artificial() {
    }

    public Artificial(String nombre, int nivel) {
    }

    @Override
    public void mostrarHabilidad() {

    }

    @Override
    public String pelea(int nivel, int puntosVida) {
        return "";
    }
}

class Golem extends Artificial {
        String caracteristica;
        Boolean especial;

        public Golem(String nombre, String desccripcion, int puntosVida, int nivel, String caracteristica, Boolean especial) {
            super(nombre, desccripcion, puntosVida, nivel);
            this.caracteristica = caracteristica;
            this.especial = especial;
        }
}
