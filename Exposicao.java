
package com.ucb.atividadegrasp;

import java.util.ArrayList;
import java.util.List;

public class Exposicao {

    private List<Obra> obras;

    public Exposicao() {
        obras = new ArrayList<>();
    }

    // GRASP Creator
    // A exposição possui e gerencia as obras.
    public void adicionarObra(Obra obra) {
        obras.add(obra);
    }

    // GRASP High Cohesion
    // A própria exposição sabe listar suas obras.
    public void listarObras() {
        System.out.println("Obras da exposicao:");

        for (Obra obra : obras) {
            System.out.println(
                obra.getTitulo() + " - " + obra.getArtista()
            );
        }
    }
}