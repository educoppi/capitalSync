package screens;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Entities.Pessoa;

import javax.swing.JTextField;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;

public class TelaConfig extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				//TelaConfig frame = new TelaConfig();
				//frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public TelaConfig(Pessoa pessoa) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		
		contentPane = new JPanel();
		contentPane.setPreferredSize(new Dimension(1920, 1080));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setBackground(new Color(106, 106, 115));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		setExtendedState(JFrame.MAXIMIZED_BOTH);

		JLabel lblNewLabel = new JLabel("Configurações");
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblNewLabel.setBounds(557, 71, 317, 49);
		contentPane.add(lblNewLabel);

		ImageIcon logoIcon = new ImageIcon(getClass().getResource("/img/logo.png"));
		Image logoImg = logoIcon.getImage();
		Image logoRedimensionada = logoImg.getScaledInstance(250, 150, Image.SCALE_SMOOTH);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(53, 53, 53));
		panel.setBounds(0, 0, 458, 1080);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblImagem = new JLabel();
		lblImagem.setBounds(89, 54, 250, 150);
		lblImagem.setIcon(new ImageIcon(logoRedimensionada));
		panel.add(lblImagem);

		JLabel lblHome = new JLabel("Home");
		lblHome.setForeground(Color.WHITE);
		lblHome.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblHome.setBounds(137, 323, 135, 49);
		panel.add(lblHome);
		
		lblHome.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		    	
		    	TelaHome telaHome = new TelaHome(pessoa);
		    	telaHome.setVisible(true);
		    	dispose();
		    }
		});

		JLabel lblHistorico = new JLabel("Histórico");
		lblHistorico.setForeground(Color.WHITE);
		lblHistorico.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblHistorico.setBounds(118, 433, 181, 49);
		panel.add(lblHistorico);
		
		
		lblHistorico.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		    	
		    	TelaHistorico telaHistorico = new TelaHistorico(pessoa);
		    	telaHistorico.setVisible(true);
		    	dispose();
		    }
		});

		JLabel lblConfiguracoes = new JLabel("Configurações");
		lblConfiguracoes.setForeground(Color.WHITE);
		lblConfiguracoes.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblConfiguracoes.setBounds(75, 529, 288, 49);
		panel.add(lblConfiguracoes);

		JButton btnVoltar = new JButton("Sair");
		btnVoltar.setBounds(101, 677, 238, 70);
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setBackground(new Color(202, 94, 97));
		btnVoltar.setFocusPainted(false);
		btnVoltar.setBorder(null);
		btnVoltar.setFont(new Font("Tahoma", Font.PLAIN, 30));
		panel.add(btnVoltar);
		
		JPanel panel_1 = new JPanel();
		panel_1.setLayout(null);
		panel_1.setBackground(Color.GRAY);
		panel_1.setBounds(557, 186, 1142, 602);
		contentPane.add(panel_1);
		
		String[] opcoes = {"50/30/20", "70/30", "60/40"};
		
		JComboBox<String> comboBox = new JComboBox<>(opcoes);
		comboBox.setBounds(52, 400, 1173, 79);
		panel_1.add(comboBox);
		
		JLabel lblNewLabel_1 = new JLabel("Nome");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
		lblNewLabel_1.setBounds(52, 50, 100, 31);
		panel_1.add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(50, 92, 1044, 79);
		panel_1.add(textField);
		
		JLabel lblNewLabel_1_1 = new JLabel("Valor Salarial");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
		lblNewLabel_1_1.setBounds(52, 216, 180, 31);
		panel_1.add(lblNewLabel_1_1);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(52, 272, 1044, 79);
		panel_1.add(textField_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Tipo de Gestão");
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
		lblNewLabel_1_1_1.setBounds(52, 362, 180, 31);
		panel_1.add(lblNewLabel_1_1_1);
		

		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(52, 400, 1044, 79);
		panel_1.add(textField_2);
		
		// Atualiza o nome apenas se for digitado algo dentro do campo de nome.
		// Atualiza o salario apenas se for digitado algo dentro do campo de salario.
		// Exceto para tipo de gestao, que esta sempre selecionando algo
		
		JButton btnEditar = new JButton("Editar");
		btnEditar.setBounds(431, 521, 238, 70);
		panel_1.add(btnEditar);
		btnEditar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nome = textField.getText();
				double salario = pessoa.getSalario();

				String textoSalario = textField_1.getText().trim();

				if (!textoSalario.isEmpty()) {
				    try {
				        salario = Double.parseDouble(textoSalario);
				    } catch (NumberFormatException ex) {
				        JOptionPane.showMessageDialog(
				            null,
				            "Digite um salário válido."
				        );
				        return;
				    }
				}
				
				String tipoGestao = comboBox.getSelectedItem().toString();
				
				if (!nome.trim().isEmpty()) {
				    pessoa.setNome(nome);
				}
				
				pessoa.setSalario(salario);				
				pessoa.setTipoGestao(tipoGestao);
				
			    TelaHome telaHome = new TelaHome(pessoa);
			    telaHome.setVisible(true);
			}
		});
		btnEditar.setForeground(Color.BLACK);
		btnEditar.setFont(new Font("Tahoma", Font.PLAIN, 30));
		btnEditar.setFocusPainted(false);
		btnEditar.setBorder(null);
		btnEditar.setBackground(Color.WHITE);

		btnVoltar.addActionListener(e -> {
			TelaInicial telaInicial = new TelaInicial();
			telaInicial.setVisible(true);
			dispose();
		});
	}
}