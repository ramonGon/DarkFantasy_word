package DarkFantasyUniverse.Objetos;

public class Objetos {
    private String nombre;
    private String efecto;

    public Objetos(String nombre, String efecto) {
        this.nombre = nombre;
        this.efecto = efecto;
    }

    public String getDescripcion() {
        return nombre + " - " + efecto;
    }
}
