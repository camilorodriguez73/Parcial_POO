
//Camilo Andres Rodriguez Prada (20252007034)

public class Pokemon {
    public int id;
    public String nombre;
    public String[] tipos = new String[2];
    public double puntosVida;
    public int nivel; //Mi atributo punto 3.

    public void consumirVida(int cantidad){
        puntosVida = puntosVida - cantidad;
    }

    public void recargarVida(int cantidad){
        puntosVida = puntosVida + cantidad;
    }

    public double obtenerVida(){
        return puntosVida;
    }

    public String[] obtenerTipos(){
        return tipos;
    }
}

class Principal {
    public static void main (String[] args){
        Pokemon pokemon1 = new Pokemon();
        Pokemon pokemon2 = new Pokemon();

        pokemon1.nombre = "Charmander.";
        pokemon2.nombre = "Pikachu.";

    }
}