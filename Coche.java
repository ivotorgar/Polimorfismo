// Clase Coche
class Coche {
    private String modelo;
    private boolean motor;
    private int ruedas;
    private int cilindros;

    public Coche(int cilindros, String modelo) {
        this.cilindros = cilindros;
        this.modelo = modelo;
        this.ruedas = 4;
        this.motor = true;
    }

    public String getModelo() {
        return modelo;
    }

    public boolean isMotor() {
        return motor;
    }

    public int getRuedas() {
        return ruedas;
    }

    public int getCilindros() {
        return cilindros;
    }

    public void arrancar() {
        System.out.println("El coche está arrancando");
    }

    public void acelerar() {
        System.out.println("El coche está acelerando");
    }

    public void frenar() {
        System.out.println("El coche está frenando");
    }
}
