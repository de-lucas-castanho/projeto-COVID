package controle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.swing.JOptionPane;

public class CarteiraVacinacao {

	private LocalDate primeiraDose;
	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private LocalDate segundaDose;
	DateTimeFormatter formato1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	int idCarteiraVacinacao;
	int idCidadao;
	int idvacina;
	int numRegistro;
	int tomou;
	
	
	public int getTomou() {
		return tomou;
	}
	public void setTomou(int tomou) {
		this.tomou = tomou;
	}
	public int getNumRegistro() {
		return numRegistro;
	}
	public void setNumRegistro(int numRegistro) {
		this.numRegistro = numRegistro;
	}
	
	public DateTimeFormatter getFormato() {
		return formato;
	}
	public DateTimeFormatter getFormato1() {
		return formato1;
	}
	public int getIdCarteiraVacinacao() {
		return idCarteiraVacinacao;
	}
	
	public int getIdCidadao() {
		return idCidadao;
	}
	public int getIdvacina() {
		return idvacina;
	}
	public void setIdCidadao(int idCidadao) {
		this.idCidadao = idCidadao;
	}
	public void setIdvacina(int idvacina) {
		this.idvacina = idvacina;
	}
	public void setFormato(DateTimeFormatter formato) {
		this.formato = formato;
	}
	public void setFormato1(DateTimeFormatter formato1) {
		this.formato1 = formato1;
	}
	public void setIdCarteiraVacinacao(int idCarteiraVacinacao) {
		this.idCarteiraVacinacao = idCarteiraVacinacao;
	}
	
	public LocalDate getPrimeiraDose(){
		 return primeiraDose;
		 }
		 /**
		 * retorna a data formatada “dd/MM/yyyy”
		 * @return String
		 */
		 public String getPrimeiraDoseFormatado(){
		 return formato.format(primeiraDose);
		 }
		 // passando como parâmetro uma data no formato string “dd/MM/yyyy”
		 public void setPrimeiraDose(String d){
		 primeiraDose = LocalDate.parse(d, formato);
		 }
		 // passando como parâmetro uma data vinda do banco de dados.
		 public void setPrimeiraDose(java.sql.Date d){
		 primeiraDose = d.toLocalDate();
		 }
		 
	 public LocalDate getSegundaDose(){
		 return segundaDose;
		 }
		 /**
		 * retorna a data formatada “dd/MM/yyyy”
		 * @return String
		 */
		 public String getSegundaDoseFormatado(){
		 return formato.format(segundaDose);
		 }
		 // passando como parâmetro uma data no formato string “dd/MM/yyyy”
		 public void setSegundaDose(String d){
		 segundaDose = LocalDate.parse(d, formato);
		 }
		 // passando como parâmetro uma data vinda do banco de dados.
		 public void setSegundaDose(java.sql.Date d){
		 segundaDose = d.toLocalDate();
		 }
	
	public void inserir (){
		//1: Definir o comando SQL
		String sql = "INSERT INTO carteira_vacinacao(idcidadao, idvacina, primeira_dose, segunda_dose, tomou) VALUES (?,?,?,?,?)";
		//2: Abrir uma conexão
		ConnectionFactory factory = new ConnectionFactory();
		try (Connection c = factory.obtemConexao()){
		//3: Pré compila o comando
		PreparedStatement ps = c.prepareStatement(sql);
		//4: Preenche os dados faltantes
		ps.setInt(1, idCidadao);
		ps.setInt(2, idvacina);
		ps.setDate(3, java.sql.Date.valueOf(primeiraDose));
		
		if (segundaDose != null) {
		ps.setDate(4, java.sql.Date.valueOf(segundaDose));
		} else {
			ps.setDate(4, null);
		}
		ps.setInt(5, tomou);
		
		//5: Executa o comando
		ps.execute();
		}
		catch (Exception e){
		e.printStackTrace();
		}
	} 
		 
	 public void atualizar (){
		 
		//1: Definir o comando SQL
		String sql = "UPDATE carteira_vacinacao SET idvacina = ?, primeira_dose = ?, segunda_dose = ?, tomou = ? WHERE idcidadao = ?";
		//2: Abrir uma conexão
		ConnectionFactory factory = new ConnectionFactory();
		try (Connection c = factory.obtemConexao()){
		//3: Pré compila o comando
		PreparedStatement ps = c.prepareStatement(sql);
		//4: Preenche os dados faltantes
		ps.setInt(1, idvacina);
		ps.setDate(2, java.sql.Date.valueOf(primeiraDose));
		
		if (segundaDose != null) {
		ps.setDate(3, java.sql.Date.valueOf(segundaDose));
		} else {
			ps.setDate(3, null);
		}
		ps.setInt(4, tomou);
		ps.setInt(5, idCidadao);
	
		//5: Executa o comando
		ps.execute();
		}
		catch (Exception e){
		e.printStackTrace();
		}
		} 
		 
	 public void apagar (){
			//1: Definir o comando SQL
			String sql = "DELETE FROM carteira_vacinacao WHERE idcidadao = ?";
			//2: Abrir uma conexão
			ConnectionFactory factory = new ConnectionFactory();
			try (Connection c = factory.obtemConexao()){
			//3: Pré compila o comando
			PreparedStatement ps = c.prepareStatement(sql);
			//4: Preenche os dados faltantes
			ps.setInt(1, idCidadao);
			//5: Executa o comando
			if (ps.executeUpdate() == 1) {
				JOptionPane.showMessageDialog(null, "Aplicação excluída.");
			} else {
				JOptionPane.showMessageDialog(null, "Aplicação não cadastrada. Insira um novo CPF.");
			}
			}
			catch (Exception e){
			e.printStackTrace();
			}
			} 
	 public void consultar() {
		
			//1: Definir o comando SQL
			String sql = "select cv.idvacina, cv.primeira_dose ,cv.segunda_dose,cv.tomou, numero_registro "
					+ "from carteira_vacinacao cv,vacina v "
					+ "WHERE cv.idcidadao = ? "
					+ "and cv.idvacina = v.idvacina";
			//2: Abrir uma conexão
			ConnectionFactory factory = new ConnectionFactory();
			try (Connection c = factory.obtemConexao()){
			//3: Pré compila o comando
			PreparedStatement ps = c.prepareStatement(sql);
			ps.setInt(1, idCidadao);
			//4: Executa o comando e guarda o resultado em um ResultSet
			ResultSet rs = ps.executeQuery();
			//5: itera sobre o resultado
			if (rs.next()){
			idvacina = rs.getInt("idvacina");
			setPrimeiraDose(rs.getDate("primeira_dose"));
			
			if (rs.getDate("segunda_dose") != null) {
				setSegundaDose(rs.getDate("segunda_dose"));
			} 
			
			tomou = rs.getInt("tomou");
			numRegistro = rs.getInt("numero_registro");
					
		}
	} 
			catch (Exception e){
			e.printStackTrace();
		}
	} 
}
