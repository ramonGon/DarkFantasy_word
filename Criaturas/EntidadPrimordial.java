package DarkFantasyUniverse.Criaturas;

public class EntidadPrimordial extends Criatura{
    private static String caracteristicas = "Seres que existían antes de la creación del mundo,\n"+
    " dioses olvidados o avatares del caos puro. No tienen una forma física fija y a menudo solo\n"+
    " pueden manifestarse parcialmente en la realidad. Su poder es tal que incluso las criaturas más temibles los temen";

    public EntidadPrimordial(String descripcion) {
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
    
}
