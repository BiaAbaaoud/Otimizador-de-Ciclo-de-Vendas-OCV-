import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;

public class InterfaceOCV extends JFrame {

    // Definição de Cores Corporativas
    Color corFundo = new Color(245, 247, 250);
    Color corCard = Color.WHITE;
    Color corTextoDestaque = new Color(26, 35, 126); // Azul Marinho
    Color corAlerta = new Color(183, 28, 28); // Vermelho Corporativo

    public InterfaceOCV() {
        setTitle("Sales Velocity Optimizer v2.0 - Business Intelligence");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(corFundo);
        setLayout(new BorderLayout(20, 20));

        // --- HEADER ---
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(corTextoDestaque);
        header.setBorder(new EmptyBorder(15, 25, 15, 25));
        
        JLabel titulo = new JLabel("Performance de Ciclo de Vendas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        
        JLabel subtt = new JLabel("Diagnóstico de Eficiência e Pipeline Velocity");
        subtt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtt.setForeground(new Color(200, 200, 200));
        
        header.add(titulo);
        header.add(subtt);
        add(header, BorderLayout.NORTH);

        // --- PAINEL CENTRAL (CONTEÚDO) ---
        JPanel corpo = new JPanel();
        corpo.setLayout(new BoxLayout(corpo, BoxLayout.Y_AXIS));
        corpo.setBackground(corFundo);
        corpo.setBorder(new EmptyBorder(0, 25, 25, 25));

        // Card de Diagnóstico
        corpo.add(criarCardInfo(
            "<html><b style='color:"+toHex(corAlerta)+";'>DIAGNÓSTICO: GARGALHO EM 'PROPOSTA'</b><br><br>" +
            "<b>Causa Provável:</b> Identificamos que a demora média de 22 dias ocorre devido ao <br>" +
            "processo manual de revisão jurídica e aprovação de descontos acima de 15%.<br><br>" +
            "<b>Impacto:</b> Leads esfriam, aumentando a taxa de perda para a concorrência em 12%.</html>"
        ));

        corpo.add(Box.createRigidArea(new Dimension(0, 15)));

        // Card de Resolução
        corpo.add(criarCardInfo(
            "<html><b style='color:#2E7D32;'>PLANO DE AÇÃO RECOMENDADO</b><br><br>" +
            "1. <b>Automação:</b> Implementar sistema de assinatura eletrônica (DocuSign/Adobe Sign).<br>" +
            "2. <b>Alçada:</b> Pré-aprovar descontos de até 10% sem necessidade de diretoria.<br>" +
            "3. <b>SLA:</b> Definir prazo máximo de 48h para o setor jurídico revisar contratos padrão.</html>"
        ));

        add(corpo, BorderLayout.CENTER);

        // --- BOTÃO DE AÇÃO ---
        JButton btnAnalisar = new JButton("GERAR DASHBOARD INTERATIVO");
        btnAnalisar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnAnalisar.setBackground(new Color(33, 150, 243));
        btnAnalisar.setForeground(Color.WHITE);
        btnAnalisar.setFocusPainted(false);
        btnAnalisar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAnalisar.setBorder(new EmptyBorder(15, 0, 15, 0));

        btnAnalisar.addActionListener(e -> executarAnalise());
        add(btnAnalisar, BorderLayout.SOUTH);
    }

    private JPanel criarCardInfo(String texto) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(corCard);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(15, 15, 15, 15)
        ));
        card.setMaximumSize(new Dimension(650, 150));

        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        card.add(label, BorderLayout.CENTER);
        return card;
    }

    private String toHex(Color c) {
        return String.format("#%02x%02x%02x", c.getRed(), c.getGreen(), c.getBlue());
    }

    private void executarAnalise() {
        try {
            // Executa o python e abre o navegador
            Runtime.getRuntime().exec("python analisador_ocv.py").waitFor();
            File htmlFile = new File("dashboard_gargalos.html");
            if (htmlFile.exists()) {
                Desktop.getDesktop().browse(htmlFile.toURI());
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao processar: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InterfaceOCV().setVisible(true));
    }
}