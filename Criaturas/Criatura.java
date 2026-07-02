package DarkFantasyUniverse.Criaturas;
import java.util.List;
import java.util.Map;

abstract class Criatura {
    protected String nombre;
    protected String descripcion;
    protected int puntosVida;
    protected int nivel;
    //protected Map<String,List<AbilidadesHerramientas>> abilidades;

public Criatura(String nombre, String desccripcion, int puntosVida, int nivel) {
    super();
}

    public Criatura() {
    //TODO Auto-generated constructor stub
}

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() {
        return nombre;
    }
    public int getNivel() {
        return nivel;
    }public void setNivel(int nivel) {
        this.nivel = nivel;
    }
    public int getPuntosVida() {
        return puntosVida;
    }
    public void setPuntosVida(int puntosVida) {
        this.puntosVida = puntosVida;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    @Override
    public String toString() {
        // TODO Auto-generated method stub
    
        return super.toString();
    }

    public abstract void mostrarHabilidad();
    public abstract String pelea(int nivel, int puntosVida);
    public void info() {
        System.out.println("Nombre: " + nombre + ", Nivel: " + nivel+ "\nDescripción: "+descripcion);
    }
}