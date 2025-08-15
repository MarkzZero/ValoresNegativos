package view;
import javax.swing.JOptionPane;

import controller.indexController;
public class index {
	public static void main(String[] args) {
		indexController index = new indexController();
		int[] v = new int[5];
		int p = 4;
		
		for(int i = 0; i < 5; i++) {
			v[i] = Integer.parseInt(JOptionPane.showInputDialog("Insira o valor da " + (i+1) + "° do vetor: "));
		}
		
		int r = index.vetor(v, p);
		
		System.out.println("Número de negativos no vetor: " + r);
	}
}
