
package modelo;

import controlador.Controlador;
import vista.Vista;

public class Principal {
    
    public static void main(String[] args) {
        Modelo      mo = new Modelo();
        Vista       vi = new Vista();
        Controlador co = new Controlador(mo, vi);
        co.Iniciar();
        vi.setVisible(true);
    }
    
}
