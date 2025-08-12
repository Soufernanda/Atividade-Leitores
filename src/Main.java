//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Pessoa[] p= new Pessoa[2];
        Livro[] l= new Livro[3];

        p[0]= new Pessoa("Javilson",20, "M");
        p[1]=new Pessoa("Pascalina",25,"F");

        l[0]=new Livro("Use a Cebeça!","Bert Bates e Kathy Sierra",470,p[0]);
        l[1]=new Livro("Aprendendo Java", "José da Silva",200,p[1]);
        l[2]=new Livro("Redes de Computadores","Andrew Tanenbaum & Nick Feamster",300,p[1]);

        l[0].abrir();
        l[0].folhear(200);
        l[0].avancarPag();
        System.out.println(l[0].detalhes());
    }
}