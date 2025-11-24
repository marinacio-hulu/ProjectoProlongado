/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolongado;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

/**
 *
 * @author oicaniram
 */
public class Supermercado implements Serializable {
    private int tempoPorProdutoSeg = 5;
    private final List<Caixa> caixas = new ArrayList<>();
    private int proximoCaixaId = 1;
    private int proximoClienteNum = 1;

    public Supermercado() {}

    public int getTempoPorProdutoSeg() {
        return tempoPorProdutoSeg;
    }

    public void setTempoPorProdutoSeg(int tempoPorProdutoSeg) {
        this.tempoPorProdutoSeg = tempoPorProdutoSeg;
    }

    public List<Caixa> getCaixas() {
        return caixas;
    }

    public void inicializarCaixas(int n) {
        caixas.clear();
        proximoCaixaId = 1;
        for (int i = 0; i < n; i++) {
            adicionarCaixa();
        }
    }

    public Caixa adicionarCaixa() {
        Caixa c = new Caixa(proximoCaixaId++);
        caixas.add(c);
        return c;
    }

    // percorro todas as caixas e chamo a função
    // que verifica se a fila do caixa está vazia
    // caso eteja vazia é removida, basicamente
    // um versão lambda mais simples
    public void retirarCaixasSemClientes() {
        caixas.removeIf(Caixa::filaVazia);
    }


    public Cliente criarClienteAleatorio() {
        Random r = new Random();
        int produtos = 2 + r.nextInt(119);
        String idStr = String.format("%03d", proximoClienteNum++);
        Cliente cliente = new Cliente(idStr, produtos);
        
        // Olho por todas cas caixas e encontro o caixa
        // que tem a menor fila para adicionar o cliente
        Caixa alvo = caixas.stream()
            .min(Comparator.comparingInt(Caixa::getClientesNaFila))

            // caso não encontre nenhuma nenhuma caixa
            // criar um novo caixa e adicionar o cliente
            .orElseGet(this::adicionarCaixa);
        alvo.adicionarCliente(cliente, tempoPorProdutoSeg);
        return cliente;
    }

    public void atenderTempoTodas(long t) {
        for (Caixa c : caixas) {
            c.atenderTempo(t, tempoPorProdutoSeg);
        }
    }
}
