package project_GUI;

class Node {
	private int coefficient;
	private int exponent;
	private Node next;

	Node(int coefficient, int exponent) {
//		if (exponent < 0)
//			throw new IllegalArgumentException("Exponent cannot be negative."); خلص لغيتها عشان تصير اله حاسبة خورافية وتحسبلنا كسور 
		this.coefficient = coefficient;
		this.exponent = exponent;
		this.next = null;
	}

	public int getCoefficient() {
		return coefficient;
	}

	public void setCoefficient(int coefficient) {
		this.coefficient = coefficient;
	}

	public int getExponent() {
		return exponent;
	}

	public void setExponent(int exponent) {
		this.exponent = exponent;
	}

	public Node getNext() {
		return next;
	}

	public void setNext(Node next) {
		this.next = next;
	}
}
