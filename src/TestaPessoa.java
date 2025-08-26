public class TestaPessoa {
    public static void main(String[] args) {
        //classe objeto = new Classe()
        //A linha a baixo cria (instancia) o objeto ola
        Pessoa ze = new Pessoa();
        ze.nome = "Zé da Silva";
        ze.idade = 30;
        ze.imprimirDados();

        //System.out.println(ze.nome);
        //System.out.println(ze.idade);

        Pessoa Eduardo = new Pessoa();

        Eduardo.nome = "Eduardo Mateus";
        Eduardo.idade = 22;
        Eduardo.imprimirDados();

        //System.out.println(Eduardo.nome);
        //System.out.println(Eduardo.idade);
    }
}
