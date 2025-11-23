package view;

import controller.BuscaBinInt4;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] vet = {12,4,2,8,6,16};
		
		BuscaBinInt4 busca = new BuscaBinInt4();
		for(var i: vet) {
			busca.InserirDados(vet);
		}
		
		busca.MostraInOrder();
		busca.VerNivel(6);
		busca.RemoverDados(12);
		busca.MostraPostOrder();
		
		
	}

}
