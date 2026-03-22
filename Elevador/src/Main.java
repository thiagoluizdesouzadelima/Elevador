
public class Main {
    public static void main(String[] args) {

        Elevador elev = new Elevador( false, 1, 10 , 1);
        // TEntativa de subir o elevador com a porta aberta
        elev.subirElevador();
        // fechando a porta do elevador
        elev.abrirfecharElevador();
        // abrindo novamente para evidênciar que a porta está fechada
        elev.abrirfecharElevador();
        // vai dar a mensagem de validação
        elev.subirElevador();
        // agora vou fechar a porta novamente
        elev.abrirfecharElevador();
        // vai funcionar subir um andar
        elev.subirElevador();
        elev.subirElevador();
        elev.subirElevador();
        elev.subirElevador();
        elev.subirElevador();
        elev.subirElevador();
        elev.subirElevador();
        elev.subirElevador();
        elev.subirElevador();
        // validar o numero de andares
        elev.subirElevador();
        // validar o numero de andares
        elev.subirElevador();
        // vou descerElevador  agora
        // primeiro vou abrir e tentar decer o elevador
        elev.abrirfecharElevador();
        elev.descerElevador();
        // Fechando a porta
        elev.abrirfecharElevador();
        // agora vai descer legal !!
        elev.descerElevador();
        elev.descerElevador();
        elev.descerElevador();
        elev.descerElevador();
        elev.descerElevador();
        elev.descerElevador();
        elev.descerElevador();
        elev.descerElevador();
        elev.descerElevador();
        // validar se vai descer
        elev.descerElevador();





    }
}