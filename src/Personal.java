public class Personal {
    protected String namn;
    protected int månadslön;

    public String getNamn() {
        return namn;
    }

    public int getMånadslön() {
        return månadslön;
    }

    public void setMånadsLön() {
        this.månadslön = månadslön;
    }

    public void arbeta() {
        System.out.println(namn + "arbetar");
    }

    public Personal(String namn, int månadslön) {
        this.namn = namn;
        this.månadslön = månadslön;
    }
}