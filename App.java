
package clase;

public class App {

   
    public static void main(String[] args) {
      
        Persona p = new Alumno ( 0 , "24200123","Juan","Perez");
        System.out.println(p);
        
        TipoDocente tipo=new TipoDocente("001","Auxiliar");
        
        p = new Profesor(0,tipo,"Ax001","Jorge","zavaleta");
        System.err.println(p);
        
        p = new Profesor(0,tipo,"bx991","alejandro","diaz");
        System.err.println(p);
        
        
    }
    
}
