public class Client {

    private Transport pTransport;


    public Client(Logistics factory){
        pTransport = factory.creatTransport();
    }

    public Transport getpTransport() {
        return pTransport;
    }
}
