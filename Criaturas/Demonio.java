package DarkFantasyUniverse.Criaturas;

public class Demonio extends Criatura{
    private final static String caracteristicas ="Seres nacidos del caos y la desesperación, manifestaciones de odio puro y\n" +
            " corrupción. Sus formas varían desde figuras humanoides con rasgos aberrantes hasta monstruosidades\n" +
            " indescriptibles forjadas en el abismo. Su esencia misma es una maldición,\n" +
            " y allí donde caminan, la tierra se marchita, el aire se vuelve veneno y\n" +
            " las almas caen en la locura. Son astutos, crueles y disfrutan del\n" +
            " sufrimiento ajeno, sirviendo a antiguos pactos o forjando sus propios dominios de horror";

    public Demonio(String nombre, String desccripcion, int puntosVida, int nivel) {
        super(nombre, desccripcion, puntosVida, nivel);

    }

    @Override
    public void mostrarHabilidad() {

        throw new UnsupportedOperationException("Unimplemented method 'mostrarHabilidad'");
    }

    @Override
    public String pelea(int nivel, int puntosVida) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'pelea'");
    }

}
class DemonioFormaAnimal extends Demonio {
    String caracteristica;
    Boolean especial;

    public DemonioFormaAnimal(String nombre, String desccripcion, int puntosVida, int nivel,
    String característica, boolean especial) {
        super(nombre, desccripcion, puntosVida, nivel);
        }
}
class DemonioHumano extends Demonio {
    String caracteristica;
    Boolean especial;

    public DemonioHumano(String nombre, String desccripcion, int puntosVida, int nivel,
    String característica, boolean especial) {
        super(nombre, desccripcion, puntosVida, nivel);
        }
}