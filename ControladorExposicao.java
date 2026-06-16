
package com.ucb.atividadegrasp;

public class ControladorExposicao {
    
     // GRASP Controller
    // Responsável por receber e coordenar as operações.
    public void iniciarExposicao(Exposicao exposicao) {
        System.out.println("Exposicao iniciada!");
        exposicao.listarObras();
    }
}
