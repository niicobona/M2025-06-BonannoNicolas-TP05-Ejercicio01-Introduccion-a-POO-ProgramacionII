
package simulacionnaveespacial;


public class SimulacionNaveEspacial {

 
    public static void main(String[] args) {
       NaveEspacial nave01 = new NaveEspacial();
       nave01.nombre = "A520";
       nave01.combustible = 50;
       
       nave01.mostrarEstado();                     //Estado inicial de la nave.
        System.out.println("----------------");
       nave01.despegar();                            //Nave despegando, consume 10 unidades de conbustible para el despegue.
       nave01.avanzar(15);                          //Nave avanzando, consume 2 unidades de combustible por km recorrido.
       nave01.recargarCombustible(91);     //Recarga de combustible, se agrego un limite de combustible (100u) para indicar tanque lleno.
       nave01.avanzar(40);                         //Avanze de la nave luego de recargar combustible. (consumo = 80u)
       System.out.println("----------------");
       nave01.mostrarEstado();                   //Estado final de la nave.
    }
    
}
