* TechTaste - Service Registry (Eureka Server)
* 🌐 Sistema de Registro e Descoberta de Microsserviços
 
* Sistema desenvolvido para Alura - BBTS 2026 que implementa um servidor de registro Eureka para a plataforma TechTaste, 
* permitindo que microsserviços se registrem e descubram uns aos outros dinamicamente, facilitando a comunicação entre 
* serviços, balanceamento de carga e tolerância a falhas.
 
* 📋 Funcionalidades Principais
 
* ✅ **Service Registry** - Servidor central para registro de microsserviços
* ✅ **Service Discovery** - Descoberta dinâmica de serviços disponíveis
* ✅ **Health Monitoring** - Monitoramento de saúde das instâncias registradas
* ✅ **High Availability** - Suporte a múltiplas instâncias e failover
* ✅ **REST API** - Interface RESTful para consulta e gerenciamento
* ✅ **Dashboard Web** - Interface gráfica para monitoramento dos serviços
 
* 🛠️ Tecnologias Utilizadas
 
* | Tecnologia | Versão | Finalidade |
* |------------|--------|------------|
* | Java | 21 | Linguagem de programação |
* | Spring Boot | 3.5.16 | Framework principal |
* | Spring Cloud Netflix Eureka Server | 2025.0.3 | Service registry e discovery |
* | Spring Boot Actuator | - | Monitoramento e métricas |
* | Maven | - | Gerenciador de dependências |
 
* 📚 Pré-requisitos
 
* Java JDK 21 ou superior
* Maven 3.6+
* Conhecimento básico de microsserviços
* Terminal/Console para execução
* Porta 8081 disponível (padrão do Eureka Server)
   
* 📦 Estrutura do Projeto
*   service-registry/
*   ├── src/
*   │ ├── main/
*   │ │ ├── java/
*   │ │ │ └── br/com/techtaste/service_registry/
*   │ │ │ └── ServiceRegistryApplication.java
*   │ │ └── resources/
*   │ │ └── application.properties
*   │ └── test/
*   ├── pom.xml
*   └── README.md
   
* 🚀 Como Executar
* Pré-requisitos
* Java JDK 21+
* Maven 3.6+
* Eureka Server rodando em http://localhost:8081
* Postman/Insomnia (para testes)
  
* Passos para Execução
* mvn clean package
* java -jar target/service-registry-0.0.1-SNAPSHOT.jar
 
* Ou via Maven:
 
* mvn spring-boot:run
* 
* ### Passos para Execução
 
* http://localhost:8081
 
* 🎯 Endpoints do Service Registry
 
* Dashboard Web
* URL: http://localhost:8081
 
* Descrição: Interface gráfica para visualizar todos os serviços registrados, suas instâncias e status de saúde
 
* API REST do Eureka
* Endpoint	Método	Descrição
* /eureka/apps	GET	Lista todos os serviços registrados
* /eureka/apps/{service-id}	GET	Detalhes de um serviço específico
* /eureka/apps/{service-id}/{instance-id}	GET	Detalhes de uma instância específica
* /eureka/apps/{service-id}/{instance-id}	DELETE	Remove uma instância do registro
 
* Endpoints de Monitoramento (Spring Boot Actuator)
* Health Check: http://localhost:8081/actuator/health
* Métricas: http://localhost:8081/actuator/metrics
* Info: http://localhost:8081/actuator/info
  
 
* 📊 Diagrama de Arquitetura

````mermaid
graph TB
    Client1[ms-pedidos] -->|Registro| Eureka[Eureka Server<br/>:8081]
    Client2[ms-usuarios] -->|Registro| Eureka
    Client3[ms-produtos] -->|Registro| Eureka
    Gateway[API Gateway] -->|Descoberta| Eureka
    
    Client1 -->|Heartbeat| Eureka
    Client2 -->|Heartbeat| Eureka
    Client3 -->|Heartbeat| Eureka
    
    Dev[Desenvolvedor] -->|Dashboard Web| Eureka
    
    classDef eureka fill:#FF9800,stroke:#333,stroke-width:2px,color:#fff
    classDef service fill:#2196F3,stroke:#333,stroke-width:2px,color:#fff
    classDef gateway fill:#4CAF50,stroke:#333,stroke-width:2px,color:#fff
    classDef dev fill:#9E9E9E,stroke:#333,stroke-width:2px,color:#fff
    
    class Eureka eureka
    class Client1,Client2,Client3 service
    class Gateway gateway
    class Dev dev

````



*📊 Diagrama de Classes
  
````mermaid
classDiagram
    direction TB
    
    class ServiceRegistryApplication {
        +main(String[] args)
    }
    
    class SpringApplication {
        +run(Class, String[])
    }
    
    class ApplicationProperties {
        <<config>>
        -spring.application.name
        -server.port
        -eureka.client.*
        -eureka.server.*
    }
    
    class EurekaServer {
        <<component>>
        +registrarServico()
        +renovarInstancia()
        +cancelarInstancia()
        +listarServicos()
        +atualizarStatus()
    }
    
    class EurekaDashboard {
        <<web>>
        +paginaPrincipal()
        +detalhesServico()
        +statusInstancias()
    }
    
    ServiceRegistryApplication --> SpringApplication : utiliza
    ServiceRegistryApplication --> ApplicationProperties : carrega
    ServiceRegistryApplication --> EurekaServer : ativa
    EurekaServer --> EurekaDashboard : alimenta
    
    note for ServiceRegistryApplication "Ponto de entrada da aplicação\nHabilita Eureka Server\nGerencia registros de serviços"
    note for EurekaServer "Gerencia ciclo de vida dos serviços\nRenovações, cancelamentos e consultas"
