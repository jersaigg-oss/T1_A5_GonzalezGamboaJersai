
public class ConversorTemperatura {
	
	public double gradosCelsiusAF(double celsius) {
		double fahrenheit = (celsius * 9 / 5) + 32;
		return fahrenheit;
	}//cF

	public double gradosCelsiusAK(double celsius) {
		double kelvin = celsius + 273.15;
		return kelvin;
	}//cK

	public double gradosCelsiusAR(double celsius) {
		double rankine = (celsius * 9 / 5) + 491.67;
		return rankine;
	}//cR

	public double gradosKelvinAC(double kelvin) {
		double celsius = kelvin - 273.15;
		return celsius;
	}//kC

	public double gradosKelvinAF(double kelvin) {
		double fahrenheit = (kelvin * 9 / 5) - 459.67;
		return fahrenheit;
	}//kF

	public double gradosKelvinAR(double kelvin) {
		double rankine = kelvin * 9 / 5;
		return rankine;
	}//kR

	public double gradosFahrenheitAC(double fahrenheit) {
		double celsius = (fahrenheit - 32) * 5 / 9;
		return celsius;
	}//fC

	public double gradosFahrenheitAK(double fahrenheit) {
		double kelvin = (fahrenheit + 459.67) * 5 / 9;
		return kelvin;
	}//fK

	public double gradosFahrenheitAR(double fahrenheit) {
		double rankine = fahrenheit + 459.67;
		return rankine;
	}//fR
	
	public double gradosRankineAC(double rankine) {
		double celsius = (rankine - 491.67) * 5 / 9;
		return celsius;
	}//rC

	public double gradosRankineAF(double rankine) {
		double fahrenheit = rankine - 459.67;
		return fahrenheit;
	}//rF

	public double gradosRankineAK(double rankine) {
		double kelvin = rankine * 5 / 9;
		return kelvin;
	}//rK
	

}
