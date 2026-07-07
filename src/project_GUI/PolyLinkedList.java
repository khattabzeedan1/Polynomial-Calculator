package project_GUI;

public class PolyLinkedList {
	private Node head;
	private int size;

	public PolyLinkedList(String input) {
		analysisPoly(input);
	}

	public PolyLinkedList() {

	}

	public void analysisPoly(String input) {// لتحليل المعادلة وانشاء linked list كاملة وحقيقية
		input = input.replaceAll("-", "+-");
		String[] arr = input.split("[+]");

		for (int i = 0; i < arr.length; i++) {
			String data = arr[i].trim();
			if (data.isEmpty())
				continue;
			int coefficient = 1;
			int exponent = 0;

			if (data.contains("x")) {
				if (data.equals("x")) {
					coefficient = 1;
					exponent = 1;
				} else if (data.equals("-x")) {
					coefficient = -1;
					exponent = 1;
				} else if (data.startsWith("x^")) {
					coefficient = 1;
					exponent = Integer.parseInt(data.substring(2));
				} else if (data.startsWith("-x^")) {
					coefficient = -1;
					exponent = Integer.parseInt(data.substring(3));
				} else if (data.contains("*x^")) {
					String[] parts = data.split("\\*x\\^");
					coefficient = Integer.parseInt(parts[0]);
					exponent = Integer.parseInt(parts[1]);
				} else if (data.contains("*x")) {
					String[] parts = data.split("\\*x");
					coefficient = Integer.parseInt(parts[0]);
					exponent = 1;
				}
			} else {
				coefficient = Integer.parseInt(data);
				exponent = 0;
			}
			addTerm(coefficient, exponent);
		}

	}

	public void addTerm(int co, int exp) {
		if (co == 0)
			return;

		Node temp = head;
		while (temp != null) {
			if (temp.getExponent() == exp) {
				temp.setCoefficient(temp.getCoefficient() + co); // عشان ندمج البتاع
				return;
			}
			temp = temp.getNext();
		}

		Node newNode = new Node(co, exp);
		
		if (head == null || head.getExponent() < exp) {
			newNode.setNext(head);
			head = newNode;
		} else {
			Node currentNode = head;
			while (currentNode.getNext() != null && currentNode.getNext().getExponent() > exp) {
				currentNode = currentNode.getNext();
			}
			newNode.setNext(currentNode.getNext());
			currentNode.setNext(newNode);
		}
		size++;
	}

	// تم المراجعه لهووون بس يا اسد المستاسدين

	public PolyLinkedList addOrSubtract(PolyLinkedList poly2, char operation) {

		PolyLinkedList result = new PolyLinkedList();

		Node tempPoly1 = this.head;
		int i = 0;
		while (i < this.getSize() && tempPoly1 != null) {
			Node tempPoly2 = poly2.head;
			boolean matched = false;

			int j = 0;
			while (j < poly2.getSize() && tempPoly2 != null) {
				if (tempPoly1.getExponent() == tempPoly2.getExponent()) {
					int newCoef = (operation == '+') ? tempPoly1.getCoefficient() + tempPoly2.getCoefficient()
							: tempPoly1.getCoefficient() - tempPoly2.getCoefficient();
					result.addTerm(newCoef, tempPoly1.getExponent());
					matched = true;
					break;
				}
				tempPoly2 = tempPoly2.getNext();
				j++;
			}
			if (!matched) {
				result.addTerm(tempPoly1.getCoefficient(), tempPoly1.getExponent());
			}
			tempPoly1 = tempPoly1.getNext();
			i++;

		}

		Node tempPoly2 = poly2.head;
		while (tempPoly2 != null) {
			boolean matched = false;
			tempPoly1 = this.head;

			while (tempPoly1 != null) {

				if (tempPoly1.getExponent() == tempPoly2.getExponent()) {
					matched = true;
					break;
				}

				tempPoly1 = tempPoly1.getNext();

			}
			if (!matched) {
				int coef = (operation == '+') ? tempPoly2.getCoefficient() : -tempPoly2.getCoefficient();
				result.addTerm(coef, tempPoly2.getExponent());
			}
			tempPoly2 = tempPoly2.getNext();
		}

		return result;
	}

