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
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import Entities.Pessoa;
import java.time.format.DateTimeFormatter;
import Entities.Movimentacao;

public class TelaHistorico extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				//TelaHistorico frame = new TelaHistorico();
				//frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public TelaHistorico(Pessoa pessoa) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		
		contentPane = new JPanel();
		contentPane.setPreferredSize(new Dimension(1920, 1080));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setBackground(new Color(106, 106, 115));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		setExtendedState(JFrame.MAXIMIZED_BOTH);

		JLabel lblNewLabel = new JLabel("Histórico");
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblNewLabel.setBounds(557, 71, 317, 49);
		contentPane.add(lblNewLabel);

		ImageIcon logoIcon = new ImageIcon(getClass().getResource("/img/logo.png"));
		Image logoImg = logoIcon.getImage();
		Image logoRedimensionada = logoImg.getScaledInstance(250, 150, Image.SCALE_SMOOTH);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(53, 53, 53));
		panel.setBounds(-4, -1, 458, 1080);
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
		panel_1.setBackground(new Color(0, 0, 0));
		panel_1.setLayout(null);
		
		panel_1.setPreferredSize(new Dimension(1200, 2000));

		JScrollPane scrollPane = new JScrollPane(panel_1);
		scrollPane.setBounds(571, 173, 1226, 912);

		contentPane.add(scrollPane);
		
		DateTimeFormatter formatter =
		        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

		// posicao inicial na lista
		int y = 50;

		// Percorre a lista de trás para frente, dessa forma 
		// colocando a movimentação mais recente em primeiro
		// na lista.
		
		for (int i = pessoa.getHistorico().size() - 1; i >= 0; i--) {
			
			// pega o registro especifico:
			
			Movimentacao mov = pessoa.getHistorico().get(i);

		    JLabel lblValor = new JLabel(
		            "R$ " + String.format("%.2f", mov.getValor())
		    );
		    lblValor.setForeground(Color.WHITE);
		    lblValor.setFont(new Font("Tahoma", Font.PLAIN, 24));
		    lblValor.setBounds(50, y, 180, 30);
		    panel_1.add(lblValor);

		    JLabel lblSetor = new JLabel(
		            mov.getCategoria()
		    );
		    lblSetor.setForeground(Color.WHITE);
		    lblSetor.setFont(new Font("Tahoma", Font.PLAIN, 24));
		    lblSetor.setBounds(300, y, 300, 30);
		    panel_1.add(lblSetor);

		    JLabel lblData = new JLabel(
		            mov.getDataHora().format(formatter)
		    );
		    lblData.setForeground(Color.WHITE);
		    lblData.setFont(new Font("Tahoma", Font.PLAIN, 24));
		    lblData.setBounds(900, y, 250, 30);
		    panel_1.add(lblData);

		    
		    // determina que o proximo registro ficará
		    // 70 pixels abaixo do registro atual:
		    
		    y += 70;
		}
		
		panel_1.setPreferredSize(
			    new Dimension(1200, Math.max(900, y + 100))
			);

		btnVoltar.addActionListener(e -> {
			TelaInicial telaInicial = new TelaInicial();
			telaInicial.setVisible(true);
			dispose();
		});
	}
}