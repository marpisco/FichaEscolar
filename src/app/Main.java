package app;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AlunoDAO.createTable();
		
		new AlunoForm().setVisible(true);
	}

}