	public int getSize() {
		return this.size;
	}

	public PolyLinkedList multiply(PolyLinkedList poly2) {
		PolyLinkedList result = new PolyLinkedList();
		Node tempPoly1 = this.head;

		while (tempPoly1 != null) {
			Node tempPoly2 = poly2.head;

			while (tempPoly2 != null) {
				int newCoef = tempPoly1.getCoefficient() * tempPoly2.getCoefficient();
				int newExpo = tempPoly1.getExponent() + tempPoly2.getExponent();

				result.addTerm(newCoef, newExpo);

				tempPoly2 = tempPoly2.getNext();
			}

			tempPoly1 = tempPoly1.getNext();
		}

		return result;
	}

	public Node highestPower() {
		Node temp = this.head;
		Node great = this.head;
		while (temp != null) {

			if (great.getExponent() < temp.getExponent()) {
				great = temp;
			}

			temp = temp.getNext();

		}
		return great;
	}

	public PolyLinkedList Divide(PolyLinkedList poly2) {

		PolyLinkedList poly1 = new PolyLinkedList();
		Node temp = this.head;
		while (temp != null) {
			poly1.addTerm(temp.getCoefficient(), temp.getExponent());
			temp = temp.getNext();
		}

		if (poly2.head == null || poly2.toString().equals("0")) {
			throw new ArithmeticException("Can`t divide by zero !!!");
		}

		PolyLinkedList result = new PolyLinkedList();
		while (poly1.head != null && poly1.highestPower().getExponent() >= poly2.highestPower().getExponent()) {

			int coff = poly1.highestPower().getCoefficient() / poly2.highestPower().getCoefficient();
			int pow = poly1.highestPower().getExponent() - poly2.highestPower().getExponent();

			PolyLinkedList singlTerm = new PolyLinkedList();
			singlTerm.addTerm(coff, pow);

			result.addTerm(coff, pow);

			PolyLinkedList ansForMul = poly2.multiply(singlTerm);
			poly1 = poly1.addOrSubtract(ansForMul, '-');

		}

		return result;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		Node temp = this.head;
		int i = 0;
		while (i < this.getSize() && temp != null) {
			int co = temp.getCoefficient();
			int exp = temp.getExponent();
			if (co == 0) {// اذا المعامل صفر اذا الحد هاض او النود هاي كلها صفر يا حدق
				temp = temp.getNext();
				continue;
			}
			if (i > 0 && co > 0) {// عشان في بداية التعبيير الناتح ما نقوم بعملية الحمع زي الزكران
				sb.append("+");
			}

			if (exp == 0) {
				sb.append(co);
			} else if (exp == 1) {
				sb.append(co).append("x");
			} else {
				sb.append(co).append("x^").append(exp);
			}
			temp = temp.getNext();
			i++;
		}
		return sb.toString();
	}

	public double evaluate(double x) {
		double result = 0.0;
		Node temp = head;
		while (temp != null) {
			result += temp.getCoefficient() * Math.pow(x, temp.getExponent());
			temp = temp.getNext();
		}
		return result;
	}

	public String getSolveQuadratic() {
		double a = 0, b = 0, c = 0;
		Node temp = this.head;

		// حددنا المعاملات a/b/c
		while (temp != null) {
			int exp = temp.getExponent();
			int coef = temp.getCoefficient();

			if (exp == 2)
				a = coef;
			else if (exp == 1)
				b = coef;
			else if (exp == 0)
				c = coef;

			temp = temp.getNext();
		}

		// التحقق من أنها معادلة تربيعية
		if (a == 0) {
			return " This is not a quadratic equation 5ia ---> (a = 0).";
		}

		double discriminant = b * b - 4 * a * c;

		if (discriminant > 0) {
			double root1 = (-b + Math.pow(discriminant, 0.5)) / (2 * a);
			double root2 = (-b - Math.pow(discriminant, 0.5)) / (2 * a);
			return "Two roots: x1 = " + root1 + ", x2 = " + root2;
		} else if (discriminant == 0) {
			double root = -b / (2 * a);
			return "One root: x = " + root;
		} else {
			return "No  roots >>> the discriminant is negative . ";
		}
	}
}
