import java.util.ArrayList;
import java.util.List;

public class Empresa{
    private List<Empleado> nomina; //sin private todo el paquete puede acceder a esta lista
    private MetodoOrdenamiento metodo;

    public Empresa(MetodoOrdenamiento metodo) {
        this.metodo = metodo;
        nomina = new ArrayList<Empleado>();
        predefinir();
    }

    public List<Empleado> getNomina() {
        return nomina;
    }

    public void predefinir() {
        nomina.add(new Empleado(112, "Juan", "Gerente", 10000, 10, 10));
        nomina.add(new Empleado(313, "Maria", "Coordinadora", 8000, 8, 8));
        nomina.add(new Empleado(111, "Pedro", "Analista", 6000, 6, 6));
        nomina.add(new Empleado(102, "Ana", "Contabilidad", 4000, 4, 4));
        nomina.add(new Empleado(203, "Luis", "Recursos Humanos", 2000, 2, 2));
    }

    public void agregar(Empleado empleado){
        nomina.add(empleado);
    }

    public void ordenarId(){
        metodo.ordenarId(this);
    }

    public void ordenarSueldo(){
        metodo.ordenarSueldo(this);
    }

    public float suma(int index){
        if (nomina.size()==index){
            return 0;
        }else{
            if (nomina.get(index).getCodigo()%2==0){
                return suma(index+1);
            } else {
                return nomina.get(index).getSueldoBase()+suma(index+1);
            }
        }

    }

}
