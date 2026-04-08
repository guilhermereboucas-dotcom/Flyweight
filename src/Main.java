public class Main {
    public static void main(String[] args) {

        System.out.println("------Blocos do tipo Pedra--------");
        Bloco pedra1 = BlocoFactory.getBloco("Pedra", "pedra.png",true);
        Bloco pedra2 = BlocoFactory.getBloco("Pedra", "pedra.png",true);
        Bloco pedra3 = BlocoFactory.getBloco("Pedra", "pedra.png",true);
        pedra1.exibir(10,64,20);
        pedra2.exibir(11,64,20);
        pedra3.exibir(12,64,20);

        System.out.println("------Blocos do tipo Grama--------");
        Bloco grama1 = BlocoFactory.getBloco("Grama", "grama.png", true);
        Bloco grama2 = BlocoFactory.getBloco("Grama", "grama.png", true);
        grama1.exibir(15,64,22);
        grama2.exibir(16,64,22);

        System.out.println("------Blocos do tipo Madeira------");
        Bloco madeira = BlocoFactory.getBloco("Madeira", "madeira.png", true);
        madeira.exibir(30,65,10);

        System.out.println("\n" +
                "pedra1 e pedra2 são o mesmo objeto? " + (pedra1==pedra2));
    }
}