````
*🔧 Configurações Principais
  
* application.properties
* # Nome da Aplicação
* spring.application.name=service-registry
 
* # Porta do Servidor
* server.port=8081
 
* # Eureka Server Configurations
* eureka.client.register-with-eureka=false
* eureka.client.fetch-registry=false
* eureka.client.service-url.defaultZone=http://localhost:8081/eureka
  
  
* 📝 Observações Técnicas
* Arquitetura do Eureka Server
* Service Registry Centralizado: Mantém um registro de todas as instâncias de microsserviços ativas
* Heartbeat Mechanism: Cada serviço envia pulsos periódicos para renovar seu registro (padrão: 30 segundos)
* Eviction Strategy: Remove automaticamente instâncias que não renovam o registro (padrão: 90 segundos)
* Replication: Suporte a cluster com replicação entre múltiplos servidores Eureka
* AP System: Prioriza disponibilidade em detrimento de consistência (padrão de sistemas distribuídos)
 
* Ciclo de Vida de Registro
* Registro: Serviço se registra no Eureka ao iniciar
* Renovação: Envia heartbeats periódicos para manter o status "UP"
* Descoberta: Outros serviços consultam o Eureka para encontrar serviços disponíveis
* Cancelamento: Serviço se desregistra ao encerrar graciosamente
* Evicção: Serviço é removido automaticamente se não renovar o registro
 
* Dashboard Web
* O Eureka Server oferece uma interface web que exibe:
* Todos os serviços registrados
* Status de cada instância (UP/DOWN/STARTING/OUT_OF_SERVICE)
* Endereços e portas das instâncias
* Métricas de saúde e ambiente
* Histórico de registros
  
* Boas Práticas Aplicadas
* ✅ Configuração Externalizada: Propriedades em application.properties
* ✅ Auto-Configuração: Spring Boot gerencia configurações automaticamente
* ✅ Monitoramento Integrado: Actuator para métricas e health checks
* ✅ Interface Web: Dashboard para visualização dos serviços
* ✅ Resiliência: Tolerância a falhas com evicção automática
* ✅ Desenvolvimento Ágil: Maven para build e gerenciamento de dependências
  
* 🔍 Troubleshooting
* Problemas Comuns
* Problema	Solução
* Eureka Server não inicia	Verificar se a porta 8081 não está em uso
* Serviços não aparecem no dashboard	Confirmar que os clientes estão configurados corretamente
* Instâncias sendo removidas	Verificar se os heartbeats estão sendo enviados
* Conflito de portas	Alterar server.port para outra porta disponível
  
* Logs Importantes
* Started Eureka Server
* Registered instance service-registry with status UP (válido apenas para modo cluster)
* Fetching registry from Eureka (válido apenas para modo cluster)
* Renewal threshold: 1
 
* Comandos Úteis
* # Verificar portas em uso
* netstat -ano | findstr 8081
 
* # Matar processo na porta 8081 (Windows)
* taskkill /PID [PID] /F
 
* # Matar processo na porta 8081 (Linux/Mac)
* kill -9 [PID]
  
* 📚 Dependências Principais
* <!-- Spring Cloud Netflix Eureka Server -->
* <dependency>
*     <groupId>org.springframework.cloud</groupId>
*     <artifactId>spring-cloud-starter-netflix-eureka-server</artifactId>
* </dependency>
 
* <!-- Spring Boot Actuator para Monitoramento -->
* <dependency>
*     <groupId>org.springframework.boot</groupId>
*     <artifactId>spring-boot-starter-actuator</artifactId>
* </dependency>
  
* 🚦 Status do Projeto
* Componente	Status	Observação
* Eureka Server	✅ Ativo	Disponível na porta 8081
* Dashboard Web	✅ Ativo	Interface gráfica acessível
* Service Registry	✅ Ativo	Recebendo registros de serviços
* Health Checks	✅ Ativo	Monitoramento de instâncias
* API REST	✅ Ativo	Endpoints disponíveis
 
* 🔗 Relacionamento com Outros Microsserviços
* O Service Registry atua como ponto central para a descoberta de serviços na plataforma TechTaste:
 
* ms-pedidos: Registra-se no Eureka para ser descoberto
* ms-usuarios: Registra-se no Eureka para ser descoberto
* ms-produtos: Registra-se no Eureka para ser descoberto
* api-gateway: Consulta o Eureka para rotear requisições
 
* 📈 Performance e Escalabilidade
* Capacidade: Suporta centenas de microsserviços simultaneamente
* Escalabilidade: Pode ser configurado em cluster para alta disponibilidade
* Cache: Mantém registros em memória para consultas rápidas
* Replicação: Sincroniza dados entre instâncias em modo cluster
 
* 🛡️ Segurança
* Por padrão, o Eureka Server não possui autenticação embutida
* Recomenda-se utilizar Spring Security para proteger endpoints sensíveis
* Ideal para ambientes de desenvolvimento e redes internas confiáveis
 
* 📝 Notas de Versão
* Versão 1.0.0
* ✅ Implementação inicial do Eureka Server
* ✅ Dashboard web para monitoramento
* ✅ Configuração standalone (single node)
* ✅ Integração com Spring Boot Actuator
* ✅ Suporte a registro e descoberta de serviços