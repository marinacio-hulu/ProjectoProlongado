/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolongado;

import java.io.Serializable;

/**
 *
 * @author oicaniram
 */
public class Cliente implements Serializable {
    private final String id;
    private final int produtos;

    public Cliente(String id, int produtos) {
        this.id = id;
        this.produtos = produtos;
    }

    public String getId() {
        return id;
    }

    public int getProdutos() {
        return produtos;
    }

    @Override
    public String toString() {
        return "Cliente #" + id + " " + produtos + " produtos";
    }
}
