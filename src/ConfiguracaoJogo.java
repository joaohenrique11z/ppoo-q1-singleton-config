import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfiguracaoJogo {

    private static ConfiguracaoJogo instancia;
    private static final Path ARQUIVO_CONFIG = Path.of("config.ini");

    private String appId = "";
    private String userName = "";
    private String language = "";
    private String offline = "";
    private String autoDLC = "";
    private String buildId = "";
    private String dlcName = "";
    private String updateDB = "";
    private String signature = "";
    private String windowInfo = "";
    private String lvWindowInfo = "";
    private String applicationPath = "";
    private String workingDirectory = "";
    private String waitForExit = "";
    private String noOperation = "";

    private ConfiguracaoJogo() {
        carregarConfiguracoes();
    }

    public static synchronized ConfiguracaoJogo getInstance() {
        if (instancia == null) {
            instancia = new ConfiguracaoJogo();
        }
        return instancia;
    }

    private void carregarConfiguracoes() {
        System.out.println("[ConfiguracaoJogo] Lendo arquivo " + ARQUIVO_CONFIG + " do disco (apenas uma vez)...");
        try (BufferedReader reader = Files.newBufferedReader(ARQUIVO_CONFIG, StandardCharsets.UTF_8)) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.isBlank() || !linha.contains("=")) {
                    continue;
                }
                // split("=", 2) preserva '=' em valores Base64 (WindowInfo / LVWindowInfo)
                // e aceita valores vazios como WorkingDirectory=
                String[] partes = linha.split("=", 2);
                atribuirCampo(partes[0].trim(), partes[1].trim());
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

    public String getAppId() { return appId; }
    public String getUserName() { return userName; }
    public String getLanguage() { return language; }
    public String getOffline() { return offline; }
    public String getAutoDLC() { return autoDLC; }
    public String getBuildId() { return buildId; }
    public String getDlcName() { return dlcName; }
    public String getUpdateDB() { return updateDB; }
    public String getSignature() { return signature; }
    public String getWindowInfo() { return windowInfo; }
    public String getLvWindowInfo() { return lvWindowInfo; }
    public String getApplicationPath() { return applicationPath; }
    public String getWorkingDirectory() { return workingDirectory; }
    public String getWaitForExit() { return waitForExit; }
    public String getNoOperation() { return noOperation; }

    public void imprimirConfiguracoes() {
        System.out.println("=== Dados do Arquivo de Configuracao ===");
        System.out.println("AppId=" + appId);
        System.out.println("UserName=" + userName);
        System.out.println("Language=" + language);
        System.out.println("Offline=" + offline);
        System.out.println("AutoDLC=" + autoDLC);
        System.out.println("BuildId=" + buildId);
        System.out.println("DLCName=" + dlcName);
        System.out.println("UpdateDB=" + updateDB);
        System.out.println("Signature=" + signature);
        System.out.println("WindowInfo=" + windowInfo);
        System.out.println("LVWindowInfo=" + lvWindowInfo);
        System.out.println("ApplicationPath=" + applicationPath);
        System.out.println("WorkingDirectory=" + workingDirectory);
        System.out.println("WaitForExit=" + waitForExit);
        System.out.println("NoOperation=" + noOperation);
    }
}
