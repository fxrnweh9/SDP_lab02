public class SeaLogistics implements Logistics {

    @Override
    public Transport creatTransport() {
        return new Ship();
    }
}
