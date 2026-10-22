package Entidade;
/*
 * Essa classe é responsável por representar a entidade 'Especialidade' do sistema.
 * Ela mapeia os dados da tabela 'especialidade' do banco de dados para um objeto no programa.
 * As especialidades (ex: Ortodontia, Endodontia) são usadas para categorizar os dentistas.
 */
public class Especialidade {
	
	// --- ATRIBUTOS (Dados da Especialidade) ---
    // São privados para garantir o encapsulamento.
	
    private int id;             // Chave Primária (Identificador único no banco)
    private String nome;       // Nome da especialidade (ex: "Ortodontia")
    private String descricao; // Pequeno texto descrevendo o que a especialidade faz
 
    // --- MÉTODOS GETTERS E SETTERS ---
    // Permitem ler (Get) e alterar (Set) os valores dos atributos privados.
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    /*
     * Método toString() Sobrescrito.
     * Sobrescrevemos para retornar o 'nome' da especialidade.
     * É importante para que o ComboBox na tela de Dentistas mostre o nome legível (ex: "Ortodontia")
     * e não um código estranho.
     */
    
    @Override
    public String toString() { return this.nome; }
}