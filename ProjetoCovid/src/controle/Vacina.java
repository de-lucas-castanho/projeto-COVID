package controle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JOptionPane;

public class Vacina {

	String nome;
	int qtdDoses;
	int periodo;
	int numeroRegistro;
	int id;
	
	public int getNumeroRegistro() {
		return numeroRegistro;
	}
	public void setNumeroRegistro(int numeroRegistro) {
		this.numeroRegistro = numeroRegistro;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public int getQtdDoses() {
		return qtdDoses;
	}
	public int getPeriodo() {
		return periodo;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public void setQtdDoses(int qtdDoses) {
		this.qtdDoses = qtdDoses;
	}
	public void setPeriodo(int periodo) {
		this.periodo = periodo;
	}
	
	 public void inserir (){
			//1: Definir o comando SQL
			String sql = "INSERT INTO vacina(nome, qtd_doses, periodo, numero_registro) VALUES (?,?,?,?)";
			//2: Abrir uma conexão
			ConnectionFactory factory = new ConnectionFactory();
			try (Connection c = factory.obtemConexao()){
			//3: Pré compila o comando
			PreparedStatement ps = c.prepareStatement(sql);
			//4: Preenche os dados faltantes
			ps.setString(1, nome);
			ps.setInt(2, qtdDoses);
			ps.setInt(3, periodo);
			ps.setInt(4, numeroRegistro);
			
			//5: Executa o comando
			ps.execute();
			}
			catch (Exception e){
			e.printStackTrace();
		}
	}
	 public void atualizar (){
		 
			//1: Definir o comando SQL
			String sql = "UPDATE vacina SET nome = ?, qtd_doses = ?, periodo = ? WHERE numero_registro = ?";
			//2: Abrir uma conexão
			ConnectionFactory factory = new ConnectionFactory();
			try (Connection c = factory.obtemConexao()){
			//3: Pré compila o comando
			PreparedStatement ps = c.prepareStatement(sql);
			//4: Preenche os dados faltantes
			ps.setString(1, nome);
			ps.setInt(2, qtdDoses);
			ps.setInt(3, periodo);
			ps.setInt(4, numeroRegistro);
			
			//5: Executa o comando
			ps.execute();
			}
			catch (Exception e){
			e.printStackTrace();
		}
	}
		public void apagar (){
			//1: Definir o comando SQL
			String sql = "DELETE FROM vacina WHERE numero_registro = ?";
			//2: Abrir uma conexão
			ConnectionFactory factory = new ConnectionFactory();
			try (Connection c = factory.obtemConexao()){
			//3: Pré compila o comando
			PreparedStatement ps = c.prepareStatement(sql);
			//4: Preenche os dados faltantes
			ps.setInt(1, numeroRegistro);
			//5: Executa o comando
			if (ps.executeUpdate() == 1) {
				JOptionPane.showMessageDialog(null, "Vacina excluída.");
			} else {
				JOptionPane.showMessageDialog(null, "Vacina sem cadastro. Insira um novo número de registro.");
		}
	}
		catch (Exception e){
		e.printStackTrace();
		}
	}
		public void consultar() {
			
			//1: Definir o comando SQL
			String sql = "SELECT * FROM vacina WHERE numero_registro = ?";
			//2: Abrir uma conexão
			ConnectionFactory factory = new ConnectionFactory();
			try (Connection c = factory.obtemConexao()){
			//3: Pré compila o comando
			PreparedStatement ps = c.prepareStatement(sql);
			ps.setInt(1, numeroRegistro);
			//4: Executa o comando e guarda o resultado em um ResultSet
			ResultSet rs = ps.executeQuery();
			//5: itera sobre o resultado
			if (rs.next()){
			nome = rs.getString("nome");
			qtdDoses = rs.getInt("qtd_doses");
			periodo = rs.getInt("periodo");
			id = rs.getInt("idvacina");
			
		}
	} 
			catch (Exception e){
			e.printStackTrace();
		}
	}
}
