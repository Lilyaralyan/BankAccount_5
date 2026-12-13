public class ExternalGateway {
    public int sendXml(String xml) {
        if (xml.contains("<amount>0.0</amount>")) {
            return 1;
        }
        return 0;
    }
}