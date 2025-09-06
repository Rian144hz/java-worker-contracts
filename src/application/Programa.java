package application;

import entities.ContratoDeHoras;
import entities.Departamento;
import entities.Trabalhador;
import entities.enums.NivelDeTrabalhador;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class Programa {
    public static void main(String[] args) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Scanner sc = new Scanner(System.in);
        System.out.print("Entre com o nome do departamento:");
        String nomeDoDepartamento = sc.nextLine();
        System.out.println("Digite os dados do funcionário:");
        System.out.print("Nome:");
        String nometrabalhador = sc.nextLine();
        System.out.print("Nivel:");
        String nivelDeTrabalhador = sc.nextLine();
        System.out.print("Salario Base:");
        Double salarioBase = sc.nextDouble();

        Trabalhador trabalhador = new Trabalhador(nometrabalhador, NivelDeTrabalhador.valueOf(nivelDeTrabalhador), salarioBase, new Departamento(nomeDoDepartamento));
        System.out.print("Quantos contratos esse trabalhador tem: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Entre com o contrato #" + (i+1) +" data:");
            System.out.println("(DD/MM/YYYY): ");
            Date dataDigitada = sdf.parse(sc.next());
            System.out.print("Valor por hora:");
            double valorDigitado = sc.nextDouble();
            System.out.print("Duração (horas): ");
            int valorEmHoras = sc.nextInt();
            ContratoDeHoras contrato = new ContratoDeHoras(dataDigitada,valorDigitado,valorEmHoras);
            trabalhador.adiconarContrato(contrato);

        }
        System.out.println();
        System.out.print("Entre com o mês e ano para calcular o salario (MM/YYYY):");
        String mesEanoDigitados = sc.next();
        int mes = Integer.parseInt(mesEanoDigitados.substring(0,2));
        int ano = Integer.parseInt(mesEanoDigitados.substring(3));
        System.out.println("Nome: "+trabalhador.getName());
        System.out.println("Departamento: "+trabalhador.getDepartamento().getNome());
        System.out.printf("Salário de %s: %.2f%n", mesEanoDigitados, trabalhador.renda(mes, ano));


        sc.close();
    }
}
