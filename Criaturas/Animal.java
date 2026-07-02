package DarkFantasyUniverse.Criaturas;

public class Animal extends Criatura{
    private static String caracteristias= "Bestias que han trascendido su naturaleza instintiva para\n" +
            " convertirse en depredadores de pesadilla. Ya sea por influencia oscura, maldiciones o\n" +
            " una evolución antinatural, estos seres han dejado atrás cualquier vestigio\n" +
            " de su existencia anterior. Sus ojos reflejan una inteligencia inhumana,\n" +
            " y sus cuerpos han desarrollado características monstruosas: garras serradas,\n" +
            " fauces capaces de partir el acero, piel impenetrable y un insaciable deseo de cazar.";


    public Animal(String nombre, String desccripcion, int puntosVida, int nivel) {
        super(nombre, desccripcion, puntosVida, nivel);

    }

    public Animal() {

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
class Dragon extends Animal {
    private String caracteristica;
    private Boolean especial;

    public Dragon() {
    }

    public Dragon(String nombre, String desccripcion, int puntosVida, int nivel, String caracteristica, Boolean especial) {
        super(nombre, desccripcion, puntosVida, nivel);
        this.caracteristica = caracteristica;
        this.especial = especial;
    }

    public Dragon(String caracteristica, Boolean especial) {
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

    @Override
    public void mostrarHabilidad() {

    }
    @Override
    public String pelea(int nivel, int puntosVida) {
        return "";
    }
}