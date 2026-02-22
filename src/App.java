import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws Exception {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("primos.dat"))){
            for(int i = 0; i <= 500; i++){
                if (esPrimo.esPrimo(i)) {
                    bw.write(Integer.toString(i));
                    bw.newLine();
                }
            }
            System.out.println("Fichero creado");
        }catch(IOException e){
            System.out.println("Error al escribir " + e.getMessage());
        }
    }
}
