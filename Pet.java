public class Pet{
    private int id;
    private String nome;
    private String tipo;
    private int idade;
    private String energia;
    private String sociabilidade;
    private String porte;
    private String raca;
    private int score;
    
    public Pet(int id, String nome, String tipo, int idade, String energia, String sociabilidade, String porte,
            String raca, int score) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.idade = idade;
        this.energia = energia;
        this.sociabilidade = sociabilidade;
        this.porte = porte;
        this.raca = raca;
        this.score = score;
    }

    public Pet(int id, String nome, String tipo, int idade, String energia, String sociabilidade, String porte,
            String raca) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.idade = idade;
        this.energia = energia;
        this.sociabilidade = sociabilidade;
        this.porte = porte;
        this.raca = raca;
       
    }
    
    public int calcularEnergia(Pet outropet){
        if(this.getEnergia().equalsIgnoreCase("Alta") && outropet.getEnergia().equalsIgnoreCase("Alta")){
            return 30;
        } else if (this.getEnergia().equalsIgnoreCase("Alta") && outropet.getEnergia().equalsIgnoreCase("Media")) {
            return 15;
        }
        return 0;
    }
    public int calcularSociabilidade( Pet outropet){
        if(this.getSociabilidade().equalsIgnoreCase("Alta") && outropet.getSociabilidade().equalsIgnoreCase("Alta")){
            return 30;
        } else if (this.getSociabilidade().equalsIgnoreCase("Alta") && outropet.getSociabilidade().equalsIgnoreCase("Media")) {
            return 15;
        }
        return 0;
    }
    public int calcularPorte(Pet outropet){
        if(this.getPorte().equalsIgnoreCase("Pequeno") && outropet.getPorte().equalsIgnoreCase("Pequeno")){
            return 30;
        } else if (this.getPorte().equalsIgnoreCase("Alto") && outropet.getPorte().equalsIgnoreCase("Pequeno")) {
            return 15;
        }
        return 0;
    }
    public int calcularScore(Pet outropet){
        return calcularEnergia(outropet) + calcularSociabilidade(outropet) + calcularPorte(outropet);
    }
    @Override
    public String toString() {
        return "Pet{" +
                "nome='" + nome + '\'' +
                ", tipo='" + tipo + '\'' +
                ", idade=" + idade +
                ", energia='" + energia + '\'' +
                ", sociabilidade='" + sociabilidade + '\'' +
                ", porte='" + porte + '\'' +
                ", raca='" + raca + '\'' +
                '}';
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

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getEnergia() {
        return energia;
    }

    public void setEnergia(String energia) {
        this.energia = energia;
    }

    public String getSociabilidade() {
        return sociabilidade;
    }

    public void setSociabilidade(String sociabilidade) {
        this.sociabilidade = sociabilidade;
    }

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}