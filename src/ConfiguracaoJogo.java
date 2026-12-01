import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConfiguracaoJogo {

    private static ConfiguracaoJogo instancia;
    private static final String ARQUIVO_CONFIG = "config.ini";

    private String appId;
    private String userName;
    private String language;
    private String offline;
    private String autoDLC;
    private String buildId;
    private String dlcName;
    private String updateDB;
    private String signature;
    private String windowInfo;
    private String lvWindowInfo;
    private String applicationPath;
    private String workingDirectory;
    private String waitForExit;
    private String noOperation;

    private ConfiguracaoJogo() {
        carregarConfiguracoes();
    }

    public static ConfiguracaoJogo getInstance() {
        if (instancia == null) {
            instancia = new ConfiguracaoJogo();
        }
        return instancia;
    }

    private void carregarConfiguracoes() {
        System.out.println("[ConfiguracaoJogo] Lendo arquivo " + ARQUIVO_CONFIG + " do disco...");
        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO_CONFIG))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split("=");
                if (partes.length == 2) {
                    atribuirCampo(partes[0].trim(), partes[1].trim());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler arquivo de configuracao: " + e.getMessage(), e);
        }
    }

    private void atribuirCampo(String chave, String valor) {
        switch (chave) {
            case "AppId" -> this.appId = valor;
            case "UserName" -> this.userName = valor;
            case "Language" -> this.language = valor;
            case "Offline" -> this.offline = valor;
            case "AutoDLC" -> this.autoDLC = valor;
            case "BuildId" -> this.buildId = valor;
            case "DLCName" -> this.dlcName = valor;
            case "UpdateDB" -> this.updateDB = valor;
            case "Signature" -> this.signature = valor;
            case "WindowInfo" -> this.windowInfo = valor;
            case "LVWindowInfo" -> this.lvWindowInfo = valor;
            case "ApplicationPath" -> this.applicationPath = valor;
            case "WorkingDirectory" -> this.workingDirectory = valor;
            case "WaitForExit" -> this.waitForExit = valor;
            case "NoOperation" -> this.noOperation = valor;
        }
    }
}
