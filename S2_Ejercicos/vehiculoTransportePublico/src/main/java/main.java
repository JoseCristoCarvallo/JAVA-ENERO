import transportePublico.Microbus;

public class main {
    public static void main(String[] args) {
        Microbus microbus1= new Microbus("4312-MA", "El microbús sale del Mercado Oriental, pasa por Avenida Bolívar, Metrocentro y la Rotonda Rubén Darío, y finaliza su recorrido en la UCA.", 20);
        System.out.println(microbus1);
        String nuevaRuta= ("El microbús inicia en Ciudad Sandino, recorre la Carretera Nueva a León, pasa por la UNI, continúa hacia la Rotonda Cristo Rey y finaliza su recorrido en el Mercado Oriental.");

        microbus1.setRuta(nuevaRuta);

        System.out.println(microbus1);


    }
}

