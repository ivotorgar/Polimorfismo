class CocheDeportivo extends Coche {
    public CocheDeportivo(int cilindros, String modelo) {
        super(cilindros, modelo);
    }

    @Override
    public void acelerar() {
        System.out.println("El coche deportivo acelera muy rápido");
    }
}

class CocheElectrico extends Coche {
    public CocheElectrico(int cilindros, String modelo) {
        super(cilindros, modelo);
    }

    @Override
    public void arrancar() {
        System.out.println("El coche eléctrico arranca en silencio");
    }
}

class CocheTodoterreno extends Coche {
    public CocheTodoterreno(int cilindros, String modelo) {
        super(cilindros, modelo);
    }

    @Override
    public void frenar() {
        System.out.println("El todoterreno frena sobre terreno irregular");
    }
}
