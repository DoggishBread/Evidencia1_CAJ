package com.mycompany.modelo;

public class CalculadoraService {
    
    // Método estático para calcular el IAC
    public static double calcularIAC(double caderaCm, double alturaM) {
        // Fórmula: (Cadera / Altura^1.5) - 18
        double resultado = (caderaCm / Math.pow(alturaM, 1.5)) - 18;
        return resultado;
    }
    
    public static String obtenerDiagnostico(String sexo, double iac) {
        if (sexo.equalsIgnoreCase("Masculino")) {
            if (iac < 8) return "Bajo grasa";
            if (iac < 21) return "Saludable";
            if (iac < 25) return "Sobrepeso";
            return "Obesidad";
        } else {
            if (iac < 21) return "Bajo grasa";
            if (iac < 33) return "Saludable";
            if (iac < 38) return "Sobrepeso";
            return "Obesidad";
        }
    }
}