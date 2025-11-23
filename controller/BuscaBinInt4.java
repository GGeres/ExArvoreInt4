package controller;

import lib.gjgeres.ArvoreInt.ArvoreInt;

public class BuscaBinInt4 {
	public BuscaBinInt4() {
		// TODO Auto-generated constructor stub
	}
	
ArvoreInt arvore = new ArvoreInt();
	
	public void InserirDados(int [] vetor) {
		for(int i : vetor) {
			arvore.insert(i);
		}	
	}
	
	public void RemoverDados(int i) {
		try {
			arvore.remove(i);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void VerNivel(int i) {
		arvore.search(i);
	}
	
	public void MostraInOrder() {
		try {
			arvore.infixSearch();
			System.out.println(" ");
			System.out.println("===================================================================================");
			System.out.println(" ");
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	public void MostraPostOrder() {
		try {
			arvore.postfixSearch();
			System.out.println(" ");
			System.out.println("===================================================================================");
			System.out.println(" ");
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
}
