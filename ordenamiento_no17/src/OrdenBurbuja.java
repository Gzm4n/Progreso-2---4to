public class OrdenBurbuja implements MetodoOrdenamiento {

    @Override
    public void ordenarId(Empresa empresa) {
        Empleado aux;
        for (int i = 0; i < empresa.getNomina().size() - 1; i++){
            for (int j = i + 1; j < empresa.getNomina().size(); j++){
                if (empresa.getNomina().get(i).getCodigo() > empresa.getNomina().get(j).getCodigo()){
                    aux = empresa.getNomina().get(i);
                    empresa.getNomina().set(i, empresa.getNomina().get(j));
                    empresa.getNomina().set(j, aux);
                }
            }
        }
    }
    @Override
    public void ordenarSueldo(Empresa empresa) {
        Empleado aux;
        for (int i = 0; i < empresa.getNomina().size() - 1; i++){
            for (int j = i + 1; j < empresa.getNomina().size(); j++){
                if (empresa.getNomina().get(i).getSueldoBase() > empresa.getNomina().get(j).getSueldoBase()){
                    aux = empresa.getNomina().get(i);
                    empresa.getNomina().set(i, empresa.getNomina().get(j));
                    empresa.getNomina().set(j, aux);
                }
            }
        }
    }
}
