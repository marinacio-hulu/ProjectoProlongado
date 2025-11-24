/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolongado;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * @author oicaniram
 */
public class Storage {
    // Diretorio onde os dados vão ficar
    private static final String DATA_DIR = "data";
    // Caminho completo do arquivo
    private static final String DATA_FILE = DATA_DIR + File.separator + "supermercado.dat";
    

    // Aqui tento carregar a base de dados caso ela
    // exista, e caso não exista criar um arquivo novo
    public static Supermercado loadOrCreate() {
        try {
            File f = new File(DATA_FILE);
            if (f.exists()) {
                // Aqui faço a desserialização, ou seja
                // Transformar os byts do aqruivo em um objecto java
                try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
                    Object obj = in.readObject();
                    return (Supermercado) obj;
                }
            }
        } catch (Exception ignored) {}
        return new Supermercado();
    }


    // Aqui salvo todos os dados na base de dados
    public static void save(Supermercado s) {
        try {
            // Primero garanto que a pasta "data" é criada
            // antes de salvar o arquivo
            File dir = new File(DATA_DIR);
            if (!dir.exists()) dir.mkdirs();
            
            // Aqui acontece a serialização do supermercado
            // Transformar todo o supermercado em bytes e
            // salvar no arquivo 
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
                out.writeObject(s);
            }
        } catch (Exception ignored) {}
    }
}
