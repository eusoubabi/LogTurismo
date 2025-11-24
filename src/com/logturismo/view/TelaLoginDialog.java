package com.logturismo.view;

import java.awt.*;
import javax.swing.*;

/**
 * Proper modal login dialog used by the controller.
 * Provides the same API expected by existing code:
 * constructor(Frame), showDialog(), getEmail(), getSenha().
 */
public class TelaLoginDialog extends JDialog {
	private final JTextField emailField;
	private final JPasswordField senhaField;
	private boolean confirmed = false;

	public TelaLoginDialog(Frame owner) {
		super(owner, "Login", true);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setSize(380, 220);
		setResizable(false);
		setLocationRelativeTo(owner);

		JPanel panel = new JPanel(new GridBagLayout());
		panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
		GridBagConstraints c = new GridBagConstraints();
		c.insets = new Insets(6, 6, 6, 6);
		c.fill = GridBagConstraints.HORIZONTAL;

		JLabel emailLabel = new JLabel("Email:");
		c.gridx = 0; c.gridy = 0; c.weightx = 0.0;
		panel.add(emailLabel, c);

		emailField = new JTextField(24);
		c.gridx = 1; c.gridy = 0; c.weightx = 1.0;
		panel.add(emailField, c);

		JLabel senhaLabel = new JLabel("Senha:");
		c.gridx = 0; c.gridy = 1; c.weightx = 0.0;
		panel.add(senhaLabel, c);

		senhaField = new JPasswordField(24);
		c.gridx = 1; c.gridy = 1; c.weightx = 1.0;
		panel.add(senhaField, c);

		JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		JButton okBtn = new JButton("Entrar");
		JButton cancelBtn = new JButton("Cancelar");
		btnPanel.add(okBtn);
		btnPanel.add(cancelBtn);

		c.gridx = 0; c.gridy = 2; c.gridwidth = 2; c.weightx = 1.0;
		panel.add(btnPanel, c);

		getContentPane().add(panel);

		okBtn.addActionListener(e -> {
			confirmed = true;
			setVisible(false);
			dispose();
		});

		cancelBtn.addActionListener(e -> {
			confirmed = false;
			setVisible(false);
			dispose();
		});
	}

	public boolean showDialog() {
		// Reset state each time
		confirmed = false;
		emailField.setText("");
		senhaField.setText("");
		setVisible(true);
		return confirmed;
	}

	public String getEmail() { return emailField.getText(); }
	public String getSenha() { return new String(senhaField.getPassword()); }
}
