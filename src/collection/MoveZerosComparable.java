package collection;

public class MoveZerosComparable implements Comparable<MoveZerosComparable> {

	private int num;

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public MoveZerosComparable(int num) {
		super();
		this.num = num;
	}

	@Override
	public String toString() {
		return num + " ";
	}

	@Override
	public int compareTo(MoveZerosComparable o) {
		return this.num - o.num;
	}

}
