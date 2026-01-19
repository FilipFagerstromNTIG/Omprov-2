public class Principal extends Personal {
    private String skola;

    public Principal(String namn, int månadslön, String skola) {
        super(namn, månadslön);
        this.namn = namn;
        this.månadslön = månadslön;
        this.skola = skola;
    }

    public void arbeta() {
        System.out.println(namn + " styr över " + skola);
    }
}