public class Elevador {
    private boolean estadoPorta;
    private int Andar;
    private int maxAndar;
    private int minAndar;


    public Elevador( boolean Estado, int Andar, int maxAndar, int minAndar){
        setEstadoPorta(Estado);
        setAndar(Andar);
        setmaxAndar(maxAndar);
        setMinAndar(minAndar);

    }
    public boolean getEstadoPorta(){ return estadoPorta;}

    public void setEstadoPorta(boolean Estado){
        this.estadoPorta = Estado;
    }

    public int getMinAndar(){ return minAndar;}

    public void setMinAndar(int minAndar){
        this.minAndar = minAndar;
    }
    public int getAndar(){ return Andar;}

    public void setAndar(int Andar){
        this.Andar= Andar;
    }

    public int getmaxAndar(){
        return maxAndar;
    }

    public void setmaxAndar( int maxAndar){
        this.maxAndar= maxAndar;
    }

    public void abrirfecharElevador(){
        if(estadoPorta == false){

            System.out.println("Fechando a porta... a porta está fechada ");
            estadoPorta = true;
        }else{
            System.out.println("Abrindo a porta ");
            estadoPorta = false;
        }
    }

    public void  subirElevador(){
        if(Andar<maxAndar && estadoPorta == true ){
            System.out.println("Você está no andar: "+Andar );
            System.out.println("subindo... ");

            Andar = Andar + 1;
            System.out.println("Andar: "+Andar);
        }else if (Andar<maxAndar && estadoPorta == false ){
            System.out.println("Primeiro Feche a porta;");
        }
        else if(Andar==maxAndar && estadoPorta == true){
            System.out.println("Não é possível subir mais, foi atingido o andar máximo;"+maxAndar);

        }
    }

    public void descerElevador(){
        if(Andar>=minAndar && estadoPorta == true ){
            System.out.println("Você está no andar: "+Andar );
            System.out.println("Descendo... ");
            if(Andar!=minAndar){
                Andar = Andar - 1;
            }else if(Andar==minAndar && estadoPorta == true){
                System.out.println("Não é possível decer mais, foi atingido o andar minimo;"+minAndar);

            }
            System.out.println("Andar: "+Andar);
        }else if (Andar>=minAndar && estadoPorta == false ){
            System.out.println("Primeiro Feche a porta;");
        }
    }


}
