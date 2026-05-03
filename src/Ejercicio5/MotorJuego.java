package Ejercicio5;

abstract class Entidad { int x, y; }

abstract class SerVivo extends Entidad {
    int puntosVida;
    abstract void recibirDanio(int danio);
}

// habilidades especiales (Chakra)
interface HabilidadEspecial { void usarPoderMaximo(); }

class Naruto extends SerVivo implements HabilidadEspecial {
    public Naruto() { this.puntosVida = 150; } // Naruto tiene más vida (Uzunaki)

    @Override
    public void recibirDanio(int d) { puntosVida -= d; }

    @Override
    public void usarPoderMaximo() {
        System.out.println("¡Naruto prepara su RASENGAN!");
    }
}

class Sasuke extends SerVivo implements HabilidadEspecial {
    public Sasuke() { this.puntosVida = 130; } // Sasuke es más ágil

    @Override
    public void recibirDanio(int d) {
        // Sasuke esquiva un poco de daño gracias a su Sharingan
        int danioFinal = d - 5;
        if(danioFinal < 0) danioFinal = 0;
        puntosVida -= danioFinal;
    }

    @Override
    public void usarPoderMaximo() {
        System.out.println("¡Sasuke activa su SHARINGAN!");
    }
}