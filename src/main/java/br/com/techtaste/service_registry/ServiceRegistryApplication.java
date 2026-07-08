package br.com.techtaste.service_registry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Classe principal da aplicação Service Registry (Eureka Server).
 * Esta classe é responsável por inicializar o servidor de registro de serviços
 * Eureka, que atua como um Service Registry no padrão de arquitetura de
 * microsserviços. O Eureka Server permite que os microsserviços se registrem
 * e descubram uns aos outros dinamicamente, facilitando a comunicação
 * entre serviços, load balancing e tolerância a falhas.
 *
 * @author TechTaste Team
 * @version 1.0
 */

@SpringBootApplication
@EnableEurekaServer
public class ServiceRegistryApplication {

	/**
	 * Método principal que inicia a aplicação do Service Registry.
	 * Este método é o ponto de entrada para a JVM e utiliza o
	 * SpringApplication.run() para inicializar o contexto da aplicação
	 * Spring Boot, habilitando o servidor Eureka com todas as configurações
	 * necessárias para o registro e descoberta de serviços.
	 * Quando a aplicação é iniciada, o Eureka Server estará disponível
	 * na porta configurada (geralmente 8081) e aguardará o registro
	 * dos microsserviços clientes.
	 *
	 * @param args Argumentos de linha de comando passados durante a execução
	 *             da aplicação, que podem ser utilizados para configurações
	 *             específicas ou parâmetros de ambiente.
	 * 
	 */

	public static void main(String[] args) {

		SpringApplication.run(ServiceRegistryApplication.class, args);
	}

}