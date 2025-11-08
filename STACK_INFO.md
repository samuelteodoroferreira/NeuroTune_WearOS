# 📱 Stack de Desenvolvimento Mobile - NeuroTune

## 🛠️ Tecnologias Utilizadas

### Linguagem
- **Kotlin 1.9.20** - Linguagem principal de desenvolvimento

### Plataformas
- **Android** - Plataforma móvel
- **Wear OS** - Plataforma para smartwatches

### UI Framework
- **Jetpack Compose** - Framework de UI declarativa
- **Wear Compose Material** - Componentes específicos para Wear OS
- **Material Design 3** - Design system para mobile

### Arquitetura
- **MVVM (Model-View-ViewModel)** - Padrão arquitetural
- **Coroutines** - Programação assíncrona
- **Flow** - Streams reativos

### Comunicação entre Dispositivos
- **Google Play Services Wearable** - Data Layer API
- **Wearable Data Layer** - Comunicação Wear ↔ Mobile

### APIs Externas
- **Retrofit 2.9.0** - Cliente HTTP
- **OkHttp 4.12.0** - Cliente HTTP subjacente
- **Gson** - Serialização JSON

### Sensores
- **Health Services API** - Sensores de saúde (batimentos)
- **SensorManager** - Sensores do Android (passos, acelerômetro)

### Outras Bibliotecas
- **Kotlinx Serialization** - Serialização de dados
- **EventBus** - Comunicação entre componentes
- **Lifecycle Components** - Gerenciamento de ciclo de vida

## 📦 Dependências Principais

### Wear OS Module
```kotlin
// UI
androidx.wear.compose:compose-material:1.2.1
androidx.wear.compose:compose-foundation:1.2.1
androidx.wear.compose:compose-navigation:1.2.0

// Health Services
androidx.health:health-services-client:1.0.0-rc01

// Data Layer
com.google.android.gms:play-services-wearable:18.1.0

// Networking
com.squareup.retrofit2:retrofit:2.9.0
com.squareup.retrofit2:converter-gson:2.9.0
```

### Mobile Module
```kotlin
// UI
androidx.compose.ui:ui:1.5.4
androidx.compose.material3:material3:1.1.2
androidx.navigation:navigation-compose:2.7.5

// Data Layer
com.google.android.gms:play-services-wearable:18.1.0

// EventBus
org.greenrobot:eventbus:3.3.1
```

### Shared Module
```kotlin
// Coroutines
org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3

// Data Layer
com.google.android.gms:play-services-wearable:18.1.0

// Serialization
org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0
```

## 🏗️ Estrutura do Projeto

```
NeuroTune/
├── shared/           # Módulo compartilhado
│   ├── models/      # Modelos de dados
│   └── Constants.kt # Constantes
├── wear/            # App Wear OS
│   ├── data/
│   │   ├── api/     # APIs externas
│   │   ├── sensor/  # Serviços de sensores
│   │   └── datalayer/ # Data Layer
│   ├── ui/
│   │   ├── screen/  # Telas
│   │   ├── viewmodel/ # ViewModels
│   │   └── navigation/ # Navegação
│   └── MainActivity.kt
└── mobile/          # App Mobile
    ├── data/
    │   └── datalayer/ # Data Layer
    ├── service/     # Serviços
    ├── ui/
    │   ├── screen/  # Telas
    │   ├── viewmodel/ # ViewModels
    │   └── navigation/ # Navegação
    └── MainActivity.kt
```

## 🔧 Configurações

### Gradle
- **Gradle Version**: 8.2
- **Android Gradle Plugin**: 8.2.0
- **Kotlin Version**: 1.9.20

### Android SDK
- **Compile SDK**: 34
- **Min SDK (Wear)**: 30
- **Min SDK (Mobile)**: 26
- **Target SDK**: 34

### Java Version
- **Java Version**: 17

## 📱 APIs Utilizadas

### OpenWeatherMap API
- **Tipo**: REST API
- **Uso**: Previsão do tempo
- **Formato**: JSON
- **Autenticação**: API Key

### ZenQuotes API
- **Tipo**: REST API
- **Uso**: Citações motivacionais
- **Formato**: JSON
- **Autenticação**: Não requerida

## 🎯 Padrões de Desenvolvimento

### Arquitetura
- **MVVM**: Separação de responsabilidades
- **Repository Pattern**: Camada de dados
- **Dependency Injection**: Injeção manual (pode ser melhorado com Hilt/Koin)

### Programação Assíncrona
- **Coroutines**: Para operações assíncronas
- **Flow**: Para streams de dados reativos
- **StateFlow**: Para estado observável

### Comunicação
- **Data Layer API**: Comunicação entre dispositivos
- **EventBus**: Comunicação interna no mobile
- **Retrofit**: Comunicação com APIs externas

## 📝 Notas de Desenvolvimento

### Sensores
- Implementação simplificada para desenvolvimento
- Em produção, usar Health Services API para maior precisão
- Fallback para simulação quando sensores não disponíveis

### Data Layer
- Comunicação assíncrona
- Requer ambos os apps instalados
- Conexão Bluetooth necessária

### APIs
- Rate limiting nas APIs gratuitas
- Tratamento de erros implementado
- Fallback para dados padrão em caso de falha

## 🚀 Próximas Melhorias

1. **Dependency Injection**: Implementar Hilt ou Koin
2. **Testing**: Adicionar testes unitários e de integração
3. **Persistência**: Adicionar Room Database para cache
4. **Notificações**: Implementar notificações para eventos importantes
5. **Analytics**: Adicionar tracking de uso
6. **Crash Reporting**: Implementar Firebase Crashlytics

## 📚 Documentação

- [Android Developers](https://developer.android.com)
- [Wear OS Developers](https://developer.android.com/training/wearables)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)

