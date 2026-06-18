package controle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.swing.JOptionPane;

public class Cidadao {

	private String nome;
	private LocalDate dtNascimento;
	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private String cpf;
	private String endereco;
	private String telefone;
	private String email;
	private int id;	

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public String getCpf() {
		return cpf;
	}

	public String getEndereco() {
		return endereco;
	}

	public String getTelefone() {
		return telefone;
	}

	public String getEmail() {
		return email;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getDtNascimento(){
		 return dtNascimento;
		 }
		 /**
		 * retorna a data formatada “dd/MM/yyyy”
		 * @return String
		 */
		 public String getDtNascimentoFormatado(){
		 return formato.format(dtNascimento);
		 }
		 // passando como parâmetro uma data no formato string “dd/MM/yyyy”
		 public void setDtNascimento(String d){
		 dtNascimento = LocalDate.parse(d, formato);
		 }
		 // passando como parâmetro uma data vinda do banco de dados.
		 public void setDtNascimento(java.sql.Date d){
		 dtNascimento = d.toLocalDate();
		 }
	 
	 public void inserir (){
			//1: Definir o comando SQL
			String sql = "INSERT INTO cidadao(nome, dt_nascimento, cpf, endereco, telefone, email) VALUES (?,?,?,?,?,?)";
			//2: Abrir uma conexão
			ConnectionFactory factory = new ConnectionFactory();
			try (Connection c = factory.obtemConexao()){
			//3: Pré compila o comando
			PreparedStatement ps = c.prepareStatement(sql);
			//4: Preenche os dados faltantes
			ps.setString(1, nome);
			ps.setDate(2, java.sql.Date.valueOf(dtNascimento));
			ps.setString(3, cpf);
			ps.setString(4, endereco);
			ps.setString(5, telefone);
			ps.setString(6, email);
			//5: Executa o comando
			ps.execute();
			}
			catch (Exception e){
			e.printStackTrace();
		}
	}
	 public void atualizar (){
		 
			//1: Definir o comando SQL
			String sql = "UPDATE cidadao SET nome = ?, dt_nascimento = ?, cpf = ?, endereco = ?, telefone = ?, email = ? WHERE cpf = ?";
			//2: Abrir uma conexão
			ConnectionFactory factory = new ConnectionFactory();
			try (Connection c = factory.obtemConexao()){
			//3: Pré compila o comando
			PreparedStatement ps = c.prepareStatement(sql);
			//4: Preenche os dados faltantes
			ps.setString(1, nome);
			ps.setDate(2, java.sql.Date.valueOf(dtNascimento));
			ps.setString(3, cpf);
			ps.setString(4, endereco);
			ps.setString(5, telefone);
			ps.setString(6, email);
			ps.setString(7, cpf);
			//5: Executa o comando
			ps.execute();
			}
			catch (Exception e){
			e.printStackTrace();
		}
	}	

		public void apagar (){
			//1: Definir o comando SQL
			String sql = "DELETE FROM cidadao WHERE cpf = ?";
			//2: Abrir uma conexão
			ConnectionFactory factory = new ConnectionFactory();
			try (Connection c = factory.obtemConexao()){
			//3: Pré compila o comando
			PreparedStatement ps = c.prepareStatement(sql);
			//4: Preenche os dados faltantes
			ps.setString(1, cpf);
			//5: Executa o comando
			if (ps.executeUpdate() == 1) {
				JOptionPane.showMessageDialog(null, "Cidadão excluído.");
			} else {
				JOptionPane.showMessageDialog(null, "CPF sem cadastro. Insira um novo CPF.");
		}
	}
		catch (Exception e){
		e.printStackTrace();
		}
	}

		public void listar(){
			//1: Definir o comando SQL
			String sql = "SELECT * FROM cidadao";
			//2: Abrir uma conexão
			ConnectionFactory factory = new ConnectionFactory();
			try (Connection c = factory.obtemConexao()){
			//3: Pré compila o comando
			PreparedStatement ps = c.prepareStatement(sql);
			//4: Executa o comando e guarda o resultado em um ResultSet
			ResultSet rs = ps.executeQuery();
			//5: itera sobre o resultado
			while (rs.next()){
			String nome = rs.getString("nome");
			setDtNascimento(rs.getDate("dt_nascimento"));
			String cpf = rs.getString("cpf");
			String endereco = rs.getString("endereco");
			String telefone = rs.getString("telefone");
			String email = rs.getString("email");
			
			setNome(nome);
			setCpf(cpf);
			setEndereco(endereco);
			setTelefone(telefone);
			setEmail(email);
			
		}
	}
		catch (Exception e){
		e.printStackTrace();
		}
	}

		public void consultar() {
				
			//1: Definir o comando SQL
			String sql = "SELECT * FROM cidadao WHERE cpf = ?";
			//2: Abrir uma conexão
			ConnectionFactory factory = new ConnectionFactory();
			try (Connection c = factory.obtemConexao()){
			//3: Pré compila o comando
			PreparedStatement ps = c.prepareStatement(sql);
			ps.setString(1, cpf);
			//4: Executa o comando e guarda o resultado em um ResultSet
			ResultSet rs = ps.executeQuery();
			//5: itera sobre o resultado
			if (rs.next()){
			nome = rs.getString("nome");
			setDtNascimento(rs.getDate("dt_nascimento"));
			cpf = rs.getString("cpf");
			endereco = rs.getString("endereco");
			telefone = rs.getString("telefone");
			email = rs.getString("email");
			id = rs.getInt("idCidadao");
		
		}
	} 
			catch (Exception e){
			e.printStackTrace();
		}
	}
		
}
