package DarkFantasyUniverse.Criaturas;

public class Mutante extends Criatura{
    private static String carateristicas="Criaturas nacidas de la deformidad y el error de la naturaleza o la ciencia blasfema.\n" +
            " Algunos fueron humanos antes de ser corrompidos por fuerzas desconocidas,\n" +
            " otros son el resultado de experimentos fallidos o la exposición a energías prohibidas.\n" +
            " Sus cuerpos son amalgamas de carne retorcida, extremidades adicionales y\n" +
            " órganos en constante mutación, volviéndolos impredecibles y aterradoramente resistentes.\n" +
            " No conocen la estabilidad, pues su carne nunca deja de transformarse en algo aún más grotesco.";

    public Mutante(String nombre, String desccripcion, int puntosVida, int nivel) {
        super(nombre, desccripcion, puntosVida, nivel);

    }


    @Override
    public void mostrarHabilidad() {

        throw new UnsupportedOperationException("Unimplemented method 'mostrarHabilidad'");
    }

    @Override
    public String pelea(int nivel, int puntosVida) {
        throw new UnsupportedOperationException("Unimplemented method 'pelea'");
    }

}