package ProjetoFinal;


import java.util.LinkedList;

public class FilaDeAtendimento {
    private LinkedList<Paciente> fila;

    public FilaDeAtendimento() {
        fila = new LinkedList<>();
    }

    public void adicionarPaciente(Paciente p) {
        fila.add(p);
        System.out.println("Paciente adicionado à fila: " + p.getNome());
    }

    public Paciente atenderPaciente() {
        if (estaVazia()) {
            System.out.println("Nenhum paciente na fila.");
            return null;
        }
        Paciente p = fila.removeFirst();
        System.out.println("Atendendo paciente: " + p.exibirInfo());
        return p;
    }

    public boolean estaVazia() {
        return fila.isEmpty();
    }

    public void mostrarFila() {
        if (estaVazia()) {
            System.out.println("Fila de atendimento vazia.");
        } else {
            System.out.println("\n=== Fila de Atendimento ===");
            for (Paciente p : fila) {
                System.out.println(p.exibirInfo());
            }
        }
    }
}
