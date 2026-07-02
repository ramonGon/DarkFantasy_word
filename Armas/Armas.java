package DarkFantasyUniverse.Armas;

public class Armas {
    private String nombre;
    private int daño;
    private String efectoEspecial;

    public Armas(String nombre, int daño, String efectoEspecial) {
        this.nombre = nombre;
        this.daño = daño;
        this.efectoEspecial = efectoEspecial;
    }

    public String getDescripcion() {
        return nombre + " (Daño: " + daño + ") - " + efectoEspecial;
    }
}
