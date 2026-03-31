package metodos;

public class Conversor {

	
	//Converter Celsius para Fahrenheit
		public static double CtoF(double celsius) {
			return (celsius*1.8)+32;
		}
		
	// Converter Fahrenheit para Celsius
		public static double FtoC(double f) {
			return (f-32)/1.8;
		}
		
	//Converter Celsius para Kelvin
		public static double CtoK(double celsius) {
			return celsius+273.15;
		}
		
	//Converter Kelvin para Celsius
		public static double KtoC(double kelvin) {
			return kelvin-273.15;
		}
	//Converter Fahrenheit para Kelvin
		public static double FtoK(double f) {
			return (f+32)*1.8+273.15;	
		}
}
