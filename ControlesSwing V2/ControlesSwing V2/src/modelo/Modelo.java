
package modelo;

public class Modelo {
    //Atributos de la clase
    private float val1;
    private float val2;

    //Constructores
    public Modelo() {
    }

    public Modelo(float val1, float val2) {
        this.val1 = val1;
        this.val2 = val2;
    }

    //Métodos get y set
    public float getVal1() {
        return val1;
    }

    public void setVal1(float val1) {
        this.val1 = val1;
    }

    public float getVal2() {
        return val2;
    }

    public void setVal2(float val2) {
        this.val2 = val2;
    }
    
    //Métodos adicionales
    
    public float Sumar(float val1, float val2){
        return val1 + val2;
    }
    
     public float Restar(float val1, float val2){
        return val1 - val2;
    }
     
    public float Multiplicar(float val1, float val2){
        return val1 * val2;
    }
    
    public float Dividir(float val1, float val2){
        if(val2 == 0)
            return -99;
        else
            return val1 / val2;
    }
}
