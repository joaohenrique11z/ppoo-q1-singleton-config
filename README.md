# Questão 1 — Configuração (Padrão Singleton)

Solução da Questão 1 da Lista Avaliativa II de **Padrões de Projetos Orientados a Objetos (IFPE Campus Belo Jardim)**.

## Problema
Centralizar a leitura de um arquivo de configuração de jogo (`config.ini`) em memória para garantir consistência e desempenho, lendo o arquivo do disco apenas uma única vez e permitindo que múltiplos componentes acessem os campos individualmente.

## Onde o Padrão Singleton está implementado
- **`src/ConfiguracaoJogo.java`**:
  - Atributo estático privado `instancia`;
  - Construtor `private ConfiguracaoJogo()` (impede instanciação externa e realiza a única leitura do arquivo);
  - Método `public static synchronized ConfiguracaoJogo getInstance()` (ponto global de acesso à instância única).

## Como compilar e executar
```bash
javac -d out src/*.java
java -cp out Main
```

## Registro de uso de IA e ajustes
Todo o passo a passo sugerido pela IA, os prompts utilizados e os ajustes realizados pela dupla estão documentados diretamente no histórico de commits (`git log`).
