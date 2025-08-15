package controller;

public class indexController {
	public indexController() {
		super();
	}
	
	public int vetor(int[] v, int p) {
		//Quando p < 0, terminamos de percorrer o vetor
		if(p < 0) {
			return 0;
		}else {
			//Soma 1 se for negativo
			if(v[p] < 0) {
				return 1 + vetor(v, p - 1);
			}else {
				//Continua a recursão
				return vetor(v, p - 1);
			}
		}

	}
}
