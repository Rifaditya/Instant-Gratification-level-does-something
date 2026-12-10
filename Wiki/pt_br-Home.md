# Level Does Something — Portal Oficial de Documentação

🌐 **Languages**: [[🇺🇸 English|Home]] | [[🇨🇳 简体中文|zh_cn-Home]] | [[🇭🇰 繁體中文|zh_tw-Home]] | [[🇷🇺 Русский|ru_ru-Home]] | [[🇪🇸 Español|es_es-Home]] | [[🇩🇪 Deutsch|de_de-Home]] | [[🇫🇷 Français|fr_fr-Home]] | [[🇧🇷 Português|pt_br-Home]] | [[🇯🇵 日本語|ja_jp-Home]] | [[🇮🇩 Bahasa Indonesia|id_id-Home]] | [[🇰🇷 한국어|ko_kr-Home]]

> 📌 **Repository Source Disclaimer**: The documentation in this Wiki reflects the **current source code state in the repository**, which may include recent unreleased commits or developmental features ahead of public release builds on CurseForge and Modrinth.

---

## 🧭 Seletor de Versões do Minecraft

Escolha a versão desejada do Minecraft para visualizar as mecânicas, fórmulas matemáticas e configurações correspondentes:

| Versão Minecraft | Canal | Arquivo compilado | Acesso Rápido |
| :--- | :--- | :--- | :--- |
| **Minecraft 26.2** | Modern Standard | `level-does-something-1.0.5+26.2.jar` | [[👉 Entrar na Wiki do MC 26.2|pt_br-26.2-Home]] |
| **Minecraft 26.3** | Modern Lead | `level-does-something-1.0.5+26.3.jar` | [[👉 Entrar na Wiki do MC 26.3|pt_br-26.3-Home]] |

Para conferir requisitos de Fabric Loader, Java e DasikLibrary, consulte a [[Matriz de Compatibilidade de Versões|pt_br-Version-Compatibility]].

---

## ⚡ Filosofia e Principais Mecânicas

**Level Does Something** baseia-se na filosofia **Instant Gratification (Gratificação Instantânea)**:  
> *“Respeite o tempo do jogador, não as regras antiquadas do jogo.”*

No Minecraft vanilla, juntar níveis de experiência além do nível 30 quase não oferece utilidade prática além de servir como moeda de consumo que se perde na morte. Este mod transforma seus níveis acumulados em uma verdadeira progressão de poder passivo!

### 1. Escalonamento Dinâmico de Atributos
Manter seus níveis de experiência concede melhorias passivas a 5 atributos:
* **Velocidade de Quebra de Blocos** (`minecraft:block_break_speed`): Minere mais rápido (+1.0% por unidade).
* **Dano de Ataque** (`minecraft:attack_damage`): Aumenta a potência dos seus ataques (+0.5% por unidade).
* **Velocidade de Movimento** (`minecraft:movement_speed`): Ande e corra com maior agilidade (+0.2% por unidade).
* **Sorte** (`minecraft:luck`): Maiores chances de tesouros raros na pesca e baús (+1.0% por unidade).
* **Vida Máxima** (`minecraft:max_health`): Corações extras (+1.0% por unidade) com **cura imediata da diferença**, preenchendo os novos corações instantaneamente.

### 2. Aura Visual e Resposta Sonora
* **Aura Celestial de XP (Nível 30+)**: Vórtice em espiral de estrelas esmeralda (`minecraft:happy_villager`) e faíscas douradas (`minecraft:trial_spawner_detection`).
* **Afinação de Som de XP**: Coletar orbes de experiência toca sons progressivamente mais agudos (até 2.0x).
* **Sino de Ascensão**: Alcançar os níveis 30, 60 e 100 toca um sino triunfal (`minecraft:ui.toast.challenge_complete`).

---

## 📚 Navegação Rápida
* [[⚙️ Matriz de Compatibilidade de Versões|pt_br-Version-Compatibility]]
* [[❓ Solução de Problemas e FAQ|pt_br-Troubleshooting-and-FAQ]]
* [[🛠️ Guia de Configuração e Compilação Gradle|pt_br-Developer-Setup-and-Building]]
* [[26.2 Escalonamento de XP e Curvas Matemáticas|26.2-Experience-Scaling-and-Mathematical-Curves]]
* [[26.3 Escalonamento de XP e Curvas Matemáticas|26.3-Experience-Scaling-and-Mathematical-Curves]]

---

## ⚖️ Licença e Autoria
* **Desenvolvedor**: **Dasik (Rifaditya)**
* **Licença**: [Dasik Source-on-Request License (DSRL v1.0)](https://rifaditya.github.io/DSRL/license.html)
* **Código Fonte**: [Repositório GitHub](https://github.com/Rifaditya/Instant-Gratification-level-does-something)
