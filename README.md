# Umi

Leitor de mangá e player de anime no mesmo app Android — fork open-source do
[Animetail](https://github.com/Animetailapp/Animetail), que por sua vez é baseado no
[Mihon](https://github.com/mihonapp/mihon) / Tachiyomi e no [Aniyomi](https://github.com/aniyomiorg/aniyomi).

- `applicationId`: `app.umi.reader`
- Versão: `0.1.0`
- APK de desenvolvimento: gerado pelo GitHub Actions (workflow **Build Umi APK**) e publicado em
  Artifacts e Releases.

## Recursos

- Leitura de mangá no estilo Mihon, com fontes via extensões
- Player de anime com MPV, AniSkip, pular abertura/ending (automático e manual), contagem regressiva
  cancelável para o próximo episódio, segurar para acelerar
- Heatmap local de reprodução (100 bandas) na barra de progresso, gravado no banco do próprio
  aparelho — sem servidor
- Home com continuar assistindo, lançamentos e favoritos
- Tela **Configurações → Sobre → Créditos e Licenças** com os projetos originais, autores,
  licenças e links

## Extensões de conteúdo

O Umi não hospeda conteúdo. Para ler mangá, assistir anime ou ler manhwa, adicione extensões de fontes:

- Repositório de extensões: https://github.com/Edward41666/umi-extensoes
- URL para adicionar no app:
  ```
  https://raw.githubusercontent.com/Edward41666/umi-extensoes/main/sources/extension-sources.json
  ```

Extensões disponíveis:
- **Mangá PT** — mangá em português
- **Anime PT** — anime em português
- **Manhwa PT** — manhwa (quadrinhos coreanos) em português

Como instalar:
1. Abra o Umi no celular
2. Vá em **Configurações → Fontes**
3. Toque em `+` para adicionar nova fonte
4. Toque em **Adicionar repositório de fontes**
5. Insira a URL acima
6. Ative o repositório e baixe as extensões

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
