public class OrdenInsercion implements MetodoOrdenamiento{
    @Override
    public void ordenarId(Empresa empresa){
        Empleado aux;
        int j;

        for(int i = 1; i <empresa.getNomina().size(); i++){
            j = i-1;
            aux = empresa.getNomina().get(i);

            while(j >= 0 && empresa.getNomina().get(j).getCodigo() > aux.getCodigo()){
                empresa.getNomina().set(j+1, empresa.getNomina().get(j));
                j--;
            }
            empresa.getNomina().set(j+1, aux);
        }
    }

    @Override
    public void ordenarSueldo(Empresa empresa) {
        Empleado aux;
        int j;

        for(int i = 1; i <empresa.getNomina().size(); i++){
            j = i-1;
            aux = empresa.getNomina().get(i);

            while(j >= 0 && empresa.getNomina().get(j).getSueldoBase() > aux.getSueldoBase()){
                empresa.getNomina().set(j+1, empresa.getNomina().get(j));
                j--;
            }
            empresa.getNomina().set(j+1, aux);
        }
    }

}
