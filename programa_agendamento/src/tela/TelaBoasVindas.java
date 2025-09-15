package tela;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import executavel.Agendar;

public class TelaBoasVindas extends JDialog {
	
	private Agendar agendar = new Agendar();
	// NÃO SEI COMO IMPORTAR A CLASSE AGENDAR E USAR OS ATRIBUTOS
	
	private JPanel jPanel = new JPanel(new GridBagLayout());
	
	private JLabel descricao = new JLabel("Olá, seja bem vindo!");
	private JTextField campoNome = new JTextField();

	public TelaBoasVindas() {
		setTitle("Tela inicial do programa");
		setSize(new Dimension(500, 500));
		setLocationRelativeTo(null);
		setResizable(true);
		
		GridBagConstraints gridBagConstraints = new GridBagConstraints();
		gridBagConstraints.gridx = 0;
		gridBagConstraints.gridy = 0;
		
		
		descricao.setPreferredSize(new Dimension(200, 20));
		jPanel.add(descricao, gridBagConstraints);
		
		
		campoNome.setPreferredSize(new Dimension(200, 20));
		gridBagConstraints.gridy ++;
		jPanel.add(campoNome, gridBagConstraints);
		
		
		
		add(jPanel, BorderLayout.CENTER);
		//add(jPanel, CENTER_ALIGNMENT);
		setVisible(true);
	}
}
