public class Main {
    public static void main(String[] args) {
        // Primeira chamada: le o arquivo config.ini do disco e armazena em memoria
        ConfiguracaoJogo config1 = ConfiguracaoJogo.getInstance();
        config1.imprimirConfiguracoes();

        // Segunda chamada (simulando outro componente do sistema):
        // reutiliza a mesma instancia em memoria, sem reler o arquivo
        System.out.println("\n=== Acesso individual por outro componente ===");
        ConfiguracaoJogo config2 = ConfiguracaoJogo.getInstance();
        System.out.println("Usuario: " + config2.getUserName());
        System.out.println("Idioma: " + config2.getLanguage());
        System.out.println("Executavel: " + config2.getApplicationPath());
        System.out.println("Mesma instancia em memoria? " + (config1 == config2));
    }
}
