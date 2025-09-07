package br.edu.fateczl.PilhaString;

public class Pilha {
	No topo;
	
	public boolean isEmpty() {
		
		if(topo == null) {
			return true;
		}
		return false;
	}
	
	public void push(String e) {
		No elemento = new No();
		elemento.dado = e;
		elemento.proximo = topo;
		topo = elemento;
	}
	
	public String pop() throws Exception {
		if(isEmpty()) {
			throw new Exception("Pilha está vazia.");
		}
		
		String valor = topo.dado;
		topo = topo.proximo;
		return valor;
	}
	
	public String top() throws Exception {
		if(isEmpty()) {
			throw new Exception("Pilha está vaiza");
		}
		
		String valor = topo.dado;
		return valor;
	}
	
	public int tamanho() {
		int cont = 0;
		if(!isEmpty()) {
			No aux = topo;
			cont = 1;
			while(aux.proximo != null) {
				cont++;
				aux = aux.proximo;
			}
		}
		
		return cont;
	}
}
