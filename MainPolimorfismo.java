public class MainPolimorfismo {
    public static void main(String[] args) {

        Coche coche1 = new CocheDeportivo(8, "Ferrari");
        Coche coche2 = new CocheElectrico(0, "Tesla");
        Coche coche3 = new CocheTodoterreno(6, "G wagon");

        coche1.acelerar();
        coche2.arrancar();
        coche3.frenar();
    }
}
