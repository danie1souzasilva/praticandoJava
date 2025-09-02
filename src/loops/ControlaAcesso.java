package loops;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ControlaAcesso {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> convidadosCadastrados = new ArrayList<>();
        convidadosCadastrados.add("Larissa");
        convidadosCadastrados.add("julia");
        convidadosCadastrados.add("gabriela");
        convidadosCadastrados.add("Daniela");
        convidadosCadastrados.add("Maria");
        System.out.println("digite o nome do convidado: ");
        String convidado;
       /** do {
            convidado = scanner.next();

            if (convidado.equals("ver")){
                System.out.println(convidadosCadastrados);

            }else if (convidado.equals("sair")){
                break;
            }
            else if (convidadosCadastrados.contains(convidado)) {
                System.out.println("convidado já está cadastrado");

            } else if(convidadosCadastrados.add(convidado)){

            }
            System.out.println(convidadosCadastrados);
        }while (!convidado.contains("sair"));*/

                do {
                    System.out.print("Digite o nome do convidado (ou 'ver' para listar, 'sair' para encerrar): ");
                    convidado = scanner.next();

                    switch (convidado) {
                        case "ver":
                            System.out.println("Convidados cadastrados: " + convidadosCadastrados);
                            break;

                        case "sair":
                            break;

                        default:
                            if (convidadosCadastrados.contains(convidado)) {
                                System.out.println("Convidado já está cadastrado.");
                            } else {
                                convidadosCadastrados.add(convidado);
                                System.out.println("Convidado adicionado.");
                            }
                            break;
                    }

                } while (!convidado.equals("sair"));

                scanner.close();
                System.out.println("Programa encerrado.");
            }
        }




