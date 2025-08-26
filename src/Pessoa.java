public class Pessoa {
        //Criação de 2 atributos
        String nome = "";
        int idade = 0;

        //Criação de um método
        void imprimirDados(){
            System.out.println("Nome: " + this.nome);
            System.out.println(("Idade:" + this.idade));
            //System.out.println(nome + " - " + idade);
        }

        void imprimir(String nome, int idade) {
            System.out.println(nome + " - " + idade);
        }
    }

