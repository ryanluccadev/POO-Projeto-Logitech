# LogiTech

Sistema de simulação logística desenvolvido em Java para a disciplina de Programação Orientada a Objetos do curso de Tecnologia em Sistemas para Internet do IFSP.

**Integrantes:** Pedro Aragoni, Mateus Calixto e Ryan Lucca  
**Entrega:** Etapa 2 — Implementação, testes e documentação

## Sobre o projeto

O LogiTech simula o envio de encomendas pelos modais **rodoviário, aéreo e aquaviário**. Para cada encomenda válida, o sistema calcula o **frete**, o **tempo estimado de entrega** e a **emissão de CO₂** de acordo com o modal e o perfil de precificação escolhido: **econômico, rápido ou ecológico**.

O programa recebe várias encomendas em um único lote. Se uma linha tiver dados inválidos, ele registra o motivo da rejeição, segue para a próxima linha e, ao final, gera um relatório consolidado.

O projeto também possui um núcleo de rastreamento que permite atualizar o status e a posição das entregas, trocar o perfil ativo, simular outro perfil e avisar os interessados cadastrados.

## Como o sistema funciona

| Etapa | O que acontece |
| --- | --- |
| **1. Leitura** | O programa recebe uma encomenda por linha pela entrada padrão. |
| **2. Validação** | Confere os campos, os códigos de modal e perfil, a rota, o peso, a distância e a capacidade do modal. |
| **3. Cálculo** | Calcula os valores base, aplica a sobretaxa quando cabível e usa as regras do perfil escolhido. |
| **4. Resultado** | Imprime a situação de cada encomenda e consolida o custo total, o tempo médio, o CO₂ total e as contagens do lote. |

### Decisões de projeto

- **Strategy** — cada perfil define suas próprias regras de frete, tempo e CO₂. O transporte pode trocar o perfil ativo durante a execução.
- **Observer** — mudanças de status ou posição geram eventos. A central de controle registra as mudanças, o cliente recebe avisos de status e a auditoria ambiental soma o CO₂ quando a encomenda é entregue.
- **Fábrica simples** — o interpretador de entrada concentra a conversão dos códigos de texto nas classes de modal e perfil.

## Como executar no Windows

Use o **JDK 21** com `java` e `javac` disponíveis no `PATH`. Abra o PowerShell na pasta que contém `src` e compile o projeto:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```

Execute com o arquivo de exemplo:

```powershell
cmd /c "java -cp out logitech.Main < entrada_exemplo.txt"
```

Cada linha do arquivo segue a ordem:

```text
ID;MODAL;PESO_KG;DISTANCIA_KM;ORIGEM;DESTINO;PERFIL
```

O exemplo incluído gera esta saída:

```text
VALIDA;1;1445,00;23,33;31,00
REJEITADA;2;peso invalido
REJEITADA;LINHA4;formato invalido
VALIDA;3;2425,50;136,40;67,20
RELATORIO;3870,50;79,87;98,20;2;2
```

Para processar outro lote, troque `entrada_exemplo.txt` pelo nome do arquivo. Os comandos para Linux e macOS estão no [COMO_EXECUTAR.md](COMO_EXECUTAR.md).

## Como rodar os testes

Depois de compilar, execute os comandos abaixo na mesma pasta:

```powershell
javac -cp out -d out test/logitech/TestesLogiTech.java
java -cp out logitech.TestesLogiTech
```

Resultado esperado:

```text
624 verificacoes OK, 0 falhas
```

A suíte cobre os exemplos do enunciado, os cálculos de frete, tempo e CO₂, as regras de validação, a troca de perfil e as notificações.

## Estrutura e documentação

| Arquivo ou pasta | Conteúdo |
| --- | --- |
| `src/logitech/` | Código-fonte Java. A classe principal é `logitech.Main`. |
| `test/` | Testes automatizados e arquivos com as saídas esperadas. |
| [entrada_exemplo.txt](entrada_exemplo.txt) | Lote de exemplo com encomendas válidas e rejeitadas. |
| [COMO_EXECUTAR.md](COMO_EXECUTAR.md) | Instruções completas de compilação, execução e testes. |
| [Documento de Projeto revisado](Documento_Projeto_LogiTech_Etapa_2.pdf) | Diagramas UML, classes, fluxos e mudanças da Etapa 2. |
| [Relatório de Uso de IA](Relatorio_Uso_de_IA.pdf) | Prompts, erros identificados, correções e decisões de projeto. |