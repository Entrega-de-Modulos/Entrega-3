# Lambda Kafka Consumer

Este projeto é uma aplicação **Spring Boot** que utiliza **Spring Cloud Function** e **Spring Cloud Stream** para consumir mensagens de um tópico Kafka. O objetivo é demonstrar uma arquitetura orientada a eventos simples e desacoplada.

## 🚀 Implementação

A aplicação define um consumidor funcional (`Consumer<Mensagem>`) que processa mensagens recebidas.

### Principais Componentes:

*   **Spring Cloud Function**: Permite definir a lógica de negócios como funções Java padrão (`java.util.function.Consumer`).
*   **Spring Cloud Stream Kafka**: Abstrai a complexidade da conexão com o Kafka, realizando o *binding* automático entre o tópico e a função.
*   **MensagemFunction**: O componente principal que contém a lógica de consumo. Ele escuta o tópico configurado e imprime o conteúdo da mensagem no console.

### Configuração (`application.yaml`):

*   **Função**: `mensagemConsumer`
*   **Tópico Kafka**: `mensagem`
*   **Grupo de Consumo**: `mensagemGroup`

## 🛠️ Como Executar (Docker Compose)

O projeto inclui um arquivo `docker-compose.yaml` que orquestra todos os serviços necessários (Zookeeper, Kafka e a própria aplicação).

### Pré-requisitos

*   Docker e Docker Compose instalados.

### Passos:

1.  Na raiz do projeto, execute o comando:

    ```bash
    docker-compose up -d --build
    ```

    Isso irá:
    *   Subir o **Zookeeper** (necessário para o Kafka).
    *   Subir o **Kafka** (exposto na porta `9092`).
    *   Compilar a aplicação e criar uma imagem Docker.
    *   Iniciar o container da aplicação (`lambda-consumer`), conectado à rede do Kafka.

2.  Para verificar se a aplicação está consumindo mensagens, acompanhe os logs:

    ```bash
    docker logs lambda-consumer
    ```
## 🔄 Pipeline CI/CD (GitHub Actions)

O projeto possui um workflow de Integração e Entrega Contínua configurado em `.github/workflows/build-deploy.yaml`.

### Funcionamento:

*   **Gatilho**: O pipeline é acionado automaticamente a cada `push` nas branches `main` e `develop`.
*   **Steps**:
    1.  **Checkout**: Baixa o código do repositório.
    2.  **Login DockerHub**: Autentica no Docker Hub utilizando *Secrets* do GitHub (`DOCKERHUB_USERNAME` e `DOCKERHUB_TOKEN`).
    3.  **Build**: Constrói a imagem Docker da aplicação (`lambda-kafka:latest`).
    4.  **Deploy**: Envia (push) a imagem gerada para o registro no Docker Hub.

Isso garante que a versão mais recente da aplicação esteja sempre disponível como uma imagem Docker pronta para uso.
