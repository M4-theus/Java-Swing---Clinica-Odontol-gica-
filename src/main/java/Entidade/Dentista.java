package Entidade;

public class Dentista { 
	// As variáveis/atributos privados para garantir o encapsulamento (só podem ser acessados via Get/Set).
    private int id;			 // Chave Primária
    private String nome; 	 // Nome completo do dentista
    private String email; 	 // E-mail de contato
    private double valorConsulta; // Valor cobrado por consulta
    private int cro;		 // Número do registro no Conselho Regional de Odontologia
    private String cpf; 	// Cadastro de Pessoa Física
    private Especialidade especialidade;

    // --- MÉTODOS GETTERS E SETTERS ---
    // Permitem ler (Get) e alterar (Set) os valores dos atributos privados.
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public double getValorConsulta() { return valorConsulta; }
    public void setValorConsulta(double valorConsulta) { this.valorConsulta = valorConsulta; }
    public int getCro() { return cro; }
    public void setCro(int cro) { this.cro = cro; }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    // Métodos para manipular o objeto Especialidade vinculado a este Dentista
    public Especialidade getEspecialidade() { return especialidade; }
    public void setEspecialidade(Especialidade especialidade) { this.especialidade = especialidade; }
}