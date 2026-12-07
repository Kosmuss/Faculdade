// Feito por Igor Cristiano Bezerra (CB3038408) e Pedro Matias dos Santos Neto (CB3038785)

package LPR1.LPR2.TRABALHOFINAL;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class CadastroAlunoAcademia extends JFrame {
    private JTextField txtNome;
    private JTextField txtIdade;
    private JTextField txtPeso;
    private JTextField txtAltura;
    private JTextField txtObjetivo;

    private JButton btnIncluir;
    private JButton btnLimpar;
    private JButton btnApresentaDados;
    private JButton btnSair;

    private AlunoDAO alunoDAO;

    public CadastroAlunoAcademia() {
        super("Cadastro de Aluno - Academia");
        alunoDAO = new AlunoDAO();

        setLayout(new BorderLayout(10, 10));

        JPanel painelCampos = new JPanel(new GridLayout(5, 2, 10, 10));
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

        JPanel painelBotoes = new JPanel(new GridLayout(1, 4, 10, 10));
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

        btnIncluir = new JButton("Incluir");
        btnLimpar = new JButton("Limpar");
        btnApresentaDados = new JButton("Apresenta Dados");
        btnSair = new JButton("Sair");

        painelBotoes.add(btnIncluir);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnApresentaDados);
        painelBotoes.add(btnSair);

        add(painelCampos, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnIncluir.addActionListener(e -> incluirAluno());
        btnLimpar.addActionListener(e -> limparCampos());
        btnApresentaDados.addActionListener(e -> apresentarDados());
        btnSair.addActionListener(e -> System.exit(0));

        setSize(520, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private Aluno lerDadosDaTela() {
        String nome = txtNome.getText().trim();
        String idadeStr = txtIdade.getText().trim();
        String pesoStr = txtPeso.getText().trim().replace(",", ".");
        String alturaStr = txtAltura.getText().trim().replace(",", ".");
        String objetivo = txtObjetivo.getText().trim();

        int idade = idadeStr.isEmpty() ? 0 : Integer.parseInt(idadeStr);
        float peso = pesoStr.isEmpty() ? 0.0f : Float.parseFloat(pesoStr);
        float altura = alturaStr.isEmpty() ? 0.0f : Float.parseFloat(alturaStr);

        return new Aluno(nome, idade, peso, altura, objetivo);
    }

    private void incluirAluno() {
        try {
            Aluno aluno = lerDadosDaTela();
            alunoDAO.incluir(aluno);
            JOptionPane.showMessageDialog(this, "Aluno incluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Verifique os campos numéricos (Idade, Peso e Altura).", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao inserir no banco de dados:\n" + ex.getMessage(), "Erro de Banco", JOptionPane.ERROR_MESSAGE);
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

    private void apresentarDados() {
        try {
            Aluno aluno = lerDadosDaTela();
            String json = aluno.toJson();
            JOptionPane.showMessageDialog(this, json, "Dados do Aluno (JSON)", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Verifique os campos numéricos (Idade, Peso e Altura).", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CadastroAlunoAcademia().setVisible(true);
        });
    }
}