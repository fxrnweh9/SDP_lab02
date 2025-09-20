public class RoadLogistics implements Logistics{

    @Override
    public Transport creatTransport() {
        return new Truck();
    }
}
