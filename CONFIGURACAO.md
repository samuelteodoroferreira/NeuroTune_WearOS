# ⚙️ Configuração do NeuroTune

## 📋 Checklist de Configuração

### 1. API Key do OpenWeatherMap

1. Acesse https://openweathermap.org/api
2. Crie uma conta gratuita
3. Obtenha sua API Key
4. Edite o arquivo `wear/src/main/java/com/neurotune/wear/data/repository/WeatherRepository.kt`
5. Substitua `YOUR_API_KEY` pela sua chave:

```kotlin
private val apiKey = "sua_chave_api_aqui"
```

### 2. Permissões

O app requer as seguintes permissões:

**Wear OS:**
- `BODY_SENSORS` - Para acessar batimentos cardíacos
- `ACTIVITY_RECOGNITION` - Para contar passos
- `INTERNET` - Para APIs externas
- `ACCESS_FINE_LOCATION` - Para localização (clima)
- `VIBRATE` - Para feedback tátil

**Mobile:**
- `INTERNET` - Para comunicação
- `VIBRATE` - Para notificações

### 3. Build do Projeto

```bash
# Build completo
./gradlew build

# Build apenas Wear
./gradlew :wear:assembleDebug

# Build apenas Mobile
./gradlew :mobile:assembleDebug
```

### 4. Instalação

**Wear OS:**
```bash
./gradlew :wear:installDebug
```

**Mobile:**
```bash
./gradlew :mobile:installDebug
```

### 5. Configuração do Data Layer

1. Certifique-se de que ambos os apps estão instalados
2. Conecte o relógio ao telefone via Bluetooth
3. Verifique a conexão no app mobile (deve mostrar "Conectado")

## 🔧 Troubleshooting

### Problemas com Sensores

**Sintoma:** Sensores não funcionam no emulador

**Solução:** 
- Use um dispositivo físico para testes de sensores
- Ou use os valores simulados (já implementados no código)

### Problemas com Data Layer

**Sintoma:** Apps não se comunicam

**Soluções:**
1. Verifique se ambos os apps estão instalados
2. Reinicie ambos os dispositivos
3. Verifique a conexão Bluetooth
4. Certifique-se de que o Wear OS está atualizado

### Problemas com API de Clima

**Sintoma:** Clima não carrega

**Soluções:**
1. Verifique a chave API do OpenWeatherMap
2. Verifique a conexão com a internet
3. Verifique os limites da API gratuita (60 requisições/minuto)

## 📱 Testes

### Teste de Sensores

1. Abra o app no relógio
2. Observe o círculo pulsante (deve mudar de cor baseado no estresse)
3. Verifique os batimentos cardíacos na tela

### Teste de API Externa

1. Acesse a tela de Clima
2. Verifique se os dados são carregados
3. Acesse a tela de Motivação
4. Verifique se as citações aparecem

### Teste de Data Layer

1. Abra o app no relógio e no mobile
2. No relógio, envie uma mensagem via Chat
3. No mobile, verifique se a mensagem aparece
4. No mobile, envie uma mensagem
5. No relógio, verifique se a mensagem aparece

## 🎯 Próximos Passos

1. Configure sua API Key do OpenWeatherMap
2. Teste em dispositivos físicos
3. Personalize as cores e textos
4. Adicione mais funcionalidades conforme necessário

## 📚 Recursos Adicionais

- [Documentação Wear OS](https://developer.android.com/training/wearables)
- [Data Layer API](https://developer.android.com/training/wearables/data/data-items)
- [OpenWeatherMap API](https://openweathermap.org/api)
- [ZenQuotes API](https://zenquotes.io/)

