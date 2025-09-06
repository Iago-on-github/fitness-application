 # Rastreador de Atividades Físicas


Este projeto é uma aplicação full-stack de rastreamento de atividades físicas, desenvolvida com uma arquitetura de microsserviços. 
O objetivo é demonstrar a construção de um sistema distribuído, modular e escalável, que também integra funcionalidades de inteligência artificial para fornecer recomendações
personalizadas aos usuários.

Nele, você poderá obter um feedback personalizado sobre seu desempenho na atividade física registrada no geral, recomendações para melhoria, e sugestões para manter a saúde e boa qualidade durante a atividade física.
<div align="center">
<img width="312" height="312" alt="image" src="https://github.com/user-attachments/assets/9cedbb2d-77ee-4cd1-8bc4-2d8b868b1d62" />
</div>

## 🌟 Funcionalidades:

🔑 Autenticação de Usuário: Cadastro e login de usuários com autenticação segura via Keycloak.

🏃‍♂️ Registro de Atividades: Os usuários podem registrar atividades físicas, incluindo tipo de exercício, tempo e calorias gastas.

🧠 Recomendações com IA: Um sistema de IA que analisa os dados de atividades do usuário e gera recomendações personalizadas.

📈 Visualização de Dados: Painel para acompanhar o histórico de atividades e o progresso.

## 🛠️ Tecnologias Utilizadas

Backend: Java 17, Spring Boot, Spring Cloud, RabbitMQ, Keycloak, MongoDB, PostgreSQL

Frontend: React

Bancos de Dados: MongoDB (para dados de atividades), PostgreSQL (para dados de usuário e autenticação)

Containerização: Docker

Outras: Inteligência Artificial (lib. de IA - gemini - para recomendações)

## ▶️ Como Executar o Projeto
1. Clone o repositório com git clone
2. Inicie os Microsserviços
3. Navegue para a pasta de cada microserviço.
4. Inicie a aplicação Spring Boot usando sua IDE ou via terminal com: ./mvnw spring-boot:run 

5. Inicie a Aplicação Frontend:
6. Navegue para o diretório do frontend
7. Instale as dependências: npm install
8. Inicie a aplicação: npm run dev



###### 🤝 Contato: Desenvolvido por Iago Araújo. Sinta-se à vontade para entrar em contato através do meu LinkedIn ou e-mail.
