/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolongado.ui;

import prolongado.Caixa;
import prolongado.Storage;
import prolongado.Supermercado;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.function.BiConsumer;

/**
 *
 * @author oicaniram
 */
public class MainUI extends JFrame {
    private final Supermercado supermercado;
    private final JTextField tempoProduto = new JTextField("5", 4);
    private final JTextField numCaixas = new JTextField("4", 3);
    private final JTextField intervaloMax = new JTextField("15", 3);
    private final JTextField tempoT = new JTextField("10", 4);
    private final JButton autoButton = new JButton("Iniciar automático");

    private final JPanel cardsPanel = new JPanel();
    private Timer timer;

    public MainUI(Supermercado supermercado) {
        this.supermercado = supermercado;

        setTitle("Supermercado — Gestão de Filas (@oicaniram)");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(buildTopBar(), BorderLayout.NORTH);
        add(buildCenterPanel(), BorderLayout.CENTER);

        setSize(900, 600);
        setLocationRelativeTo(null);
        render();
    }

    // header
    private JPanel buildTopBar() {
        JPanel top = new JPanel();
        top.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        top.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 10, 5, 10);

        final int[] x = {0};
        BiConsumer<String, JComponent> addField = (label, comp) -> {
            c.gridx = x[0]++;
            c.gridy = 0;
            top.add(new JLabel(label), c);
            c.gridy = 1;
            top.add(comp, c);
        };

        addField.accept("Tempo Produto", tempoProduto);
        addField.accept("Caixas", numCaixas);
        addField.accept("Intervalo Max", intervaloMax);
        addField.accept("T", tempoT);

        // container com os botões
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 5));
        buttons.add(buildButton("Inicializar", e -> {
            supermercado.setTempoPorProdutoSeg(parseInt(tempoProduto.getText(), 5));
            if (supermercado.getCaixas().isEmpty()) {
                supermercado.inicializarCaixas(parseInt(numCaixas.getText(), 4));
            }
            render();
        }));
        buttons.add(buildButton("Criar cliente", e -> { supermercado.criarClienteAleatorio(); render(); }));
        buttons.add(buildButton("Add Caixa", e -> { supermercado.adicionarCaixa(); render(); }));
        buttons.add(buildButton("Remover Caixas Vazias", e -> { supermercado.retirarCaixasSemClientes(); render(); }));
        buttons.add(buildButton("Atender T", e -> { supermercado.atenderTempoTodas(parseLong(tempoT.getText(), 10)); render(); }));
        buttons.add(buildButton("Guardar", e -> Storage.save(supermercado)));

        autoButton.addActionListener(e -> toggleAuto());
        buttons.add(autoButton);

        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = x[0];
        top.add(buttons, c);

        return top;
    }

    // componetização do botão
    private JButton buildButton(String title, ActionListener a) {
        JButton b = new JButton(title);
        b.addActionListener(a);
        b.setFocusPainted(false);
        b.setBackground(new Color(230, 230, 255));
        b.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        return b;
    }

    // painel dos cards
    private JScrollPane buildCenterPanel() {
        cardsPanel.setLayout(new BoxLayout(cardsPanel, BoxLayout.Y_AXIS));
        cardsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        return new JScrollPane(cardsPanel);
    }

    // renderização do fluxo de caixa
    private void render() {
        cardsPanel.removeAll();

        JLabel header = new JLabel("Dashboard — Caixas do Supermercado");
        header.setFont(new Font("Arial", Font.BOLD, 18));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardsPanel.add(header);
        cardsPanel.add(Box.createVerticalStrut(15));

        for (Caixa c : supermercado.getCaixas()) {
            cardsPanel.add(buildCaixaCard(c));
            cardsPanel.add(Box.createVerticalStrut(15));
        }

        cardsPanel.revalidate();
        cardsPanel.repaint();
    }

    // componetização dos cards das caixas
    private JPanel buildCaixaCard(Caixa c) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        card.setBackground(new Color(248, 248, 248));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        // titulo do card
        JLabel title = new JLabel("Caixa " + c.getId());
        title.setFont(new Font("Arial", Font.BOLD, 16));
        card.add(title);
        card.add(Box.createVerticalStrut(10));

        // informações do caixa
        card.add(info("Clientes na fila: " + c.getClientesNaFila()));
        card.add(info("Tempo restante topo: " + c.getTempoRestanteTopo() + "s"));
        card.add(info("Clientes atendidos: " + c.getClientesAtendidos()));
        card.add(info("Tempo total: " + c.getTempoTotal() + "s"));
        card.add(info("Tempo médio: " + (long)c.getTempoMedio() + "s"));

        // lista da fila
        List<String> fila = c.filaTexto();
        if (!fila.isEmpty()) {
            card.add(Box.createVerticalStrut(10));
            card.add(info("Fila:"));
            JLabel filaLabel = new JLabel("  " + String.join("  ←  ", fila));
            filaLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            card.add(filaLabel);
        }

        return card;
    }

    // componetização de uma label
    private JLabel info(String t) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Arial", Font.PLAIN, 14));
        return l;
    }

    // Logica do botão para o modo automático, basicamente
    // ele executa todo o processo do modo manual, de
    // 1 em 1 segundo até clicar no botão para parar
    private void toggleAuto() {
        if (timer != null && timer.isRunning()) {
            timer.stop();
            autoButton.setText("Iniciar automático");
            return;
        }
        int max = parseInt(intervaloMax.getText(), 15);
        timer = new Timer(1000, e -> {
            supermercado.criarClienteAleatorio();
            int x = 1 + (int)(Math.random() * Math.max(1, max));
            supermercado.atenderTempoTodas(x);
            render();
        });
        timer.start();
        autoButton.setText("Parar automático");
    }

    // Métodos auxiliares´
    private int parseInt(String s, int def) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return def; }
    }

    private long parseLong(String s, long def) {
        try { return Long.parseLong(s.trim()); } catch (Exception e) { return def; }
    }
}
