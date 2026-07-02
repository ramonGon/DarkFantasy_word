package DarkFantasyUniverse.Criaturas;

public class Humanoide extends Criatura{
    private static String caracteristicas ="Criaturas que conservan una forma vagamente humana, pero cuyo ser ha sido distorsionado por fuerzas incomprensibles.\n" +
            " Pueden haber sido humanos alguna vez, pero su alma y cuerpo\n" +
            " han sido alterados hasta convertirse en algo distinto:\n" +
            " híbridos con lo impío, abominaciones experimentales o seres malditos cuya humanidad se ha convertido en\n" +
            " un reflejo roto. Aunque aún pueden hablar y razonar, sus mentes están fragmentadas,\n" +
            " y su visión del mundo es la de un cazador observando a su presa.";

    public Humanoide(String nombre, String desccripcion, int puntosVida, int nivel) {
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
class AnimalHumanoid extends Humanoide {
    private String caracteristica;
    private Boolean especial;

    public AnimalHumanoid(String nombre, String desccripcion, int puntosVida, int nivel, String caracteristica, Boolean especial) {
        super(nombre, desccripcion, puntosVida, nivel);
        this.caracteristica = caracteristica;
        this.especial = especial;
    }
}
class Orco extends Humanoide {
    private String caracteristica;
    private Boolean especial;


    public Orco(String nombre, String desccripcion, int puntosVida, int nivel, String caracteristica, Boolean especial) {
        super(nombre, desccripcion, puntosVida, nivel);
        this.caracteristica = caracteristica;
        this.especial = especial;
    }
}
class Hechizero extends Humanoide {
    private String caracteristica;
    private Boolean especial;

    public Hechizero(String nombre, String desccripcion, int puntosVida, int nivel, String caracteristica, Boolean especial) {
        super(nombre, desccripcion, puntosVida, nivel);
        this.caracteristica = caracteristica;
        this.especial = especial;
    }
}