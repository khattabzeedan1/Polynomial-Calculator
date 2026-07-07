package project_GUI;

import java.awt.EventQueue;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Cursor;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import javax.swing.JButton;

public class Sign_in extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private MyTextField txtEmail;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Sign_in frame = new Sign_in();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Sign_in() {
		setBackground(new Color(255, 255, 255));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(290, 35, 917, 527);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblSign = new JLabel("Sign In");
		lblSign.setForeground(new Color(0, 103, 153));
		lblSign.setFont(new Font("sansserif", 1, 30));
		lblSign.setBounds(238, 114, 102, 38);
		contentPane.add(lblSign);

		txtEmail = new MyTextField();
		txtEmail.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtEmail.setBackground(new Color(215, 235, 255));
		txtEmail.setBounds(125, 170, 351, 38);
		txtEmail.setPrefixIcon(new ImageIcon(getClass().getResource("/images/mail.png")));
		txtEmail.setColumns(10);
		txtEmail.setHint("Email");
		contentPane.add(txtEmail);

		MyPasswordField txtPass = new MyPasswordField();
		txtPass.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtPass.setBackground(new Color(215, 235, 255));
		txtPass.setBounds(125, 224, 351, 42);
		txtPass.setPrefixIcon(new ImageIcon(getClass().getResource("/images/pass.png")));
		txtPass.setColumns(10);
		txtPass.setHint("Password");
		contentPane.add(txtPass);

		JButton passForget = new JButton("Forgot your password ?");
		passForget.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(Sign_in.this, "Not my business, bro.", "If you forget your password :",JOptionPane.CANCEL_OPTION);
				return;
			}
		});
		passForget.setForeground(new Color(100, 100, 100));
		passForget.setBounds(195, 269, 173, 21);
		passForget.setBorderPainted(false);
		passForget.setFont(new Font("sansserif", 1, 12));
		passForget.setContentAreaFilled(false);
		passForget.setCursor(new Cursor(Cursor.HAND_CURSOR));
		getContentPane().add(passForget);

		JButton btnSign = new JButton("SIGN IN");
		btnSign.setForeground(new Color(255, 255, 255));
		btnSign.setBackground(new Color(55, 121, 181));
		btnSign.setIcon(new ImageIcon(Sign_in.class.getResource("/images/user.png")));
		btnSign.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnSign.setBounds(207, 322, 150, 33);
		contentPane.add(btnSign);

		
		
		btnSign.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				JLabel notEnterPass = new JLabel("Enter your password if you don't mind.");
				notEnterPass.setForeground(new Color(255, 0, 0));
				notEnterPass.setBounds(195, 365, 216, 21);
				notEnterPass.setVisible(false);
				contentPane.add(notEnterPass);
				
				if (new String(txtPass.getPassword()).isEmpty()) {
					notEnterPass.setVisible(true);
					return;
				}

				if (txtEmail.getText().matches("[a-zA-Z]+[0-9]*@[a-zA-Z]+\\.[a-zA-Z]+")) {
					new Calculator().setVisible(true);
					Sign_in.this.setVisible(false);
				} else {
					JOptionPane.showMessageDialog(Sign_in.this,
							"Enter email in this Form :  String@String.String ---ex---> user@gmail.com",
							"Invalid email !!!", JOptionPane.ERROR_MESSAGE);
					return;
				}

			}
		});

		JPanel panel = new JPanel();
		panel.setBounds(560, 0, 343, 500);
		contentPane.add(panel);
		panel.setBackground(new Color(0, 103, 153));
		panel.setLayout(null);
		JLabel lblNewLabel = new JLabel("hello, Friend!");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setFont(new Font("sansserif", 1, 30));
		lblNewLabel.setBounds(68, 147, 190, 43);
		panel.add(lblNewLabel);

		JLabel lblNewLabel_2 = new JLabel("Enter your personal details ,");
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setFont(new Font("sansserif", 1, 12));
		lblNewLabel_2.setBounds(88, 210, 160, 16);
		panel.add(lblNewLabel_2);

		JLabel lblNewLabel_2_1 = new JLabel("Start your accounting journey");
		lblNewLabel_2_1.setForeground(Color.WHITE);
		lblNewLabel_2_1.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblNewLabel_2_1.setBounds(79, 243, 169, 16);
		panel.add(lblNewLabel_2_1);

		JLabel lblNewLabel_2_1_1 = new JLabel("with us .");
		lblNewLabel_2_1_1.setForeground(Color.WHITE);
		lblNewLabel_2_1_1.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblNewLabel_2_1_1.setBounds(129, 269, 51, 16);
		panel.add(lblNewLabel_2_1_1);

		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setBounds(282, 417, 51, 60);
		panel.add(lblNewLabel_3);
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_3.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblNewLabel_3.setIcon(new ImageIcon(Sign_in.class.getResource("/images/calculator.png")));

	}
}
