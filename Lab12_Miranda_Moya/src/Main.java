import java.util.Stack;
import java.util.LinkedList;
import java.util.Queue;

class Ticket {
    String nombre;
    String motivo;
    
    Ticket(String nombre, String motivo) {
        this.nombre = nombre;
        this.motivo = motivo;
    }
}

class SistemaTickets {
    Stack<Ticket> pila;
    Queue<Ticket> cola;
    
    SistemaTickets() {
        pila = new Stack<>();
        cola = new LinkedList<>();
    }
    
    void agregarPila(Ticket t) {
        pila.push(t);
        System.out.println("Ticket agregado a pila: " + t.nombre);
    }
    
    void agregarCola(Ticket t) {
        cola.add(t);
        System.out.println("Ticket agregado a cola: " + t.nombre);
    }
    
    void atenderPila() {
        if (!pila.isEmpty()) {
            Ticket t = pila.pop();
            System.out.println("Atendiendo (PILA): " + t.nombre + " - " + t.motivo);
        } else {
            System.out.println("Pila vacía");
        }
    }
    
    void atenderCola() {
        if (!cola.isEmpty()) {
            Ticket t = cola.poll();
            System.out.println("Atendiendo (COLA): " + t.nombre + " - " + t.motivo);
        } else {
            System.out.println("Cola vacía");
        }
    }
    
    void verProximoPila() {
        if (!pila.isEmpty()) {
            Ticket t = pila.peek();
            System.out.println("Próximo en pila: " + t.nombre);
        } else {
            System.out.println("Pila vacía");
        }
    }
    
    void verProximoCola() {
        if (!cola.isEmpty()) {
            Ticket t = cola.peek();
            System.out.println("Próximo en cola: " + t.nombre);
        } else {
            System.out.println("Cola vacía");
        }
    }
    
    void mostrarTodos() {
        System.out.println("\n=== PILA ===");
        for (Ticket t : pila) {
            System.out.println(t.nombre + ": " + t.motivo);
        }
        System.out.println("\n=== COLA ===");
        for (Ticket t : cola) {
            System.out.println(t.nombre + ": " + t.motivo);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        SistemaTickets sistema = new SistemaTickets();
        
        Ticket t1 = new Ticket("Juan", "Problema con factura");
        Ticket t2 = new Ticket("María", "Consulta general");
        Ticket t3 = new Ticket("Pedro", "Reclamo");
        
        sistema.agregarPila(t1);
        sistema.agregarCola(t2);
        sistema.agregarCola(t3);
        
        sistema.mostrarTodos();
        
        sistema.atenderPila();
        sistema.atenderCola();
        
        sistema.mostrarTodos();
    }
}
