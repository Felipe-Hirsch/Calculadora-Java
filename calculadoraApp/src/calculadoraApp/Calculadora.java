package calculadoraApp;

public class Calculadora {
	
	public double soma(double num1, double num2) {
		return num1 + num2;
	}
	
	public double subtração(double num1, double num2) {
		return num1 - num2;
	}
	
	public double multiplicação(double num1, double num2) {
		return num1 * num2;
	}
	
	public double divisão(double num1, double num2) {
		if(num2 == 0) {
			throw new ArithmeticException("Divisão por zero não permitida.");
		}
		return num1 / num2;
	}
	public double potenciação(double base, double expoente) {
		 double resultado = 1;
	        if (expoente > 0) {
	            for (int i = 1; i <= expoente; i++) {
	                resultado *= base;
	            }
	        }
	        
	        else if (expoente < 0) {
	            for (int i = 1; i <= -expoente; i++) {
	                resultado *= base;
	            }
	            resultado = 1 / resultado; 
	        }
	        
	        else {
	            resultado = 1;
	        }

	        return resultado;
	    }
	}

