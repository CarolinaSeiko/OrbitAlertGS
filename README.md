# OrbitAlert

## Integrantes

Carolina Seiko Biadola - RM 558839
Kevin Bueno - RM 556761
Sophia Barnabé Alves das Neves - RM 558267

## Descrição do projeto

O OrbitAlert é um aplicativo Android desenvolvido em Kotlin com Jetpack Compose para a Global Solution.

O objetivo do aplicativo é simular uma solução de monitoramento climático e ambiental, permitindo que o usuário visualize regiões brasileiras, estados monitorados e possíveis eventos de risco, como chuvas intensas, queimadas, seca, calor, tempestades e enchentes.

O projeto foi baseado na proposta original feita em Flutter, mas reconstruído em Kotlin utilizando os conceitos estudados em aula.

## Tema da solução

O tema do projeto está relacionado ao monitoramento de riscos climáticos e ambientais.

A proposta do OrbitAlert é ajudar na conscientização e na prevenção, mostrando informações simples sobre regiões e estados que podem estar sujeitos a eventos climáticos.

## Funcionalidades

Tela de Splash com animação e nome do aplicativo.
Tela de introdução com explicação sobre o app.
Botões para avançar e voltar na introdução.
Tela de login simples.
Tela Home com acesso às principais funcionalidades.
Lista de regiões monitoradas.
Filtro de busca por região.
Tela de detalhe da região.
Lista de estados relacionados à região selecionada.
Tela de detalhe do estado.
Tela Sobre com explicação do projeto.
Navegação funcional entre as telas.


# Telas do Aplicativo



| Introdução | ![](images/IntroScreen.png) |
| Splash 1 | ![](images/Splash1.png) |
| Splash 2 | ![](images/Splash2.png) |
| Splash 3 | ![](images/splash3.png) |
| Login | ![](images/loginScreen.png) |
| Home | ![](images/homeScreen_.png) |
| Lista de Regiões | ![](images/RegiãoScreenList.png) |
| Filtro | ![](images/Filtro.png) |
| Detalhe da Região | ![](images/RegiaoDetailScreen.png) |
| Detalhe do Estado | ![](images/EstadoDetailScreen.png) |
| Sobre | ![](images/AboutScreen.png) |
## Fluxo de telas

O aplicativo segue o seguinte fluxo principal:

Splash
Introdução
Login
Home
Lista de Regiões
Detalhe da Região
Detalhe do Estado

A tela Sobre pode ser acessada a partir da tela Home.

Fluxo principal:

Splash -> Introdução -> Login -> Home -> Lista de Regiões -> Detalhe da Região -> Detalhe do Estado

Fluxo secundário:

Home -> Sobre

## Tecnologias utilizadas

Kotlin
Jetpack Compose
Material 3
Navigation Compose
Lottie para animação
Listas mockadas
Estados com remember e mutableStateOf

## Organização do projeto

O projeto foi organizado em pacotes, seguindo o padrão trabalhado em aula.

Pacotes principais:

com.CarolinaSophiaKevin.orbitalert

MainActivity.kt

model
Estado.kt
Intro.kt
Regiao.kt

repository
OrbitAlertRepository.kt

navigation
AppNavigation.kt
Routes.kt

ui
components
AppLogo.kt
EstadoCard.kt
LogoAnimated.kt
OrbitTopBar.kt
RegiaoCard.kt

screens
AboutScreen.kt
EstadoDetailScreen.kt
HomeScreen.kt
IntroScreen.kt
LoginScreen.kt
RegiaoDetailScreen.kt
RegiaoListScreen.kt
SplashScreen.kt

theme

## Models

O aplicativo possui três classes principais na pasta model.

Regiao: representa uma região brasileira monitorada.
Estado: representa um estado relacionado a uma região e a um evento climático.
Intro: representa os textos exibidos na tela de introdução.

## Dados mockados

Os dados do aplicativo estão no arquivo OrbitAlertRepository.kt.

Esse arquivo contém listas fixas utilizadas para simular o funcionamento do aplicativo.

Foram criados dados mockados de páginas da introdução, regiões brasileiras, estados monitorados e eventos climáticos.

Esses dados permitem que o app funcione sem banco de dados ou API externa.

## Navegação

A navegação entre telas foi feita com Navigation Compose.

As rotas estão organizadas no arquivo Routes.kt.

A configuração principal da navegação está no arquivo AppNavigation.kt.

O app utiliza rotas sem parâmetro e rotas com parâmetro, como nos detalhes de região e estado.

## Interações do usuário

O usuário pode avançar e voltar na tela de introdução, digitar um e-mail na tela de login, entrar na Home, acessar a lista de regiões, buscar uma região pelo nome, limpar o filtro de busca, clicar em uma região para visualizar seus detalhes, clicar em um estado para visualizar seus detalhes, acessar a tela Sobre e voltar entre as telas usando os botões de navegação.

## Requisitos atendidos

1. Tela de Splash

O aplicativo possui uma tela de Splash com o nome OrbitAlert e uma animação.

2. Tela de Introdução

O aplicativo possui uma tela de introdução com ícone, título, descrição e botões para avançar e voltar.

3. Navegação entre telas

O aplicativo utiliza Navigation Compose para navegar entre as telas.

Além da Splash e da Introdução, o app possui as seguintes telas: Login, Home, Lista de Regiões, Detalhe da Região, Detalhe do Estado e Sobre.

4. Componentes Compose e organização visual

O projeto utiliza componentes como Column, Row, Card, LazyColumn, Scaffold, Button, OutlinedTextField, Text e Icon.

Também foram criados componentes reutilizáveis, como AppLogo, OrbitTopBar, RegiaoCard, EstadoCard e LogoAnimated.

5. Exibição de dados relacionados ao projeto

O aplicativo utiliza listas mockadas com dados relacionados ao tema de monitoramento climático e ambiental.

Os dados incluem regiões brasileiras, estados e eventos climáticos.

6. Interação com o usuário

O usuário pode interagir com o aplicativo por meio de botões, filtro de busca e seleção de itens nas listas.

7. Organização do projeto e uso de estados

O projeto foi separado em pacotes de responsabilidade simples: model, repository, navigation, ui/components e ui/screens.

O app utiliza estados simples com remember e mutableStateOf, conforme estudado em aula.

## Como executar o projeto

Abrir o projeto no Android Studio.
Aguardar o Gradle sincronizar.
Selecionar um emulador ou dispositivo Android.
Clicar em Run.
Navegar pelo aplicativo a partir da tela Splash.

## Observação

O aplicativo foi desenvolvido com base nos conceitos estudados em aula, utilizando Kotlin, Jetpack Compose, componentes reutilizáveis, listas mockadas, estados simples e navegação entre telas.

A proposta foi manter a estrutura simples e compatível com o conteúdo apresentado pelo professor, adaptando o projeto original em Flutter para Kotlin.
