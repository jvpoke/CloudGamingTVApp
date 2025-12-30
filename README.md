# Cloud Gaming TV App

Aplicativo Android nativo para TV otimizado para streaming de jogos via xCloud e Boosteroid.

## Características
- **Interface TV Nativa**: Resolução 1920x1080 horizontal com navegação otimizada para controle remoto e gamepad.
- **Baixa Latência**: Implementação utilizando ExoPlayer com configurações de ultra baixa latência.
- **Suporte a Codecs**: Compatível com H.264 e H.265 (HEVC).
- **Qualidade Adaptável**: Suporte a resoluções 1080p, 2K, 4K e bitrate de até 100Mbps.
- **Persistência de Login**: Mantém o usuário logado em ambas as plataformas.
- **Telemetria em Tempo Real**: Monitoramento de FPS, bitrate, perda de pacotes e resolução.

## Requisitos de Compilação
- **Android Studio Flamingo** ou superior.
- **Android SDK 33**.
- **Gradle 7.4.2**.
- **Compatibilidade**: Android 7.0 (API 24) ou superior.

## Guia de Compilação (Android Studio)
1. Clone este repositório: `git clone https://github.com/[SEU_USUARIO]/CloudGamingTVApp.git`
2. Abra o Android Studio e selecione "Open an Existing Project".
3. Navegue até a pasta do projeto e clique em OK.
4. Aguarde a sincronização do Gradle.
5. Conecte seu dispositivo (Firestick/Android TV) via ADB.
6. Clique em "Run" para instalar o APK.

## Guia de Compilação (Google Cloud Shell)
1. Abra o [Google Cloud Shell](https://shell.cloud.google.com).
2. Clone o repositório.
3. Execute `./gradlew assembleDebug` para gerar o APK.
4. O APK estará disponível em `app/build/outputs/apk/debug/`.

## Referências
- Baseado nos conceitos de baixa latência do projeto **xStreaming**.
- Interface inspirada no layout de consoles modernos para TV.

## Licença
MIT
