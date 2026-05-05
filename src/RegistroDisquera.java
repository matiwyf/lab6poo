import java.util.ArrayList;
import java.util.List;

public class RegistroDisquera {
    private static RegistroDisquera instance;
    private List<String> artistasDisqueras;
    private RegistroDisquera() {
        this.artistasDisqueras = new ArrayList<>();
    }

    public static RegistroDisquera getInstance() {
        if (instance == null) {
            instance = new RegistroDisquera();
        }
        return instance;
    }
    public void registrarArtista(String nombre){
        this.artistasDisqueras.add(nombre);
    }
    public void mostrarArtista(){
        System.out.println("Artista: " + artistasDisqueras);
        for(String nombre : artistasDisqueras){
            System.out.println(nombre);
        }
    }
}
