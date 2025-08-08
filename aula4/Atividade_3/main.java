public class Main {
    public static void main(String[] args) {
        Animal meuPet = new Animal("Rex", "Cachorro");

        System.out.println(meuPet.consultarInfo());

        meuPet.mudarNome("Max");
        System.out.println("Após mudar nome: " + meuPet.consultarInfo());

        meuPet.mudarNome("   ");
        System.out.println("Após tentar mudar para nome vazio: " + meuPet.consultarInfo());
    }
}