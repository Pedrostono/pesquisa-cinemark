# Cinema Survey System - Android App

This project is an Android application developed in Java designed to conduct and manage cinema-related surveys. It allows users to register interviewee data, 
collect opinions on cinema habits, and provides an administrative dashboard with real-time data visualization.

## 🚀 Features

- **Splash Screen**: Professional initial loading screen with branding transition.
- **Authentication System**: Secure login for administrators/users to access the results dashboard.
- **Survey Data Collection**:
    - **Spontaneous Research**: Open fields for spontaneous movie suggestions.
    - **Stimulated Research**: Selection-based questions for better data categorization.
    - **Metadata Tracking**: Automatically captures **Date, Time, and GPS Location** (City/Local) for every entry.
- **Admin Dashboard**:
    - **Interactive Charts**: Powered by `MPAndroidChart`.
        - **Bar Chart 1**: Visualizes common cinema problems (e.g., high prices, sound quality).
        - **Bar Chart 2**: Visualizes cinema attendance frequency.
    - **Smart Movie Ranking**: Automatically normalizes movie names (removing extra spaces and case sensitivity), counts occurrences, and ranks them in descending order.
    - **Respondent Logs**: Detailed history of participants showing Name, Phone, and Visit Metadata.
- **Data Management**: Full **Room Database** integration for persistent storage. Features a "Clear Data" option to wipe research history without affecting system users.

## 🛠 Technologies Used

- **Language**: Java
- **UI Framework**: Android XML (ConstraintLayout, NestedScrollView, Material Design)
- **Database**: [Room Persistence Library](https://developer.android.com/training/data-storage/room) (SQLite abstraction)
- **Charts**: [MPAndroidChart](https://github.com/PhilJay/MPAndroidChart)
- **Architecture**: DAO (Data Access Object) pattern for clean and maintainable code.
- **Location Services**: Google Play Services Location API.

## 📂 Project Structure Highlights

- `RespostasActivity`: Manages the analytics dashboard, chart rendering, and data processing.
- `SplashActivity`: The entry point of the app with a timed transition.
- `banco`: Contains the database heart (`AppDatabase`, `AppDao`) and Entities (`Usuario`, `Entrevistado`, `Resposta`).
- `Normalization Logic`: Implements `.trim().toLowerCase()` to ensure data consistency in rankings.

## ⚙️ Installation

1. Clone the repository.
2. Open the project in **Android Studio**.
3. Sync the project with Gradle files.
4. Build and run on an Android device or emulator (Minimum SDK: API 24+).

## 📄 Author

Developed by **Pedro Henrique Martins**.

---
*This project was developed as a academic evaluation for Android Development, and has no real connection with cinemark or any real business*




# 🌏 Pt-br
# Sistema de Pesquisa de Cinema - Aplicativo Android

Este projeto é um aplicativo Android desenvolvido em Java, projetado para realizar e gerenciar pesquisas relacionadas a cinema. Ele permite registrar dados dos entrevistados, coletar opiniões sobre hábitos de cinema e oferece um painel administrativo com visualização de dados em tempo real.

## 🚀 Funcionalidades

- **Tela de Splash**: Tela inicial profissional com transição de marca.
- **Sistema de Autenticação**: Login seguro para administradores/usuários acessarem o painel de resultados.
- **Coleta de Dados da Pesquisa**:
  - **Pesquisa Espontânea**: Campos abertos para sugestões de filmes.
  - **Pesquisa Estimulada**: Perguntas com opções de seleção para melhor categorização dos dados.
  - **Registro de Metadados**: Captura automática de **Data, Hora e Localização GPS** (Cidade/Local) para cada entrada.
- **Painel Administrativo**:
  - **Gráficos Interativos**: Utilizando `MPAndroidChart`.
    - **Gráfico de Barras 1**: Exibe problemas comuns do cinema (ex: preços altos, qualidade do som).
    - **Gráfico de Barras 2**: Exibe a frequência de ida ao cinema.
  - **Ranking Inteligente de Filmes**: Normaliza automaticamente os nomes dos filmes (removendo espaços extras e diferenças entre maiúsculas/minúsculas), conta ocorrências e classifica em ordem decrescente.
  - **Registro de Entrevistados**: Histórico detalhado dos participantes, exibindo Nome, Telefone e Metadados da visita.
- **Gerenciamento de Dados**: Integração completa com o **Room Database** para armazenamento persistente. Possui uma opção de "Limpar Dados" que apaga o histórico da pesquisa sem afetar os usuários do sistema.

## 🛠 Tecnologias Utilizadas

- **Linguagem**: Java
- **Framework de UI**: Android XML (ConstraintLayout, NestedScrollView, Material Design)
- **Banco de Dados**: Room Persistence Library (abstração do SQLite)
- **Gráficos**: MPAndroidChart
- **Arquitetura**: Padrão DAO (Data Access Object) para código limpo e de fácil manutenção
- **Serviços de Localização**: Google Play Services Location API

## 📂 Estrutura do Projeto (Destaques)

- `RespostasActivity`: Gerencia o painel analítico, renderização de gráficos e processamento de dados.
- `SplashActivity`: Ponto de entrada do aplicativo com transição temporizada.
- `banco`: Contém o núcleo do banco de dados (`AppDatabase`, `AppDao`) e as entidades (`Usuario`, `Entrevistado`, `Resposta`).
- `Lógica de Normalização`: Implementa `.trim().toLowerCase()` para garantir consistência nos rankings.

## ⚙️ Instalação

1. Clone o repositório.
2. Abra o projeto no **Android Studio**.
3. Sincronize o projeto com os arquivos Gradle.
4. Compile e execute em um dispositivo Android ou emulador (SDK mínimo: API 24+).

## 📄 Autor

Desenvolvido por **Pedro Henrique Martins**.

---

*Este projeto foi desenvolvido como avaliação acadêmica para a disciplina de Desenvolvimento Android e não possui ligação real com o Cinemark ou qualquer outra empresa.*
