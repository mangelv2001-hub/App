
package clase;



public class Profesor extends Persona {

    private int horas;
    private TipoDocente tipo;

    public Profesor(int horas, TipoDocente tipo, String codigo, String nombre, String apellidos) {
        super(codigo, nombre, apellidos);
        this.horas = horas;
        this.tipo = tipo;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public TipoDocente getTipo() {
        return tipo;
    }

    public void setTipo(TipoDocente tipo) {
        this.tipo = tipo;
    }

   
   

    
    public String PreparaEvaluacion(){
        return"prepara evaluacion";
    }
    

    @Override
    public void RegistrarAsistencia() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public String toString() {
        return "Profesor{" + "codigo=" + getCodigo() + ", nombre=" + getNombre() + ", apellidos=" + getApellidos()  + ",horas=" + horas + ", tipo=" + tipo + '}';
    }

  
    
    
    
    
}
