# NeuroTune — Regulador de Emoções para Wear OS

 ## Este projeto nasceu da necessidade de oferecer ao usuário um feedback discreto e útil sobre seu estado emocional, combinando sensores do relógio com APIs externas e integração com o celular.

## O que é
NeuroTune é um aplicativo para Wear OS que ajuda a monitorar e regular emoções. Usa sensores do relógio, APIs de terceiros e comunicação com um app mobile Android para oferecer sugestões práticas, como exercícios de respiração, e acompanhar sinais vitais ao longo do dia.

## Funcionalidades principais
1. Sensores do Wear OS
   1. Monitoramento contínuo de batimentos cardíacos
   2. Contagem de passos via acelerômetro
   3. Detecção de estresse baseada em frequência cardíaca e variabilidade
2. APIs externas
   1. Previsão do tempo via OpenWeatherMap
   2. Frases motivacionais diárias via ZenQuotes
3. Comunicação Wear ↔ Mobile
   1. Sincronização de dados de saúde e atividades
   2. Mini chat entre relógio e celular
   3. Compartilhamento de clima e mensagens motivacionais

## Arquitetura do projeto
O repositório está dividido em três módulos:
1. `shared` — modelos, constantes e utilitários compartilhados
2. `wear` — aplicativo Wear OS (interface e lógica específica do relógio)
3. `mobile` — aplicativo Android para smartphone

## Stack tecnológica
- Linguagem: Kotlin  
- UI: Jetpack Compose (e Wear Compose para Wear OS)  
- Comunicação: Data Layer API (Google Play Services)  
- APIs externas: Retrofit + OkHttp  
- Assíncrono: Kotlin Coroutines  
- Serialização: Kotlinx Serialization  
- Build: Gradle

## Pré-requisitos
1. Android Studio Hedgehog ou superior  
2. JDK 17  
3. Android SDK 34  
4. Emulador Wear OS ou dispositivo físico Wear OS  
5. Celular Android para testar o módulo `mobile`

## Configuração rápida
1. Adicione sua API Key do OpenWeatherMap no arquivo:
   `wear/src/main/java/com/neurotune/wear/data/repository/WeatherRepository.kt`
2. Construa o projeto com Gradle (Android Studio ou linha de comando).
3. Instale o app Wear no emulador ou relógio e o app Mobile no celular.

## Como rodar (resumido)
1. Abra o projeto no Android Studio.  
2. Selecione o módulo `mobile` ou `wear` conforme o alvo.  
3. Configure o emulador ou conecte dispositivos físicos.  
4. Run / Debug normalmente pelo Android Studio.

## Estrutura de pastas (visão geral)
- `shared/` — código reutilizável entre módulos  
- `wear/` — app Wear OS  
- `mobile/` — app Android

## Contribuição
Contribuições são bem‑vindas. Abra uma issue para discutir ideias ou envie um pull request com pequenas alterações e uma descrição clara do que mudou.

## Licença
Este projeto está licenciado sob a Licença MIT. Veja o arquivo LICENSE para mais detalhes.
---
Projeto criado por Samuel Teodoro Ferreira.
samuelteodoroferreira@gmail.com


