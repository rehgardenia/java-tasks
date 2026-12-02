package LPRPII.src;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import javax.swing.*;
import java.awt.*;

public class TelaCadastroAluno extends JFrame {

    private JTextField txtNome;
    private JTextField txtIdade;
    private JTextField txtPeso;
    private JTextField txtAltura;
    private JTextField txtObjetivo;

    private JButton btnIncluir;
    private JButton btnLimpar;
    private JButton btnApresentar;
    private JButton btnSair;

    public TelaCadastroAluno() {
        setTitle("Cadastro de Aluno de Academia");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Painel de Campos
        JPanel painelCampos = new JPanel(new GridLayout(5, 2, 8, 8));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        painelCampos.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        painelCampos.add(txtNome);

        painelCampos.add(new JLabel("Idade:"));
        txtIdade = new JTextField();
        painelCampos.add(txtIdade);

        painelCampos.add(new JLabel("Peso (kg):"));
        txtPeso = new JTextField();
        painelCampos.add(txtPeso);

        painelCampos.add(new JLabel("Altura (m):"));
        txtAltura = new JTextField();
        painelCampos.add(txtAltura);

        painelCampos.add(new JLabel("Objetivo:"));
        txtObjetivo = new JTextField();
        painelCampos.add(txtObjetivo);

        add(painelCampos, BorderLayout.CENTER);

        // Painel de Botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        btnIncluir = new JButton("Incluir");
        btnLimpar = new JButton("Limpar");
        btnApresentar = new JButton("Apresenta Dados");
        btnSair = new JButton("Sair");

        painelBotoes.add(btnIncluir);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnApresentar);
        painelBotoes.add(btnSair);

        add(painelBotoes, BorderLayout.SOUTH);

        // Eventos dos Botões
        btnIncluir.addActionListener(e -> incluirAluno());
        btnLimpar.addActionListener(e -> limparCampos());
        btnApresentar.addActionListener(e -> apresentarDadosJson());
        btnSair.addActionListener(e -> System.exit(0));
    }

    private Aluno capturarDadosTela() {
        String nome = txtNome.getText();
        int idade = Integer.parseInt(txtIdade.getText().trim());
        float peso = Float.parseFloat(txtPeso.getText().trim().replace(",", "."));
        float altura = Float.parseFloat(txtAltura.getText().trim().replace(",", "."));
        String objetivo = txtObjetivo.getText();

        return new Aluno(nome, idade, peso, altura, objetivo);
    }

    private void incluirAluno() {
        try {
            Aluno aluno = capturarDadosTela();
            AlunoDAO dao = new AlunoDAO();
            dao.incluir(aluno);
            JOptionPane.showMessageDialog(this, "Aluno cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Verifique os campos numéricos (Idade, Peso, Altura).", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao incluir no banco de dados:\n" + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtIdade.setText("");
        txtPeso.setText("");
        txtAltura.setText("");
        txtObjetivo.setText("");
        txtNome.requestFocus();
    }

    private void apresentarDadosJson() {
        try {
            Aluno aluno = capturarDadosTela();
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            String json = gson.toJson(aluno);

            JOptionPane.showMessageDialog(this, json, "Dados em JSON", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preencha corretamente os campos numéricos para gerar o JSON.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaCadastroAluno().setVisible(true);
        });
    }
}