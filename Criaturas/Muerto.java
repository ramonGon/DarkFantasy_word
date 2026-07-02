package DarkFantasyUniverse.Criaturas;

public class Muerto extends Criatura implements fisico{
    private static String caracteristica ="Seres que han regresado del más allá por medios oscuros,\n" +
            "ya sea mediante maldiciones, nigromancia o por el puro odio que se niega a morir.\n" +
            "Algunos conservan fragmentos de su conciencia, mientras que otros son meras cascarillas vacías,\n" +
            "guiadas por la voluntad de una entidad mayor. Su existencia es un insulto a la naturaleza,\n" +
            "y con cada paso, el hedor de la putrefacción y el peso de la muerte impregnan el aire.";

    public Muerto(String nombre, String desccripcion, int puntosVida, int nivel) {
        super(nombre, desccripcion, puntosVida, nivel);

    }

    public Muerto() {
        super();
    }

    @Override
    public void mostrarHabilidad() {

        throw new UnsupportedOperationException("Unimplemented method 'mostrarHabilidad'");
    }
    @Override
    public String pelea(int nivel, int puntosVida) {
        throw new UnsupportedOperationException("Unimplemented method 'pelea'");
    }

    @Override
    public void golpear() {
        int daño=5;
        System.out.println("Golpea con sus puños de hueso generando un daño de: "+daño);
    }
}
class Zombie extends Muerto {
    String caracteristica;
    Boolean especial;
    protected Zombie() {
        super();
    }
    public Zombie(String nombre, String desccripcion, int puntosVida, int nivel, String caracteristica, Boolean especial) {
        super(nombre, desccripcion, puntosVida, nivel);
        this.caracteristica = caracteristica;
        this.especial = especial;
    }

    public Zombie(String caracteristica, Boolean especial) {
        this.caracteristica = caracteristica;
        this.especial = especial;
    }

    public String getCaracteristica() {
        return caracteristica;
    }
    public void setCaracteristica(String caracteristica) {
        this.caracteristica = caracteristica;
    }
    public Boolean getEspecial() {
        return especial;
    }
    public void setEspecial(Boolean especial) {
        this.especial = especial;
    }

}

class Esqueleto extends Muerto {
    String caracteristica;
    Boolean especial;

    public Esqueleto(String nombre, String desccripcion, int puntosVida, int nivel, String caracteristica, Boolean especial) {
        super(nombre, desccripcion, puntosVida, nivel);
        this.caracteristica = caracteristica;
        this.especial = especial;
    }

    public Esqueleto(String caracteristica, Boolean especial) {
        this.caracteristica = caracteristica;
        this.especial = especial;
    }

    public String getCaracteristica() {
        return caracteristica;
    }
    public void setCaracteristica(String caracteristica) {
        this.caracteristica = caracteristica;
    }
    public Boolean getEspecial() {
        return especial;
    }
    public void setEspecial(Boolean especial) {
        this.especial = especial;
    }

}