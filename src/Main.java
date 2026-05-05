//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        RegistroDisquera departamentoMarketing = RegistroDisquera.getInstance();
        RegistroDisquera departamentoProduccion = RegistroDisquera.getInstance();

        departamentoMarketing.registrarArtista("Benito Antonio MARTINEZ Ocasio");
        departamentoMarketing.registrarArtista("DUKI");
        departamentoProduccion.registrarArtista("escroto travieso");

        departamentoProduccion.mostrarArtista();

        System.out.println("Estan en el mismo espacio?" + (departamentoMarketing == departamentoProduccion));

    }
}