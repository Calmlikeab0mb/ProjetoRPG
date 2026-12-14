public class Barbaro extends Personagem {
    private int furia;

    public Barbaro(String nome, int nivel, int furia) {
        super(nome, nivel, 70 + nivel * 10, 4);
        this.furia = furia;
    }

    public int getFuria() {
        return furia;
    }

    @Override
    public int calcularDano() {
        int dano = getNivel() * 2 + furia * 3;
        if (getVida() < getVidaInicial() / 2.0) {
            System.out.println(">>> FÚRIA BÁRBARA ATIVADA! (Vida abaixo de 50% - Dano dobrado!)");
            dano *= 2;
        }
        return dano;
    }
}