public class CardTester {
    public static void main(String[] args) {

        Tarjeta card = new Vacaciones("Amy");
        card.saludar();

        card = new SanValentin("Bob", 3);
        card.saludar();

        card = new Aniversario("Cindy", 17);
        card.saludar();
    }
}

//a) ¿Qué imprime el programa?

//El programa imprime tres saludos distintos según el tipo de tarjeta que se crea.

// Querido Amy,
// Saludos veraniegos!
// Querido Bob,
// Con amor y besos,
// X
// X
// X
// Querido Cindy,
// Feliz 17 Aniversario

//b) Asignaciones:

//c = new SanValentin("Debby", 8);
//Correcta, porque SanValentin hereda de Tarjeta.

//b = new SanValentin("Elroy", 3);
// Incorrecta, porque SanValentin no es un Aniversario.

//v = new SanValentin("Fiona", 3);
// Correcta, porque el tipo de la variable y del objeto coinciden.

//h = new Aniversario("Greg", 35);
// Incorrecta, porque Aniversario no hereda de Vacaciones.