import java.util.LinkedList;

public class FilaDeAtendimento {
    private LinkedList<Paciente> fila;

    public FilaDeAtendimento() {
        fila = new LinkedList<>();
    }

    public void adicionarPaciente(Paciente p) {
        fila.add(p);
        System.out.println("Paciente adicionado na fila.");
    }

    public Paciente atenderPaciente() {
        if (!fila.isEmpty()) {
            return fila.removeFirst();
        } else {
            return null;
        }
    }

    public boolean estaVazia() {
        return fila.isEmpty();
    }

    public void mostrarFila() {
        if (fila.isEmpty()) {
            System.out.println("A fila está vazia.");
        } else {
            System.out.println("Pacientes na fila:");
            for (Paciente p : fila) {
                System.out.println(p.exibirInfo());
            }
        }
    }
}
