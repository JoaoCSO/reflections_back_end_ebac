package leitura;

import anotacoes.Tabela;
import modelos.Cliente;

public class LeitorAnotacao {

    public static void main(String[] args) {

        // Pega a classe cliente
        Class<?> classe = Cliente.class;

        // Verifica se a anotação está presente
        if (classe.isAnnotationPresent(Tabela.class)) {

            // Recupera a anotação
            Tabela tabela = classe.getAnnotation(Tabela.class);

            // Imprime o valor da anotação (nome da tabela)
            System.out.println("Nome da tabela: " + tabela.value());

        } else {
            System.out.println("A anotação @Tabela não está presente na classe.");
        }
    }
}
