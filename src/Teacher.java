public class Teacher extends Personal {
    private String ämne;
    private int antal_klasser;

    public Teacher(String namn, int månadslön, String ämne) {
        super(namn, månadslön);
        this.namn = namn;
        this.månadslön = månadslön;
        this.ämne = ämne;
        this.antal_klasser = antal_klasser;
    }

    public void add_klass() {
        antal_klasser++;
    }

    public void remove_klass() {
        antal_klasser--;
    }

    public void arbeta() {
        System.out.println(namn + " undervisar i " + ämne + " med " + antal_klasser + " antal klasser");
    }
}