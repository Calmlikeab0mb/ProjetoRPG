public class Arena {
    private Personagem[] lugares = new Personagem[10];
    private int totalDano = 0;
    private int derrotadosGuerreiro = 0;
    private int derrotadosMago = 0;
    private int derrotadosArqueiro = 0;
    private int derrotadosBarbaro = 0;
    private int pocoesUsadas = 0;

    public int buscar(String nome) {
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null && lugares[i].getNome().equals(nome)) {
                return i;
            }
        }
        return -1;
    }

    public void cadastrar(Personagem p) {
        if (buscar(p.getNome()) != -1) {
            System.out.println("Nome já cadastrado na arena.");
            return;
        }
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] == null) {
                lugares[i] = p;
                System.out.println("Personagem cadastrado no lugar " + (i + 1) + ".");
                return;
            }
        }
        System.out.println("Arena lotada.");
    }

    private String getNomeClasse(Personagem p) {
        if (p instanceof Guerreiro) return "Guerreiro";
        if (p instanceof Mago) return "Mago";
        if (p instanceof Arqueiro) return "Arqueiro";
        return "Bárbaro";
    }

    public void listar() {
        boolean vazio = true;
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null) {
                System.out.println("Lugar " + (i + 1) + " | " + getNomeClasse(lugares[i]) + " | " + lugares[i].toString());
                vazio = false;
            }
        }
        if (vazio) {
            System.out.println("Nenhum personagem na arena.");
        }
    }

    public void exibirBusca(String nome) {
        int idx = buscar(nome);
        if (idx == -1) {
            System.out.println("Personagem não encontrado.");
        } else {
            System.out.println("Lugar " + (idx + 1) + " | " + getNomeClasse(lugares[idx]) + " | " + lugares[idx].toString());
        }
    }

    public void atacar(String nomeAtacante, String nomeAlvo) {
        int idxAtacante = buscar(nomeAtacante);
        int idxAlvo = buscar(nomeAlvo);

        if (idxAtacante == -1 || idxAlvo == -1) {
            System.out.println("Personagem não encontrado.");
            return;
        }
        if (idxAtacante == idxAlvo) {
            System.out.println("Um personagem não pode atacar a si mesmo.");
            return;
        }

        Personagem atacante = lugares[idxAtacante];
        Personagem alvo = lugares[idxAlvo];

        int danoBruto = atacante.calcularDano();
        int defesaAlvo = alvo.getDefesa();
        int danoFinal = danoBruto - defesaAlvo;

        if (danoFinal < 1) {
            danoFinal = 1;
        }

        boolean critico = false;
        if (atacante.getNivel() > alvo.getNivel()) {
            danoFinal *= 2;
            critico = true;
        }

        int vidaAntes = alvo.getVida();
        alvo.receberDano(danoFinal);
        int danoReal = vidaAntes - alvo.getVida();
        totalDano += danoReal;

        if (critico) {
            System.out.println(">>> GOLPE CRÍTICO! (Nível superior - dano dobrado!)");
        }

        if (vidaAntes < danoFinal) {
            System.out.println(atacante.getNome() + " causou " + danoFinal + " de dano em " + alvo.getNome()
                    + ", que tinha " + vidaAntes + " de vida. Vida de " + alvo.getNome() + ": " + alvo.getVida());
        } else {
            System.out.println(atacante.getNome() + " causou " + danoFinal + " de dano em " + alvo.getNome()
                    + ". Vida de " + alvo.getNome() + ": " + alvo.getVida());
        }

        if (alvo.getVida() == 0) {
            System.out.println(alvo.getNome() + " foi derrotado(a) e saiu da arena.");
            if (alvo instanceof Guerreiro) derrotadosGuerreiro++;
            else if (alvo instanceof Mago) derrotadosMago++;
            else if (alvo instanceof Arqueiro) derrotadosArqueiro++;
            else if (alvo instanceof Barbaro) derrotadosBarbaro++;
            lugares[idxAlvo] = null;
        }
    }

    public void usarPocao(String nome) {
        int idx = buscar(nome);
        if (idx == -1) {
            System.out.println("Personagem não encontrado.");
            return;
        }
        Personagem p = lugares[idx];
        int vidaAntes = p.getVida();
        p.curar(30);
        pocoesUsadas++;
        System.out.println(p.getNome() + " usou uma poção! Vida: " + vidaAntes + " -> " + p.getVida());
    }

    private int contarVivos() {
        int vivos = 0;
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null) {
                vivos++;
            }
        }
        return vivos;
    }

    public void batalhaAutomatica() {
        if (contarVivos() < 2) {
            System.out.println("É preciso ter pelo menos 2 personagens na arena para iniciar a batalha.");
            return;
        }

        int rodada = 1;
        while (contarVivos() > 1) {
            System.out.println("\n--- RODADA " + rodada + " ---");

            for (int i = 0; i < lugares.length; i++) {
                if (lugares[i] == null) continue;
                if (contarVivos() <= 1) break;

                int idxAlvo = -1;
                for (int offset = 1; offset < lugares.length; offset++) {
                    int candidato = (i + offset) % lugares.length;
                    if (lugares[candidato] != null) {
                        idxAlvo = candidato;
                        break;
                    }
                }

                if (idxAlvo != -1) {
                    atacar(lugares[i].getNome(), lugares[idxAlvo].getNome());
                }
            }
            rodada++;
        }

        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null) {
                System.out.println("\n==========================================");
                System.out.println("CAMPEÃO DA ARENA: " + lugares[i].getNome() + " (" + getNomeClasse(lugares[i]) + ")");
                System.out.println("Vida restante: " + lugares[i].getVida() + "/" + lugares[i].getVidaInicial());
                System.out.println("==========================================");
                break;
            }
        }
    }

    public void relatorio() {
        int ativos = contarVivos();

        System.out.println("=== Relatório da batalha ===");
        System.out.println("Total de dano causado: " + totalDano);
        System.out.println("Guerreiros derrotados: " + derrotadosGuerreiro);
        System.out.println("Magos derrotados: " + derrotadosMago);
        System.out.println("Arqueiros derrotados: " + derrotadosArqueiro);
        System.out.println("Bárbaros derrotados: " + derrotadosBarbaro);
        System.out.println("Poções de cura usadas: " + pocoesUsadas);
        System.out.println("Personagens na arena: " + ativos);
        System.out.println("Lugares livres: " + (lugares.length - ativos));
    }
}