public class TesteEmendas {
    public static void main(String[] args) {
        
        EmendaIndividual ei1 = new EmendaIndividual(1001, "André de Paula", 200000.00, "2023-02-27", "Especial");
        EmendaIndividual ei2 = new EmendaIndividual(1002, "Carlos Veras", 300000.00, "2023-03-15", "Especial");
        EmendaIndividual ei3 = new EmendaIndividual(1003, "Fernando Monteiro", 400000.00, "2023-04-10", "Especial");

      EmendaBancada eb1 = new EmendaBancada(2001, "Bancada de Pernambuco", 25000000.00, "2023-03-20", "Pernambuco");
        EmendaBancada eb2 = new EmendaBancada(2002, "Bancada de Pernambuco", 18000000.00, "2023-04-05", "Pernambuco");
        EmendaBancada eb3 = new EmendaBancada(2003, "Bancada de Pernambuco", 12000000.00, "2023-05-12", "Pernambuco");

        EmendaComissao ec1 = new EmendaComissao(3001, "Comissão de Educação", 5000000.00, "2023-03-18", "Educação");
        EmendaComissao ec2 = new EmendaComissao(3002, "Comissão de Saúde", 7000000.00, "2023-04-22", "Saúde");
        EmendaComissao ec3 = new EmendaComissao(3003, "Comissão de Desenvolvimento Regional", 6000000.00, "2023-05-30", "Desenvolvimento Regional");

        EmendaRelator er1 = new EmendaRelator(4001, "Relator Geral", 15000000.00, "2023-03-28", "Relator Geral", "Prefeitura do Recife");
        EmendaRelator er2 = new EmendaRelator(4002, "Relator Geral", 8000000.00, "2023-04-18", "Relator Geral", "Prefeitura de Olinda");
        EmendaRelator er3 = new EmendaRelator(4003, "Relator Geral", 9500000.00, "2023-05-22", "Relator Geral", "Prefeitura de Caruaru");

       
        System.out.println("Emenda Individual 1: " + ei1.getAutor() + ", valor: " + ei1.getValor() + ", data: " + ei1.getData());
        System.out.println("Emenda Bancada 1: " + eb1.getBancada() + ", valor: " + eb1.getValor() + ", data: " + eb1.getData());
        System.out.println("Emenda Comissão 1: " + ec1.getComissao() + ", valor: " + ec1.getValor() + ", data: " + ec1.getData());
        System.out.println("Emenda Relator 1: " + er1.getBeneficiario() + ", valor: " + er1.getValor() + ", data: " + er1.getData());
    }
}