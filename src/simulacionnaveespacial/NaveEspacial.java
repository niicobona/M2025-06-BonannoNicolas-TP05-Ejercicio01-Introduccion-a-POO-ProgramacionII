
package simulacionnaveespacial;


public class NaveEspacial {
    String nombre;
    int combustible;
    private final int LIMITE_COMBUSTIBLE = 100;
    
    
    public void despegar(){
        if (combustible >= 10) {
            combustible -= 10;
            System.out.println(nombre + " ha despegado. Combustible restante: " + combustible);
        } else {
            System.out.println("No hay suficiente combustible para despegar.");
        }        
    }
    
   public  void avanzar(int distancia) {
       int consumo = distancia * 2;           // Por ejemplo la nave consume 2 unidades de combustible por km.
        if (combustible >= consumo) {
            combustible -= consumo;
            System.out.println(nombre + " avanzo " + distancia + " km. Combustible restante: " + combustible);
        } else {
            System.out.println("No hay suficiente combustible para avanzar " + distancia + " km.");
         }
   }
   public void recargarCombustible(int cantidad) {
       if (combustible + cantidad <= LIMITE_COMBUSTIBLE) {
            combustible += cantidad;
            System.out.println("Se recargaron " + cantidad + " unidades. Combustible actual: " + combustible);
        } else {
            combustible = LIMITE_COMBUSTIBLE;
            System.out.println("Recarga excedida. El tanque se lleno al maximo (" + LIMITE_COMBUSTIBLE + ").");
        } 
    }
    
    public void mostrarEstado(){
         System.out.println("Nave: " + nombre + " | Combustible: " + combustible);
    }
}
