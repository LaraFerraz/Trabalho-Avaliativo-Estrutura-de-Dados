package ProjetoFinal;

import java.util.Stack;

public class PilhaHistoricoAtendimentos {
    private Stack<Paciente> historico;

    public PilhaHistoricoAtendimentos() {
        historico = new Stack<>();
    }

    public void adicionarAoHistorico(Paciente p) {
        historico.push(p);
        System.out.println("Paciente adicionado ao histórico: " + p.getNome());
    }

    public Paciente verUltimoAtendido() {
        if (historico.isEmpty()) {
            System.out.println("Nenhum paciente foi atendido ainda.");
            return null;
        }
        return historico.peek();
    }

    public void mostrarHistorico() {
        if (historico.isEmpty()) {
            System.out.println("Histórico vazio.");
        } else {
            System.out.println("\n=== Histórico de Atendimentos ===");
            for (int i = historico.size() - 1; i >= 0; i--) {
                System.out.println(historico.get(i).exibirInfo());
            }
        }
    }
}

