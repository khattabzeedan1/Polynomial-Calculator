package project_GUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.event.*;
import java.awt.*;
import java.util.*;

public class Calculator extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel bigPanle;
	private static JTextField currentTextField = null;
	private JComboBox equationDisplay;
	private JLabel answer;
	PolyLinkedList ansPoly = new PolyLinkedList();

	// PostfixNotation هاي المثود بتطلع نتيجة المعادلة بطريقة

	public static StringBuilder PostfixNotation(StringBuilder ex) {
		Stack<Character> operations = new Stack<Character>();
		StringBuilder ans = new StringBuilder();
		for (int i = 0; i < ex.length(); i++) {
			char c = ex.charAt(i);
			if (c == ' ') {
				continue;
			}
			if ("^+-*/()".indexOf(c) != -1) {
				if (c == '(') {
					operations.push(c);
				} else if (c == ')') {
					while (operations.peek() != '(') {
						ans.append(operations.pop());
					}
					operations.pop();
				} else if (!operations.isEmpty() && precedence(operations.peek()) >= precedence(c)) {
					ans.append(operations.pop());
					operations.push(c);
				} else {
					operations.push(c);
				}
			} else {
				ans.append(c);
			}
		}
		while (!operations.isEmpty()) {
			ans.append(operations.pop());
		}
		return ans;
	}

	// PrefixNotation هاي بتطلع النتيجة بطريقة ال

	public static StringBuilder PrefixNotation(StringBuilder ex) {
		StringBuilder exRevers = new StringBuilder();
		for (int i = ex.length() - 1; i >= 0; i--) {
			char c = ex.charAt(i);
			if (c == '(')
				exRevers.append(')');
			else if (c == ')')
				exRevers.append('(');
			else
				exRevers.append(c);
		}
		return PostfixNotation(exRevers).reverse();
	}

	private static int precedence(char op) {
		if (op == '+' || op == '-')
			return 1;
		if (op == '*' || op == '/' || op == '^')
			return 2;
		return 0;
	}

	public Calculator() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(290, 35, 901, 775);
		bigPanle = new JPanel();
		bigPanle.setBorder(new EmptyBorder(5, 5, 5, 5));
		bigPanle.setBackground(new Color(0, 103, 153));
		bigPanle.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(bigPanle);
		bigPanle.setLayout(null);

		JLabel lblNewLabel = new JLabel("Enter two polynomial equations :");
		lblNewLabel.setBackground(new Color(152, 198, 224));
		lblNewLabel.setForeground(new Color(142, 183, 206));
		lblNewLabel.setFont(new Font("sansserif", 1, 12));
		lblNewLabel.setBounds(10, 10, 190, 26);
		bigPanle.add(lblNewLabel);

		MyTextField poly1 = new MyTextField();
		poly1.setFont(new Font("SansSerif", Font.PLAIN, 13));
		poly1.setHint("Enter the first equation");
		poly1.setForeground(new Color(0, 0, 0));
		poly1.setBackground(new Color(72, 133, 166));
		poly1.setBounds(208, 36, 233, 38);
		poly1.setOpaque(true);
		poly1.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				currentTextField = poly1;
			}
		});
		bigPanle.add(poly1);

		MyTextField poly2 = new MyTextField();
		poly2.setFont(new Font("SansSerif", Font.PLAIN, 13));
		poly2.setOpaque(true);
		poly2.setHint("Enter the second equation");
		poly2.setForeground(Color.BLACK);
		poly2.setBackground(new Color(72, 133, 166));
		poly2.setBounds(652, 36, 233, 38);
		bigPanle.add(poly2);
		poly2.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				currentTextField = poly2;
			}
		});

		JButton btnNewButton = new JButton("variable : x");
		btnNewButton.setBackground(new Color(255, 255, 255));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "x");

				else
					poly1.setText(poly1.getText() + "x");

			}
		});
		btnNewButton.setFont(new Font("SansSerif", Font.BOLD, 12));

		btnNewButton.setBounds(430, 114, 130, 21);
		bigPanle.add(btnNewButton);

		JPanel panel = new JPanel();
		panel.setForeground(new Color(10, 103, 153));
		panel.setBackground(new Color(0, 103, 153));
		panel.setBounds(10, 145, 550, 296);
		bigPanle.add(panel);
		panel.setLayout(new GridLayout(0, 4, 0, 0));

		JButton delete = new JButton("");
		delete.setBackground(new Color(255, 255, 255));
		delete.setIcon(new ImageIcon(Calculator.class.getResource("/images/delete.png")));
		delete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String str = "";
				if (currentTextField == poly2) {
					for (int i = 0; i < poly2.getText().length() - 1; i++) {
						str += poly2.getText().charAt(i);
					}
					poly2.setText(str);
				}

				else {
					for (int i = 0; i < poly1.getText().length() - 1; i++) {
						str += poly1.getText().charAt(i);
					}
					poly1.setText(str);
				}
			}
		});
		panel.add(delete);

		JButton btnNewButton_2 = new JButton("(");
		btnNewButton_2.setForeground(new Color(137, 210, 226));
		btnNewButton_2.setBackground(new Color(255, 255, 255));
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly1.getText() + "(");

				else
					poly1.setText(poly1.getText() + "(");
			}
		});
		panel.add(btnNewButton_2);

		JButton btnNewButton_3 = new JButton(")");
		btnNewButton_3.setForeground(new Color(137, 210, 226));
		btnNewButton_3.setBackground(new Color(255, 255, 255));
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + ")");

				else
					poly1.setText(poly1.getText() + ")");
			}
		});
		panel.add(btnNewButton_3);

		JButton btnNewButton_4 = new JButton("/");
		btnNewButton_4.setForeground(new Color(137, 210, 226));
		btnNewButton_4.setBackground(new Color(255, 255, 255));
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "/");

				else
					poly1.setText(poly1.getText() + "/");
			}
		});
		panel.add(btnNewButton_4);

		JButton btnNewButton_5 = new JButton("7");
		btnNewButton_5.setForeground(new Color(40, 138, 159));
		btnNewButton_5.setBackground(new Color(255, 255, 255));
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "7");

				else
					poly1.setText(poly1.getText() + "7");
			}
		});
		panel.add(btnNewButton_5);

		JButton btnNewButton_6 = new JButton("8");
		btnNewButton_6.setBackground(new Color(255, 255, 255));
		btnNewButton_6.setForeground(new Color(40, 138, 159));
		btnNewButton_6.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "8");

				else
					poly1.setText(poly1.getText() + "8");
			}
		});
		panel.add(btnNewButton_6);

		JButton btnNewButton_7 = new JButton("9");
		btnNewButton_7.setBackground(new Color(255, 255, 255));
		btnNewButton_7.setForeground(new Color(40, 138, 159));
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "9");

				else
					poly1.setText(poly1.getText() + "9");
			}
		});
		panel.add(btnNewButton_7);

		JButton btnNewButton_8 = new JButton("*");
		btnNewButton_8.setForeground(new Color(137, 210, 226));
		btnNewButton_8.setBackground(new Color(255, 255, 255));
		btnNewButton_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "*");

				else
					poly1.setText(poly1.getText() + "*");
			}
		});
		panel.add(btnNewButton_8);

		JButton btnNewButton_13 = new JButton("4");
		btnNewButton_13.setBackground(new Color(255, 255, 255));
		btnNewButton_13.setForeground(new Color(40, 138, 159));
		btnNewButton_13.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "4");

				else
					poly1.setText(poly1.getText() + "4");
			}
		});
		panel.add(btnNewButton_13);

		JButton btnNewButton_14 = new JButton("5");
		btnNewButton_14.setForeground(new Color(40, 138, 159));
		btnNewButton_14.setBackground(new Color(255, 255, 255));
		btnNewButton_14.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "5");

				else
					poly1.setText(poly1.getText() + "5");
			}
		});
		panel.add(btnNewButton_14);

		JButton btnNewButton_15 = new JButton("6");
		btnNewButton_15.setBackground(new Color(255, 255, 255));
		btnNewButton_15.setForeground(new Color(40, 138, 159));
		btnNewButton_15.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "6");

				else
					poly1.setText(poly1.getText() + "6");
			}
		});
		panel.add(btnNewButton_15);

		JButton btnNewButton_16 = new JButton("-");
		btnNewButton_16.setForeground(new Color(137, 210, 226));
		btnNewButton_16.setBackground(new Color(255, 255, 255));
		btnNewButton_16.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "-");

				else
					poly1.setText(poly1.getText() + "-");
			}
		});
		panel.add(btnNewButton_16);

		JButton btnNewButton_9 = new JButton("1");
		btnNewButton_9.setBackground(new Color(255, 255, 255));
		btnNewButton_9.setForeground(new Color(40, 138, 159));
		btnNewButton_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "1");

				else
					poly1.setText(poly1.getText() + "1");
			}
		});
		panel.add(btnNewButton_9);

		JButton btnNewButton_10 = new JButton("2");
		btnNewButton_10.setBackground(new Color(255, 255, 255));
		btnNewButton_10.setForeground(new Color(40, 138, 159));
		btnNewButton_10.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "2");

				else
					poly1.setText(poly1.getText() + "2");
			}
		});
		panel.add(btnNewButton_10);

		JButton btnNewButton_11 = new JButton("3");
		btnNewButton_11.setBackground(new Color(255, 255, 255));
		btnNewButton_11.setForeground(new Color(40, 138, 159));
		btnNewButton_11.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "3");

				else
					poly1.setText(poly1.getText() + "3");
			}
		});
		panel.add(btnNewButton_11);

		JButton btnNewButton_12 = new JButton("+");
		btnNewButton_12.setForeground(new Color(137, 210, 226));
		btnNewButton_12.setBackground(new Color(255, 255, 255));
		btnNewButton_12.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "+");

				else
					poly1.setText(poly1.getText() + "+");
			}
		});
		panel.add(btnNewButton_12);

		JButton btnNewButton_17 = new JButton("0");
		btnNewButton_17.setBackground(new Color(255, 255, 255));
		btnNewButton_17.setForeground(new Color(40, 138, 159));
		btnNewButton_17.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "0");

				else
					poly1.setText(poly1.getText() + "0");
			}
		});
		panel.add(btnNewButton_17);

		JButton btnNewButton_18 = new JButton(".");
		btnNewButton_18.setBackground(new Color(255, 255, 255));
		btnNewButton_18.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + ".");

				else
					poly1.setText(poly1.getText() + ".");
			}
		});
		panel.add(btnNewButton_18);

		JComboBox coOparetion = new JComboBox();
		coOparetion.setModel(new DefaultComboBoxModel(new String[] { "+", "-", "*", "/" }));
		coOparetion.setBounds(594, 46, 36, 21);
		bigPanle.add(coOparetion);
		answer = new JLabel("");
		answer.setToolTipText("");
		answer.setForeground(new Color(0, 101, 149));
		answer.setFont(new Font("SansSerif", Font.BOLD, 18));
		answer.setOpaque(true);
		answer.setBounds(594, 278, 291, 38);
		answer.setBackground(new Color(255, 255, 255));
		bigPanle.add(answer);

		JButton btnNewButton_19 = new JButton("^");
		btnNewButton_19.setForeground(new Color(137, 210, 226));
		btnNewButton_19.setBackground(new Color(255, 255, 255));
		panel.add(btnNewButton_19);
		btnNewButton_19.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentTextField == poly2)
					poly2.setText(poly2.getText() + "^");

				else
					poly1.setText(poly1.getText() + "^");
			}
		});

		equationDisplay = new JComboBox();
		equationDisplay.setForeground(new Color(4, 27, 68));
		equationDisplay.setModel(new DefaultComboBoxModel(new String[] { "1.Infix Notation (standard algebraic form)",
				"2.Postfix Notation (Reverse Polish Notation)", "3.Prefix Notation (Polish Notation)" }));
		equationDisplay.setBounds(139, 113, 223, 21);
		bigPanle.add(equationDisplay);

		JLabel lblNewLabel_1 = new JLabel("Equation format view :");
		lblNewLabel_1.setFont(new Font("sansserif", 1, 12));
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setBounds(10, 110, 130, 25);
		bigPanle.add(lblNewLabel_1);

		JLabel lblNewLabel_1_1 = new JLabel("Selecte the oparetion :");
		lblNewLabel_1_1.setBackground(new Color(255, 255, 255));
		lblNewLabel_1_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1_1.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblNewLabel_1_1.setBounds(453, 43, 130, 25);
		bigPanle.add(lblNewLabel_1_1);

		JLabel lblans = new JLabel("The answer is :");
		lblans.setForeground(Color.WHITE);
		lblans.setFont(new Font("SansSerif", Font.BOLD, 22));
		lblans.setBackground(Color.WHITE);
		lblans.setBounds(633, 243, 165, 25);

		JPanel level2 = new JPanel();
		level2.setBackground(new Color(240, 240, 240));
		level2.setBounds(0, 457, 895, 282);
		bigPanle.add(level2);
		level2.setLayout(null);
		level2.setVisible(false);

		JButton btn_answer = new JButton("=");
		btn_answer.setBackground(new Color(206, 239, 255));
		btn_answer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (poly1.getText().isEmpty() || poly2.getText().isEmpty()) {
					JOptionPane.showMessageDialog(Calculator.this,
							" Enter two eqution : In this form --> n*x^k + z*x + ...", "Don't be naive ",
							JOptionPane.ERROR_MESSAGE);
					return;
				}

				PolyLinkedList po1 = new PolyLinkedList(poly1.getText());
				PolyLinkedList po2 = new PolyLinkedList(poly2.getText());

				char opa = coOparetion.getSelectedItem().toString().charAt(0);

				StringBuilder ans = new StringBuilder();

				if (opa == '*') {
					ansPoly = po1.multiply(po2);
					ans.append(ansPoly.toString());
				} else if (opa == '/') {
					ansPoly = po1.Divide(po2);
					ans.append(ansPoly.toString());
				} else {
					ansPoly = po1.addOrSubtract(po2, opa);
					ans.append(ansPoly.toString());
				}

				int nota = equationDisplay.getSelectedIndex();
				if (nota == -1) {
					JOptionPane.showMessageDialog(Calculator.this, " Selecte format view : ", "Erorr Dialog",
							JOptionPane.ERROR_MESSAGE);
				} else if (nota == 0) {
					answer.setText("" + ans);

				} else if (nota == 1) {
					answer.setText("" + Calculator.PostfixNotation(ans));
				} else {
					answer.setText("" + Calculator.PrefixNotation(ans));
				}

				level2.setVisible(true);
			}
		});
		bigPanle.add(lblans);
		panel.add(btn_answer);

		JLabel lblF = new JLabel("The F(x) is :");
		lblF.setForeground(new Color(9, 51, 79));
		lblF.setFont(new Font("SansSerif", Font.BOLD, 22));
		lblF.setBackground(Color.WHITE);
		lblF.setBounds(101, 175, 134, 25);
		level2.add(lblF);

		JLabel ansF = new JLabel("");
		ansF.setForeground(new Color(255, 255, 255));
		ansF.setOpaque(true);
		ansF.setBackground(new Color(26, 94, 108));
		ansF.setBounds(10, 213, 324, 38);
		level2.add(ansF);

		JLabel lblEvaluate = new JLabel("To evaluate the equation :");
		lblEvaluate.setForeground(new Color(9, 51, 79));
		lblEvaluate.setFont(new Font("SansSerif", Font.BOLD, 17));
		lblEvaluate.setBackground(Color.WHITE);
		lblEvaluate.setBounds(10, 10, 216, 25);
		level2.add(lblEvaluate);

		MyTextField txt_equation = new MyTextField();
		txt_equation.setOpaque(true);
		txt_equation.setHint("Enter number (x)");
		txt_equation.setForeground(Color.BLACK);
		txt_equation.setBackground(new Color(81, 128, 125));
		txt_equation.setBounds(10, 45, 324, 38);
		level2.add(txt_equation);
		level2.setVisible(false);

		JButton equals_final = new JButton("Ans");
		equals_final.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ansF.setText("" + ansPoly.evaluate(Double.parseDouble(txt_equation.getText())));
			}
		});

		equals_final.setFont(new Font("SansSerif", Font.BOLD, 20));
		equals_final.setBackground(new Color(64, 128, 128));
		equals_final.setBounds(119, 111, 113, 35);
		level2.add(equals_final);

		JLabel lbl_btn1ans_x = new JLabel("Solve 'x' in ");
		lbl_btn1ans_x.setForeground(new Color(35, 98, 143));
		lbl_btn1ans_x.setFont(new Font("SansSerif", Font.BOLD, 20));
		lbl_btn1ans_x.setBounds(713, 21, 113, 25);
		level2.add(lbl_btn1ans_x);

		JLabel lbl_X = new JLabel("");
		lbl_X.setForeground(new Color(255, 255, 255));
		lbl_X.setOpaque(true);
		lbl_X.setBackground(new Color(26, 94, 108));
		lbl_X.setBounds(623, 213, 267, 38);
		level2.add(lbl_X);

		JLabel lbl_btn2ans_x = new JLabel("a quadratic equation :");
		lbl_btn2ans_x.setForeground(new Color(35, 98, 143));
		lbl_btn2ans_x.setFont(new Font("SansSerif", Font.BOLD, 20));
		lbl_btn2ans_x.setBounds(665, 50, 225, 25);
		level2.add(lbl_btn2ans_x);

		JButton equals_final_1 = new JButton("Ans");
		equals_final_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lbl_X.setText(ansPoly.getSolveQuadratic());

			}
		});
		equals_final_1.setFont(new Font("SansSerif", Font.BOLD, 20));
		equals_final_1.setBackground(new Color(64, 128, 128));
		equals_final_1.setBounds(713, 111, 113, 35);
		level2.add(equals_final_1);

		JLabel lblAns_X = new JLabel("'x' is :");
		lblAns_X.setForeground(new Color(9, 51, 79));
		lblAns_X.setFont(new Font("SansSerif", Font.BOLD, 22));
		lblAns_X.setBackground(Color.WHITE);
		lblAns_X.setBounds(731, 175, 84, 25);
		level2.add(lblAns_X);

		JButton cmdForget_1 = new JButton("");
		cmdForget_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Sign_in().setVisible(true);
				Calculator.this.setVisible(false);

			}
		});
		cmdForget_1.setIcon(new ImageIcon(Calculator.class.getResource("/images/returnPage.png")));
		cmdForget_1.setForeground(UIManager.getColor("windowBorder"));
		cmdForget_1.setFont(new Font("SansSerif", Font.BOLD, 12));
		cmdForget_1.setBounds(849, 10, 36, 21);
		bigPanle.add(cmdForget_1);

	}
}
