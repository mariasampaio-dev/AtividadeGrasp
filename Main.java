
package com.ucb.atividadegrasp;

public class Main {
    
    public static void main(String[] args) {

        Obra obra1 = new Obra(
                "Sombras Urbanas",
                "Maria Eduarda"
        );

        Obra obra2 = new Obra(
                "Reflexos da Cidade",
                "Ana Silva"
        );

        Exposicao exposicao = new Exposicao();

        exposicao.adicionarObra(obra1);
        exposicao.adicionarObra(obra2);

        ControladorExposicao controlador =
                new ControladorExposicao();

        controlador.iniciarExposicao(exposicao);
    }
    
}
