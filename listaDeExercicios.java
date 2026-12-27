package lista2;

import java.util.Scanner;

public class listaDeExercicios {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		exercicio10();
	}

	public static void exercicio1() {

		int numero;
		System.out.println("Informe um numero");
		numero = sc.nextInt();
		if (numero % 2 == 0) {
			System.out.println("O numero é par");
		} else {
			System.out.println("O numero é impar");

		}
	}

//Leia um número e informe se 
//ele é positivo, negativo ou zero.

	public static void exercicio2() {
		int numero, positivo, negativo, zero;
		System.out.println("Informe um número");
		numero = sc.nextInt();
		if (numero == 0) {
			System.out.println("O número é zero");
		} else if (numero > 0) {
			System.out.println("O número é positivo");
		} else {
			System.out.println("O número é negativo");

		}
	}
	// Peça dois números e
	// informe qual é o maior.

	public static void exercicio3() {
		int n1, n2;
		System.out.println("Informe o número 1");
		n1 = sc.nextInt();
		System.out.println("Informe o número 2");
		n2 = sc.nextInt();
		if (n1 > n2) {
			System.out.println("O número maior é: " + n1);
		} else if (n2 > n1) {
		} else {
			System.out.println("O número maior é: " + n2);
		}
	}

	// Solicite três números e
	// mostre qual é o maior.
	public static void exercicio4() {
		int n1, n2, n3;
		System.out.println("Informe o número 1");
		n1 = sc.nextInt();
		System.out.println("Informe o número 2");
		n2 = sc.nextInt();
		System.out.println("Informe o número 3");
		n3 = sc.nextInt();
		if (n1 > n3) {
			System.out.println("O número maior é: " + n1);
		} else if (n3 > n1) {
		} else {
			System.out.println("O número maior é: " + n3);
		}
	}

	// Peça a nota final do aluno e informe
	// se foi aprovado (nota ≥ 7) ou reprovado.
	public static void exercicio5() {
		int n1, n2;
		double notaFinal;
		System.out.println("Informe a nota 1");
		n1 = sc.nextInt();
		System.out.println("Informe a nota 2");
		n2 = sc.nextInt();
		notaFinal = (n1 + n2) / 2;
		if (notaFinal >= 7) {
			System.out.println("Aprovado");
		} else {
			System.out.println("Reprovado");
		}
	}

	// Solicite a idade de uma pessoa e
	// diga se ela pode se aposentar (idade ≥ 65).
	public static void exercicio6() {
		int idade;
		System.out.println("Informe a sua idade");
		idade = sc.nextInt();
		if (idade > 65) {
			System.out.println("Aposenta");
		} else {
			System.out.println("Não aposenta");
		}
	}

	// Leia um número e informe se ele é múltiplo de 5.

	public static void exercicio7() {
		int numero;
		System.out.println("Informe um número");
		numero = sc.nextInt();

		if (numero % 5 == 0) {
			System.out.println("Esse número é multiplo de 5");
		} else {
			System.out.println("Esse número não é multiplo de 5");
		}
	}

	// Verifique se um número é divisível ao
	// mesmo tempo por 3 e por 4.

	public static void exercicio8() {
		int numero;
		System.out.println("Informe um número");
		numero = sc.nextInt();

		if (numero % 3 == 0 && numero % 4 == 0) {
			System.out.println("Divisível por 3 e 4");
		} else {
			System.out.println("Não é divisível por 3 e 4");
		}
	}

	// Peça a idade de uma pessoa e diga se o voto é
	// obrigatório (entre 18 e 70 anos).
	public static void exercicio9() {
		int idade;
		System.out.println("Informe a sua idade");
		idade = sc.nextInt();
		if (idade >= 18 && idade <= 70) {
			System.out.println("O voto é obrigatorio ");
		} else {
			System.out.println("O voto não é obrigatorio");
		}
	}

	// Solicite três lados e verifique se formam um triângulo válido.
	// (Soma de dois lados deve ser maior que o terceiro)

	public static void exercicio10() {
		int lado1, lado2, lado3, soma1, soma2, soma3;
		System.out.println("Informe o lado1 do triangulo");
		lado1 = sc.nextInt();
		System.out.println("Informe o lado2 do triangulo");
		lado2 = sc.nextInt();
		System.out.println("Informe o lado3 do triangulo");
		lado3 = sc.nextInt();

		soma1 = lado1 + lado2;
		soma2 = lado2 + lado3;
		soma3 = lado3 + lado1;

		if (soma1 > lado3 && soma2 > lado1 && soma3 > lado2) {
			System.out.println("Triangulo valido");
		} else {
			System.out.println("Triangulo invalido");
		}
	}

	// Se for triângulo válido,
	// diga se é equilátero, isósceles ou escaleno.

	// Equilátero - Tem 3 lados iguais.
	// Isósceles - Tem 2 lados iguais e 1 diferente.
	// Escaleno - Tem 3 lados diferentes.

	public static void exercicio11() {
		int lado1, lado2, lado3, soma1, soma2, soma3;
		System.out.println("Informe o lado1 do triangulo");
		lado1 = sc.nextInt();
		System.out.println("Informe o lado2 do triangulo");
		lado2 = sc.nextInt();
		System.out.println("Informe o lado3 do triangulo");
		lado3 = sc.nextInt();

		soma1 = lado1 + lado2;
		soma2 = lado2 + lado3;
		soma3 = lado3 + lado1;

		if (soma1 > lado3 && soma2 > lado1 && soma3 > lado2) {
			System.out.println("Triangulo valido");
			if (lado1 != lado2 && lado1 != lado3 && lado2 != lado3) {
				System.out.println("Triangulo Escaleno");
			} else if (lado1 != lado2 && (lado2 == lado3) || lado2 != lado3 && (lado3 == lado1)
					|| lado3 != lado1 && (lado3 == lado2)) {
				System.out.println("Triangulo Isosceles");
			} else {
				System.out.println("Triangulo Equilátero");
			}
		} else {
			System.out.println("Triangulo invalido");
		}
	}

	// Dado o valor da compra, aplique:
	// 10% de desconto se for maior que R$500
	// 5% se for entre R$200 e R$500
	// nenhum desconto se for abaixo de R$200
	public static void exercicio12() {
		double valor, desconto;
		System.out.println("Informe o valor da compra");
		valor = sc.nextDouble();
		if (valor > 500) {
			desconto = valor * 0.1;
			System.out.println("Valor do desconto " + desconto);
		} else if (valor >= 200 && valor <= 500) {
			desconto = valor * 0.05;
			System.out.println("valor do desconto " + desconto);
		} else {
			System.out.println("Nenhum desconto");
		}
	}

	// Leia três números e mostre-os em ordem crescente (sem usar sort).
	public static void exercicio13() {
		int num1, num2, num3, primeiro, segundo, terceiro;
		System.out.println("Informe o número 1");
		num1 = sc.nextInt();
		System.out.println("Informe o número 2");
		num2 = sc.nextInt();
		System.out.println("Informe o número 3");
		num3 = sc.nextInt();

		if (num1 < num2 && num1 < num3) {
			primeiro = num1;
		} else if (num2 < num1 && num2 < num3) {
			primeiro = num2;
		} else {
			primeiro = num3;
		}

		if (num1 > num2 && num1 > num3) {
			segundo = num2;
		} else if (num2 > num3 && num2 > num1) {
			segundo = num1;
		} else {
			segundo = num3;
		}

		if (num1 > num2 && num1 > num3) {
			terceiro = num1;
		} else if (num2 > num1 && num2 > num3) {
			terceiro = num2;
		} else {
			terceiro = num3;
		}

		System.out.println(primeiro);
		System.out.println(segundo);
		System.out.println(terceiro);

	}

	/*
	 * Converta uma nota numérica (0 a 10) para conceitos: A (≥9), B (≥8), C (≥7), D
	 * (≥6), E (<6)
	 */
	public static void exercicio14() {
		double notas, conceitos;
		System.out.println("Nota numérica");
		notas = sc.nextDouble();

		if (notas >= 9) {
			System.out.println("Nota é 	A");

		} else if (notas >= 8) {
			System.out.println("Nota é 	B");

		} else if (notas >= 7) {
			System.out.println("Nota é 	C");

		} else if (notas >= 6) {

			System.out.println("Nota é 	D");

		} else {
			System.out.println("Nota é 	E");
		}

	}

	// Peça dois números e uma operação
	// (+, -, *, /). Execute a operação.
	public static void exercicio15() {
		int n1, n2, soma, menos, multiplicação, divisão;
		String operação;
		System.out.println("Informe o número 1");
		n1 = sc.nextInt();
		System.out.println("Informe o número 2");
		n2 = sc.nextInt();

		System.out.println("Qual operação deseja realizar?");
		operação = sc.next();

		if (operação.equals("soma")) {
			soma = n1 + n2;
			System.out.println("O resultado da soma: " + soma + "!");
		} else if (operação.equals("multiplicação")) {
			multiplicação = n1 * n2;
			System.out.println("O resultado da multiplicação: " + multiplicação + "!");

		} else if (operação.equals("menos")) {
			menos = n1 - n2;
			System.out.println("O resultado da subtração: " + menos + "!");

		} else {
			divisão = n1 / n2;
			System.out.println("O resultado da divisão: " + divisão + "!");
		}
	}

	/*
	 * Peça três números e informe se o terceiro é igual ao primeiro ou ao segundo.
	 */
	public static void exercicio16() {
		int num1, num2, num3;
		System.out.println("Informe o primeiro número");
		num1 = sc.nextInt();
		System.out.println("Informe o segundo número ");
		num2 = sc.nextInt();
		System.out.println("Informe o terceiro número");
		num3 = sc.nextInt();
		if (num3 == num1 || num3 == num2) {
			System.out.println("Numero igual ao terceiro encontrado");
		} else {
			System.out.println("Nenhum dos números é igual ao terceiro");
		}
	}

	// Informe se dois números têm a mesma paridade
	// (ambos pares ou ambos ímpares).
	public static void exercicio17() {
		int num1, num2;
		System.out.println("Informe o numero 1");
		num1 = sc.nextInt();
		System.out.println("Informe o numero 2");
		num2 = sc.nextInt();

		if (num1 % 2 == 0 && num2 % 2 == 0) {
			System.out.println("Os numeros são pares");
		} else if (num1 % 2 != 0 && num2 % 2 != 0) {
			System.out.println("Os numeros são impares");
		} else {
			System.out.println("Os numeros não tem paridade");
		}
	}

	// Verifique se um ano é bissexto
	// (divisível por 4, mas não por 100,
	// exceto se divisível por 400).
	public static void exercicio18() {
		int ano;
		System.out.println("Informe um número");
		ano = sc.nextInt();

		if ((ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0) {
			System.out.println("Ano bissexto");
		} else {
			System.out.println("Não é bissexto");
		}
	}

	/*
	 * Leia peso e altura e classifique o IMC como: Abaixo do peso (<18.5) Normal
	 * (18.5 a 24.9) Sobrepeso (25 a 29.9) Obesidade (30 ou mais)
	 */

	public static void exercicio19() {
		double peso, altura, imc;
		System.out.println("Informe o seu peso");
		peso = sc.nextDouble();
		System.out.println("Informe a sua altura");
		altura = sc.nextDouble();
		imc = peso / (altura * altura);
		if (imc < 18.5) {
			System.out.println("Abaixo do peso");
		} else if (imc > 18.5 && imc < 24.9) {
			System.out.println("Peso normal");
		} else if (imc > 25 && imc < 29.9) {
			System.out.println("Sobrepeso");
		} else {
			System.out.println("Obesidade");
		}
	}

	// Classifique um número em positivo ou negativo,
	// par ou ímpar, e inteiro ou decimal.

	public static void exercicio20() {
		double numero;
		System.out.println("Informe um numero");
		numero = sc.nextDouble();

		if (numero > 0) {
			System.out.println("O número é positivo");
		} else {
			System.out.println("O número é negativo");
		}
		if (numero % 2 == 0) {
			System.out.println("O numero é par");
		} else {
			System.out.println("O numero é impar");
		}
		if (numero % 1 == 0) {
			System.out.println("O número é inteiro");
		} else {
			System.out.println("O número é decimal");
		}
	}

	// Implemente um programa que exiba um menu com opções de café da manhã
	// e o usuário deve escolher uma opção (1 - Pão com manteiga, 2 - Café com
	// leite,
	// 3 - Suco de laranja, 4 - Omelete).
	// O programa deve exibir a escolha feita.
	public static void exercicio21() {
		int opçãoDEcafé;
		System.out.println("Escolha uma opção de café da manhã");
		System.out.println("1 - Pão com manteiga");
		System.out.println("2 - Café com leite");
		System.out.println("3 - Suco de laranja");
		System.out.println("4 - Omelete");
		opçãoDEcafé = sc.nextInt();

		if (opçãoDEcafé == 1) {
			System.out.println("Opção de café escolhida");
			System.out.println("Pão com manteiga");

		} else if (opçãoDEcafé == 2) {
			System.out.println("Opção de café escolhida");
			System.out.println("Café com  leite");

		} else if (opçãoDEcafé == 3) {
			System.out.println("Opção de café escolhida");
			System.out.println("Suco de laranja");
		} else {
			System.out.println("Opção de café escolhida");
			System.out.println("Omelete");

		}
	}

	// Crie uma calculadora simples que permite ao usuário escolher
	// entre soma, subtração, multiplicação ou divisão.
	// O programa deve pedir dois números e realizar a operação escolhida.

	public static void exercicio22() {
		int n1, n2, soma, subtração, multiplicação, divisão;
		String operação;
		System.out.println("Escolha a operação que deseja realizar:");
		System.out.println("Soma:");
		System.out.println("Subtração:");
		System.out.println("multiplicação:");
		System.out.println("Divisão:");
		operação = sc.next();

		System.out.println("Informe o número 1");
		n1 = sc.nextInt();
		System.out.println("Informe o número 2");
		n2 = sc.nextInt();

		if (operação.equals("soma")) {
			soma = n1 + n2;
			System.out.println("O resultado da soma: " + soma + "!");
		} else if (operação.equals("multiplicação")) {
			multiplicação = n1 * n2;
			System.out.println("O resultado da multiplicação: " + multiplicação + "!");

		} else if (operação.equals("Subtração")) {
			subtração = n1 - n2;
			System.out.println("O resultado da subtração: " + subtração + "!");

		} else {
			divisão = n1 / n2;
			System.out.println("O resultado da divisão: " + divisão + "!");
		}
	}

	// Crie um programa onde o usuário deve escolher um tipo de transporte
	// (1 - Carro, 2 - Bicicleta, 3 - Ônibus, 4 - Avião) e o programa exibe
	// a velocidade média do transporte escolhido.

	public static void exercicio23() {
		int transporte;
		System.out.println("Escolha um tipo de transporte");
		System.out.println("1 - Carro");
		System.out.println("2 - Bicicleta");
		System.out.println("3 - Ônibus");
		System.out.println("4 - Avião");
		transporte = sc.nextInt();

		if (transporte == 1) {
			System.out.println("Opção de transporte escolhido");
			System.out.println("Carro");
			System.out.println("Velocidade de 80 km/h");

		} else if (transporte == 2) {
			System.out.println("Opção de transporte escolhido");
			System.out.println("Bicicleta");
			System.out.println("Velocidade de 20 km/h");

		} else if (transporte == 3) {
			System.out.println("Opção de transporte escolhido");
			System.out.println("Ônibus");
			System.out.println("Velocidade de 60 km/h");
		} else {
			System.out.println("Opção de transporte escolhido");
			System.out.println("Avião");
			System.out.println("Velocidade de 900 km/h");

		}
	}

	// Crie um programa que converta um valor informado pelo
	// usuário de uma moeda para outras moedas
	// por exemplo: 1 - Dólar, 2 - Euro, 3 - Real). O programa
	// deve mostrar o valor convertido com base na cotação atual.

	public static void exercicio24() {
		int moeda;
		double valor, dolar, euro, real;

		System.out.println("Conversor de moedas:");
		System.out.println("1 - Dólar");
		System.out.println("2 - Euro");
		System.out.println("3 - Real");
		moeda = sc.nextInt();

		if (moeda == 1) {
			System.out.println("Informa o valor");
			valor = sc.nextDouble();
			dolar = valor / 5.12;
			System.out.println("dolar: " + dolar);

		} else if (moeda == 2) {
			System.out.println("Informa o valor");
			valor = sc.nextDouble();
			euro = valor / 5.92;
			System.out.println("euro: " + euro);

		} else {
			System.out.println("Informa o valor");
			valor = sc.nextDouble();
			real = valor;
			System.out.println("real: " + real);

		}
	}

	// Implemente um programa onde o usuário escolhe uma figura geométrica
	// (1 - Círculo, 2 - Quadrado, 3 - Retângulo) e o programa pede as medidas
	// necessárias para calcular a área da figura escolhida.

	public static void exercicio25() {
		int figuraGeométrica;
		double area, raio, lado, base, altura;
		System.out.println("Escolha uma figura geométrica");
		System.out.println("1 - Círculo");
		System.out.println("2 - Quadrado");
		System.out.println("3 - Retângulo");
		figuraGeométrica = sc.nextInt();

		if (figuraGeométrica == 1) {
			System.out.println("Figura geométrica escolhida");
			System.out.println("Círculo");
			System.out.println("Informe o raio do criculo");
			raio = sc.nextDouble();
			area = 3.14 * raio * raio;
			System.out.println("A area do circulo é: " + area);

		} else if (figuraGeométrica == 2) {
			System.out.println("Figura geométrica escolhida");
			System.out.println("Quadrado");
			System.out.println("Informe o lado");
			lado = sc.nextDouble();
			area = lado * lado;
			System.out.println("A area do quadrado é: " + area);

		} else {
			System.out.println("Figura geométrica escolhida");
			System.out.println("Retângulo");
			System.out.println("Informe a base e altura");
			base = sc.nextDouble();
			altura = sc.nextDouble();
			area = base * altura;
			System.out.println("A area do retangulo é: " + area);

		}
	}
}
