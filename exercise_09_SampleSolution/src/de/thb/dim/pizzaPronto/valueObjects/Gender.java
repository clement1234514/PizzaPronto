package de.thb.dim.pizzaPronto.valueObjects;

public enum Gender {
	M(1), F(2), D(3), U (4);

	private final int number;

	// Achtung Konstruktor darf nur private sein
	// oder nichts (Gender ist nicht instanziierbar)
	private Gender(int nr) {
		number = nr;
	}

	public int toNumber() {
		return number;
	}

	// toString alternativ with switch expression
		public String toString() {
			return switch(number) {
				case 1 ->  "male";
				case 2 ->  "female";
				case 3 ->  "diverse";
				default ->  "unknown";
			};
		}
}