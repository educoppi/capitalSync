package screens;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Entities.Movimentacao;
import Entities.Pessoa;

import javax.swing.JTextField;
import javax.swing.JComboBox;

public class TelaNovaAtividade extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				//TelaNovaAtividade frame = new TelaNovaAtividade();
				//frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}
	
	// Metodo para registrar movimentacoes
	
	public void criaMovimentacao(double valor, String setor, Pessoa p) {
	    p.adicionarMovimentacao(
	        new Movimentacao(valor, setor)
	    );
	}

	public TelaNovaAtividade(Pessoa pessoa) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		
		contentPane = new JPanel();
		contentPane.setPreferredSize(new Dimension(1920, 1080));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setBackground(new Color(106, 106, 115));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		setExtendedState(JFrame.MAXIMIZED_BOTH);

		JLabel lblNewLabel = new JLabel("Nova Atividade");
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
		
		lblConfiguracoes.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		    	
		    	TelaConfig telaConfig = new TelaConfig(pessoa);
		    	telaConfig.setVisible(true);
		    	dispose();
		    }
		});

		JButton btnVoltar = new JButton("Sair");
		btnVoltar.setBounds(101, 677, 238, 70);
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setBackground(new Color(202, 94, 97));
		btnVoltar.setFocusPainted(false);
		btnVoltar.setBorder(null);
		btnVoltar.setFont(new Font("Tahoma", Font.PLAIN, 30));
		panel.add(btnVoltar);

		JPanel panel_1 = new JPanel();
		panel_1.setBounds(604, 190, 1142, 417);
		panel_1.setBackground(new Color(128, 128, 128));
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Valor");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
		lblNewLabel_1.setBounds(52, 50, 100, 31);
		panel_1.add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(50, 92, 1044, 79);
		panel_1.add(textField);
		
		JLabel lblNewLabel_1_1 = new JLabel("Setor");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
		lblNewLabel_1_1.setBounds(52, 216, 180, 31);
		panel_1.add(lblNewLabel_1_1);
		
		String[] opcoes;

		if (pessoa.getTipoGestao().equals("50/30/20")) {
		    opcoes = new String[]{"Necessidade", "Desejo", "Investimento"};
		} else {
		    opcoes = new String[]{"Gasto", "Investimento"};
		}

		JComboBox<String> comboBox = new JComboBox<>(opcoes);
		comboBox.setBounds(52, 268, 1046, 79);
		panel_1.add(comboBox);
		
		JButton btnContinuar = new JButton("Criar Atividade");
		btnContinuar.setForeground(new Color(0, 0, 0));
		btnContinuar.setBackground(new Color(255, 255, 255));
		btnContinuar.setFocusPainted(false);
		btnContinuar.setBorder(null);
		btnContinuar.setFont(new Font("Tahoma", Font.PLAIN, 30));
		btnContinuar.setBounds(1047, 774, 238, 70);
		btnContinuar.setBackground(Color.WHITE); 
		contentPane.add(btnContinuar);
		

		
		btnContinuar.addActionListener(e -> {
			double valor = 0;
			
			try {
		        valor = Double.parseDouble(textField.getText());
		    } catch (NumberFormatException ex) {
		        JOptionPane.showMessageDialog(
		            null,
		            "Digite um valor válido."
		        );
		        return;
		    }
			
			String setor = comboBox.getSelectedItem().toString();
			
			// Confere qual o tipo de gestão que o usuario selecionou
			// logo em seguida confere o setor que ele está retirando o dinheiro
			// cria a variavel "novoValor" de acordo com o valor atual do setor menos o valor inserido na atividade
			// e então atualiza o valor do setor.
			// Ao fim, registra a movimentacao usando o metodo "criaMovimentacao"
			
			if(pessoa.getTipoGestao().equals("50/30/20")) {
				if(setor == "Necessidade") {
					double novoValor = pessoa.getNecessidades() - valor;
					pessoa.setNecessidades(novoValor);
					
					criaMovimentacao(valor, setor, pessoa);

				} else if (setor == "Desejo") {
					double novoValor = pessoa.getDesejos() - valor;
					pessoa.setDesejos(novoValor);
					
					criaMovimentacao(valor, setor, pessoa);
					
				} else {
					double novoValor = pessoa.getInvestimentos() - valor;
					pessoa.setInvestimentos(novoValor);
					
					criaMovimentacao(valor, setor, pessoa);
					
				}
			} else {
				if(setor == "Gasto") {
					double novoValor = pessoa.getNecessidades() - valor;
					pessoa.setNecessidades(novoValor);
					
					criaMovimentacao(valor, setor, pessoa);
					
				} else {
					double novoValor = pessoa.getInvestimentos() - valor;
					pessoa.setInvestimentos(novoValor);
					
					criaMovimentacao(valor, setor, pessoa);
					
				}
			}
			
			
			
		    TelaHome telaHome = new TelaHome(pessoa);
		    telaHome.setVisible(true);
		});

		btnVoltar.addActionListener(e -> {
			TelaInicial telaInicial = new TelaInicial();
			telaInicial.setVisible(true);
			dispose();
		});
	}
}