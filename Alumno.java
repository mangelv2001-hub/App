
package clase;


public class Alumno extends Persona {

    private int creditos;

    public Alumno(int creditos, String codigo, String nombre, String apellidos) {
        super(codigo, nombre, apellidos);
        this.creditos = creditos;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    @Override
    public void RegistrarAsistencia() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public String toString() {
        return "Alumno{"  + "codigo=" + getCodigo() + ", nombre=" + getNombre() + ", apellidos=" + getApellidos() +  ",creditos=" + creditos + '}';
    }
    
    public String rendirExamen(){
        return "rindiendo evaluacion";
    }
  
    
}
