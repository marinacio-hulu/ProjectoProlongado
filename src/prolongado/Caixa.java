/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolongado;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 *
 * @author oicaniram
 */

public class Caixa implements Serializable {
    private final int id;
    private final Deque<Cliente> fila = new ArrayDeque<>();
    private int clientesAtendidos = 0;
    private long tempoTotal = 0;
    private double tempoMedio = 0.0;
    private long tempoRestanteTopo = 0;

    public Caixa(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public int getClientesNaFila() {
        return fila.size();
    }

    public int getClientesAtendidos() {
        return clientesAtendidos;
    }

    public long getTempoTotal() {
        return tempoTotal;
    }

    public double getTempoMedio() {
        return tempoMedio;
    }

    public long getTempoRestanteTopo() {
        return tempoRestanteTopo;
    }

    public void adicionarCliente(Cliente c, int tempoPorProduto) {

        // Primeiro verifico se o cliente que está a ser adicionado
        // é o primeiro da fila
        boolean primeira = fila.isEmpty();
        fila.addLast(c);

        // Caso for o primeiro o da fila actualizo o tempo
        // restante do topo
        if (primeira) {
            tempoRestanteTopo = (long) c.getProdutos() * tempoPorProduto;
        }
    }

    public void atenderTempo(long t, int tempoPorProduto) {
        long restante = t;

        // Enquanto houver tempo (t) e ainda tiver um cliente na fila
        while (restante > 0 && !fila.isEmpty()) {

            // Se o cliente termina antes do tempo acabar vai
            // consumir até terminar. Se o tempo acaba antes do
            // cliente terminar vai comsumir até o tempo disponível
            long consumir = Math.min(restante, tempoRestanteTopo);
            tempoTotal += consumir;
            tempoRestanteTopo -= consumir;
            restante -= consumir;

            // Quando o tempo do cliente termina o cliente
            // é removido da fila, incremento o numero de 
            // clientes atentidos e recalculo o tempo médio.
            // Se ainda tiver clientes na fila actualizo
            // o tempo restante
            if (tempoRestanteTopo == 0) {
                Cliente atendido = fila.pollFirst();
                clientesAtendidos += 1;
                tempoMedio = clientesAtendidos == 0 ? 0.0 : (double) tempoTotal / clientesAtendidos;
                if (!fila.isEmpty()) {
                    Cliente topo = fila.peekFirst();
                    tempoRestanteTopo = (long) topo.getProdutos() * tempoPorProduto;
                } else {
                    tempoRestanteTopo = 0;
                }
            }
        }
    }

    // Retorna uma lista com o toString de todos os
    // clientes na fila
    public List<String> filaTexto() {
        List<String> lista = new ArrayList<>();
        for (Cliente c : fila) {
            lista.add(c.toString());
        }
        return lista;
    }

    public boolean filaVazia() {
        return fila.isEmpty();
    }
}
