package estrutura_condicional;

import java.util.Scanner;
import java.util.Locale;
/*
	Desafio Imposto de Renda

Para calcular o imposto de renda que uma pessoa deve pagar, um país aplica as seguintes regras:

1) Imposto sobre salário: a pessoa paga
imposto sobre seu salário conforme
tabela:

Salário MENSAL 				Imposto
Abaixo de 3000 por mês 		Isento
3000 até 5000 exclusive 	10%
5000 ou acima 				20%

2) Se a pessoa obteve renda com prestação de serviços, o imposto cobrado é de 15%.
3) Se a pessoa obteve ganho de capital (imóveis, ações, etc.), o imposto cobrado é de 20%.
4) A pessoa pode abater até 30% do seu imposto bruto devido com gastos médicos ou educacionais. Mas
se seus gastos médicos e educacionais forem abaixo desses 30%, apenas os gastos médicos e
educacionais podem ser abatidos.
Fazer um programa para ler quanto a pessoa obteve de renda anual com salário, prestação de serviço e
ganho de capital. Leia também quando a pessoal teve de gastos médicos e educacionais no ano. Seu
programa deverá então produzir um relatório de imposto de renda dessa pessoa conforme exemplos.
Considere a renda mensal com salário como sendo a renda anual dividida por 12.*/

public class DesafioImposto {
	
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		// Declaração de variáveis para captação de valores inseridos pelo usuário;
		double rendaAnualSalario, rendaAnualPrestacao, rendaAnualCapital, gastosMedicos, gastosEducacionais; 
		
		// Neste trecho, o usuário irá inserir os valores referentes a:
		// Salário anual; 
		// Renda anual por prestação de serviços;
		// Renda anual por ganho de capital;
		// Gastos médicos e educacionais;
		
		System.out.print("Por gentileza, informe sua renda anual com salário: ");
		rendaAnualSalario = sc.nextDouble();
		
		System.out.print("Por gentileza, informe sua renda anual com prestação de serviço: ");
		rendaAnualPrestacao = sc.nextDouble();
		
		System.out.print("Por gentileza, informe sua renda anual com ganho de capital: ");
		rendaAnualCapital = sc.nextDouble();
		
		System.out.print("Por gentileza, informe seus gastos médicos: ");
		gastosMedicos = sc.nextDouble();
		
		System.out.print("Por gentileza, informe seus gastos educacionais: ");
		gastosEducacionais = sc.nextDouble();
		
		// Declaração de variáveis para cálculo e atribuição de valores com base em alíquotas do desafio;
		double rendaMensal = rendaAnualSalario / 12;
		double impostoSalario, impostoPrestacaoServico, impostoCapital; 
		
		// Cálculo do imposto sobre renda de salário, de acordo com alíquotas fornecidas pelo desafio;
		if (rendaMensal < 3000) {
			impostoSalario = 0;
		} else if (rendaMensal < 5000) {
			impostoSalario = rendaAnualSalario * 0.1;
		} else {
			impostoSalario = rendaAnualSalario * 0.2;
		}
		
		// Cálculo do imposto sobre renda de prestação de serviços, de acordo com alíquotas fornecidas pelo desafio;
		if (rendaAnualPrestacao > 0) {
			impostoPrestacaoServico = rendaAnualPrestacao * 0.15;
		} else {
			impostoPrestacaoServico = 0;
		}
		
		// Cálculo do imposto sobre renda de capital, de acordo com alíquotas fornecidas pelo desafio;
		if (rendaAnualCapital > 0) {
			impostoCapital = rendaAnualCapital * 0.2;
		} else {
			impostoCapital = 0;
		}
		
		// Declaração de variáveis para atribuição de valores após cálculo com alíquotas sobre rendas anuais;
		double impostoBrutoTotal = impostoSalario + impostoPrestacaoServico + impostoCapital;
		double maximoDedutivel = impostoBrutoTotal * 0.3;
		double gastosDedutiveis = gastosMedicos + gastosEducacionais;
		double abatimentoImposto;
		
		// Cálculo do valor a ser abatido do imposto bruto total;
		if (gastosDedutiveis < maximoDedutivel) {
			abatimentoImposto = gastosDedutiveis;
		} else {
			abatimentoImposto = maximoDedutivel;
		}
		
		double impostoDevidoTotal = impostoBrutoTotal - abatimentoImposto;
		
		// Exibição dos valores armazenados em variáveis, seguindo a seguinte ordem:
		// 1. Exibição de valores inseridos pelo usuário através do console;
		// 2. Exibição de valores referentes ao cálculo do imposto sobre salário, serviço e ganho de capital;
		// 3. Exibição de valores referentes ao valor máximo dedutível (30% sobre o bruto dos impostos) e aos gastos dedutíveis (medico + educação);
		// 4. Exibição de valores referentes ao imposto bruto, valor abatido do imposto e imposto que será pago (bruto - abatimento);
		System.out.println();
		System.out.printf("Renda anual com salário: %.2f%n", rendaAnualSalario);
		System.out.printf("Renda anual com prestação de serviço: %.2f%n", rendaAnualPrestacao);
		System.out.printf("Renda anual com ganho de capital: %.2f%n", rendaAnualCapital);
		System.out.printf("Gastos médicos: %.2f%n", gastosMedicos);
		System.out.printf("Gastos educacionais: %.2f%n", gastosEducacionais);
		System.out.println();
		System.out.println("RELATÓRIO DE IMPOSTO DE RENDA");
		System.out.println();
		System.out.println("CONSOLIDADO DE RENDA:");
		System.out.printf("Imposto sobre salário: %.2f%n", impostoSalario);
		System.out.printf("Imposto sobre serviços: %.2f%n", impostoPrestacaoServico);
		System.out.printf("Imposto sobre ganho de capital: %.2f%n", impostoCapital);
		System.out.println();
		System.out.println("DEDUÇÕES:");
		System.out.printf("Máximo dedutível: %.2f%n", maximoDedutivel);
		System.out.printf("Gastos dedutíveis: %.2f%n", gastosDedutiveis);
		System.out.println();
		System.out.println("RESUMO:");
		System.out.printf("Imposto bruto total: %.2f%n", impostoBrutoTotal);
		System.out.printf("Abatimento: %.2f%n", abatimentoImposto);
		System.out.printf("Imposto devido: %.2f%n", impostoDevidoTotal);
		
		sc.close();
		
	}
}
