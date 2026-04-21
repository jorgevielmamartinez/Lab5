public class GranTurismo extends CocheDeCarreras{
    private int pesoExtraLastre;
    public GranTurismo(String marca,String modelo,int velocidad,int peso){
        super(marca, modelo, velocidad);
        this.pesoExtraLastre=peso;
    }

    @Override
    public String mostrarDatos() {
        String a=super.mostrarDatos();
        System.out.println("Peso: "+pesoExtraLastre);
        return a;
    }

    @Override
    public void competir() {
          if(pesoExtraLastre>140){
              System.out.println("El piloto gestiona bien ");
          }else{
              System.out.println("El piloto no lo gestiona bien");
          }
    }
}
