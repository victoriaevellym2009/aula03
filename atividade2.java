package atvgasolina;

import java.util.Scanner;

public class atividade2 { public static void main(String[] args) {
	Scanner ler = new Scanner(System.in);
	
   double valorLitro;
   double distanciaPercorrida;
   double consumoMedio;
   double litroGasto;
   double custoTotal;
	
   System.out.println("Digite o valor do litro da gasolina:");
   valorLitro = ler.nextDouble();
  
   System.out.println("Digite a distância total percorrida (Km):");
   distanciaPercorrida = ler.nextDouble();
  
   System.out.println("Digite o consumo médio do veículo (Km por litro):");
   consumoMedio = ler.nextDouble();
  
   litroGasto = distanciaPercorrida / consumoMedio;
   custoTotal = litroGasto * valorLitro;
  
   System.out.println("Quantidade total de litros gastos: " + litroGasto);
   System.out.println("Custo total com combustível: R$ " + custoTotal);
    
	
	
}

}
