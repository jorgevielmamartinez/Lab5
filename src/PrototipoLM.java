public class PrototipoLM extends CocheDeCarreras{
    private boolean sistemaHibrido;
    public PrototipoLM(String marca,String modelo,int velocidad,boolean sistemaHibrido){
        super(marca, modelo, velocidad);
        this.sistemaHibrido=sistemaHibrido;
    }

    @Override
    public String mostrarDatos() {
        String a=super.mostrarDatos();
        a+="Sistema hibrido: "+sistemaHibrido;
        return a;
    }

    @Override
    public void competir() {
        if(sistemaHibrido==true){
            System.out.println("El vehiculo usa motor hibrido");
        }else{
            System.out.println("El vehiculo usa solo combustion");
        }
    }
}
