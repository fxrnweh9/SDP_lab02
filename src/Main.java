public class Main {
    public static void main(String[] args){

        Logistics roadLogistics = new RoadLogistics();
        Client roadClient = new Client(roadLogistics);
        Transport truck = roadClient.getpTransport();

        Logistics seaLogistics = new SeaLogistics();
        Client seaClient = new Client(seaLogistics);
        Transport ship = seaClient.getpTransport();
        ship.deliver();
    }
}