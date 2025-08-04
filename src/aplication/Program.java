package aplication;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import entities.Contract;
import entities.Installment;
import services.ContractService;
import services.PaypalService;

public class Program {

    public static void main(String[] args) {

    Locale.setDefault(Locale.US);

    Scanner sc = new Scanner(System.in);

    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

/* */
    System.out.println("Entre com os dados do contrato: ");
    System.out.print("Numero do contrato: ");
    int number = sc.nextInt();
    System.out.println("Data (dd/MM/yyyy): ");
    LocalDate date = LocalDate.parse(sc.next(), fmt);
    System.out.print("Valor do contrato: ");
    double totalvalue = sc.nextDouble();

    Contract contract = new Contract( number, date, totalvalue);

    System.out.print(" Entre com o numero de parcelas: ");
    int n = sc.nextInt();

    ContractService contractService = new ContractService(new PaypalService());

    ContractService.processContract(contract, n);

    System.out.println("Parcelas: ");

    for(Installment installment : contract.getInstalments()){
        System.out.println(installment);
    }

























    sc.close();












        
    }


}
