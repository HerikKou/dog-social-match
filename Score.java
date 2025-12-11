public class Score {
    public static void main(String[] args) {
        
        Pet pet1 = new Pet(1, "Rex", "Cachorro", 3, "Alta", "Alta", "Pequeno", "Beagle");
        Pet pet2 = new Pet(2, "Mia", "Gato", 2, "Media", "Media", "Pequeno", "Siamês");

        int score = pet1.calcularScore(pet2);
        String recomendacao;
            if(score >= 91){
            recomendacao = "Encontro livre em parque, totalmente seguro";
        } else if(score >= 71){
            recomendacao = "Encontro 1x1 em parque ou área aberta, supervisionado";
        } else if(score >= 51){
            recomendacao = "Encontros supervisionados; brincar em ambientes controlados";
        } else {
            recomendacao = "Evitar encontros diretos; apenas visualizações ou encontros curtos";
        }
        System.out.println("O score de compatibilidade entre Rex e Mia é: " + score + ". Recomenda-se: " + recomendacao);
    }
    
}
