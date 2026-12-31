# Umi

Leitor de mangá e player de anime no mesmo app Android — fork open-source do
[Animetail](https://github.com/Animetailapp/Animetail), que por sua vez é baseado no
[Mihon](https://github.com/mihonapp/mihon) / Tachiyomi e no [Aniyomi](https://github.com/aniyomiorg/aniyomi).

**Versão atual:** `0.1.4` · `applicationId`: `app.umi.reader` · Android 8+ (arm64-v8a e universal)

---

## Download

| Arquivo | ABI | Tamanho | Link |
|---------|-----|---------|------|
| `app-arm64-v8a-debug.apk` | arm64-v8a (recomendado) | ~116 MB | [release v0.1.4](https://github.com/Edward41666/umi/releases/download/v0.1.4/app-arm64-v8a-debug.apk) |
| `app-universal-debug.apk` | todas | ~274 MB | [release v0.1.4](https://github.com/Edward41666/umi/releases/download/v0.1.4/app-universal-debug.apk) |

Todas as releases: https://github.com/Edward41666/umi/releases

O APK é assinado com chave de debug (é uma build de desenvolvimento). Para instalar, permita
"instalar de fontes desconhecidas" no Android.

---

## Novidades da 0.1.4

- **Link do Discord no app atualizado**: agora aponta para o convite oficial do servidor (`https://discord.gg/Qc8yAqb5S`), em Configurações → Sobre → Discord e no atalho da tela principal.
- Versão 0.1.4 (`versionCode 150`).

## Novidades da 0.1.3

- Nome do projeto, repositório e créditos atualizados para Umi.
- Versão 0.1.3 (`versionCode 149`).

## Novidades da 0.1.2

- **Discord e TorrServer removidos** do app (sem `libdiscord_partner_sdk.so`, sem
  `libanimetail_discord.so`, sem `libtorrserver`).
- **Modo avançado opcional** (`Configurações → Avançado → Modo avançado`): por padrão o app mostra
  só o essencial; telas técnicas (Monitoramento, Conexões, Armazenamento, Segurança, Avançado,
  Fontes) ficam ocultas até ligar o modo avançado.
- Créditos e tela de licenças atualizados; passo de créditos no onboarding.
- Build feita pelo GitHub Actions (workflow **Build Umi APK**).

---

## Recursos

- Leitura de mangá no estilo Mihon, com fontes via extensões
- Player de anime com MPV, AniSkip, pular abertura/ending (automático e manual), contagem regressiva
  cancelável para o próximo episódio, segurar para acelerar
- Heatmap local de reprodução (100 bandas) na barra de progresso, gravado no banco do próprio
  aparelho — sem servidor
- Home com continuar assistindo, lançamentos e favoritos
- Download de capítulos/episódios para ler/assistir offline
- Rastreamento em AniList e TMDB
- Tela **Configurações → Sobre → Créditos e Licenças** com os projetos originais, autores,
  licenças e links

---

## Extensões de conteúdo

O Umi **não vem com nenhuma fonte** e **não hospeda conteúdo**. Para ler mangá/manhwa e assistir
anime, adicione a loja de extensões:

- Repositório: https://github.com/Edward41666/umi-extensoes
- **URL da loja de mangá/manhwa:**
  ```
  https://raw.githubusercontent.com/Edward41666/umi-extensoes/main/index.pb
  ```
- **URL da loja de anime:**
  ```
  https://raw.githubusercontent.com/Edward41666/umi-extensoes/main/index-anime.pb
  ```

Cada seção do Umi usa um formato protobuf diferente (mangá e anime), por isso são dois arquivos.

Extensões disponíveis na loja **Umi Extensões**:

| Tipo | Extensão | Fonte | Aviso |
|------|----------|-------|-------|
| Mangá | Tao Sect | taosect.com | Misto |
| Mangá | Manga Stop | mangastop.net | Misto |
| Mangá | OneReader | onereader.net | Misto |
| Manhwa | ToonBr | beta.toonbr.com | Seguro |
| Manhwa | Tia Manhwa | tiamanhwa.com | +18 |
| Anime | Anime Fire | animefire.plus | Seguro |
| Anime | Better Anime | betteranime.net | Seguro |
| Anime | Animes Digital | animesdigital.org | Seguro |
| Anime | Anitube | www.anitube.vip | Seguro |

### Como instalar as extensões

1. Abra o Umi e vá em **Configurações → Navegar**.
2. Na seção **Fontes**:
   - **Repositório de extensões de mangás** → **+** → cole:
     ```
     https://raw.githubusercontent.com/Edward41666/umi-extensoes/main/index.pb
     ```
   - **Repositório de extensões de anime** → **+** → cole:
     ```
     https://raw.githubusercontent.com/Edward41666/umi-extensoes/main/index-anime.pb
     ```
3. A loja **Umi Extensões** aparece listada. Instale as extensões desejadas.
5. Se o Umi pedir confiança na assinatura, aceite: os APKs são assinados pela chave
   `Umi Extensions` e conferem com o `signingKey` do índice.

Para ver os botões de instalar: **Navegar → Extensões** (mangá) e **Navegar → Extensões de anime**.

**Comunidade:** [Discord do Umi](https://discord.gg/Qc8yAqb5S)

> Extensões de mangá/manhwa vêm do projeto aberto
> [keiyoushi/extensions-source](https://github.com/keiyoushi/extensions-source); as de anime, do
> [aniyomiorg/aniyomi-extensions](https://github.com/aniyomiorg/aniyomi-extensions) (Apache-2.0).
> As fontes podem parar se o site mudar — a loja é recompilada pelo workflow
> **Build Umi extensions** em `umi-extensoes`.

---

## Como compilar

### Pelo GitHub Actions

- Workflow **Build Umi APK** (`.github/workflows/build-apk.yml`): gera o APK debug (arm64-v8a e
  universal) no push para `main`/tags `v*` ou por `workflow_dispatch`, e anexa à release quando a
  tag é `v*`.
- Workflow **Unit tests** (`.github/workflows/unit-tests.yml`): testes unitários.

### Localmente

Requisitos: JDK 21, Android SDK com `platforms;android-37.2` e `build-tools;36.0.0`.

```bash
./gradlew --no-daemon assembleDebug
# saída: app/build/outputs/apk/debug/
```

---

## Estrutura do projeto

- `app/` — módulo Android principal (UI Compose, player, leitor, biblioteca)
- `domain/`, `data/` — regras de negócio e repositórios
- `source-api/` — API de fontes (extensões de mangá e anime)
- `i18n/`, `i18n-aniyomi/`, `i18n-tail/` — traduções (pt-BR incluído)
- `.github/workflows/` — CI de build e testes

---

## Créditos e licenças

O **Umi é um projeto independente e não oficial**: não tem afiliação, patrocínio nem endosso do
Animetail, Aniyomi, Mihon, Tachiyomi ou de qualquer provedor de conteúdo.

Os créditos completos ficam em [CREDITS.md](./CREDITS.md), a lista de bibliotecas de terceiros e os
textos integrais das licenças em [THIRD_PARTY_LICENSES.md](./THIRD_PARTY_LICENSES.md), e as
atribuições do projeto em [NOTICE](./NOTICE).

Créditos originais preservados do upstream: [contribuidores do Animetail](https://github.com/Animetailapp/Animetail/graphs/contributors),
[do Mihon](https://github.com/mihonapp/mihon/graphs/contributors),
[do Aniyomi](https://github.com/aniyomiorg/aniyomi/graphs/contributors), além dos links originais
[aniyomi.org](https://aniyomi.org), [akiled.org](https://akiled.org),
[aniyomi-website](https://github.com/aniyomiorg/aniyomi-website) e
[aniyomi-mpv-lib](https://github.com/aniyomiorg/aniyomi-mpv-lib).

### Licença

Distribuído sob a licença Apache-2.0 — veja [LICENSE](./LICENSE). Os avisos de copyright dos
projetos originais são mantidos:

```text
Copyright © 2015 Javier Tomás
Copyright © 2024 Mihon Open Source Project
Copyright © 2024 Aniyomi Open Source Project
Copyright © 2024 The Animetail Open Source Project
```

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
