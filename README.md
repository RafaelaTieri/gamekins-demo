# gamekins-demo

Projeto auxiliar Java/Maven utilizado no TCC de integração **Gamekins + GamAPI + Ralph LRS**. Suas classes e testes pequenos permitem criar cenários controlados para geração e conclusão de desafios de teste no Jenkins. Não se trata de uma nova aplicação educacional.

A branch dos cenários é `gamapi-e2e`. Esta cópia pública contém o código e os testes finais, com um repositório Git novo, sem o histórico original nem seus artefatos gerados. As referências a commits neste README documentam etapas do repositório original e não estão disponíveis no histórico desta cópia.

## Relação com os demais componentes

- **gamekins-demo:** fornece código e testes para os cenários; os relatórios são gerados localmente.
- **Jenkins e Gamekins:** executam o build, identificam participantes e alterações, geram desafios e verificam sua conclusão.
- **GamAPI:** recebe as conclusões xAPI produzidas pela integração e aplica seu catálogo e suas regras de gamificação.
- **Ralph LRS:** persiste os statements no ambiente da integração.

A integração está no repositório complementar `gamekins-plugin`, na branch `feat/gamapi-integration`. A instalação e os contratos dos serviços devem ser consultados na documentação desse repositório, especialmente `docs/gamapi-installation.md` e `docs/gamapi-tcc-technical-report.md`.

Este projeto não contém cliente HTTP da GamAPI, configuração de acesso ao Ralph ou código de concessão de recompensas. A execução de seus testes com Maven não envia statements por conta própria.

## Pré-requisitos

Para execução local:

- JDK 17, correspondente a `maven.compiler.release=17` no `pom.xml`.
- Maven instalado e disponível no terminal. O projeto não inclui Maven Wrapper nem fixa uma versão da distribuição Maven.
- Acesso aos repositórios de dependências Maven, ou dependências já disponíveis no cache local.
- Git, para obter o projeto.

Para os cenários de integração, também são necessários Jenkins com o fork integrado do Gamekins instalado, Git e Maven disponíveis ao agente de build, além de GamAPI e Ralph provisionados e configurados conforme a documentação da integração. Esses serviços não são instalados por este repositório.

## Estrutura

```text
.
├── README.md
├── pom.xml
├── .gitignore
├── src/main/java/br/edu/tcc/
│   ├── App.java
│   ├── BranchE2ETarget.java
│   ├── CoverageTarget.java
│   └── MutationE2ETarget.java
├── src/test/java/br/edu/tcc/
│   ├── AppTest.java
│   ├── BranchE2ETargetTest.java
│   ├── CoverageTargetTest.java
│   └── MutationE2ETargetTest.java
└── target/                         # Saída gerada localmente e ignorada pelo Git
```

| Arquivo de produção | Papel no cenário |
| --- | --- |
| `App.java` | Método `main`, soma de inteiros e construtor exercitados por testes. |
| `CoverageTarget.java` | Classificação de números positivos, negativos e zero, além de instanciação da classe. |
| `BranchE2ETarget.java` | Condição simples com caminhos positivo e não positivo para alterações controladas de cobertura de branches. |
| `MutationE2ETarget.java` | Método `increment`, que retorna o argumento acrescido de um; alvo do cenário de mutação. |

Os quatro arquivos de teste correspondem a essas classes. Os arquivos `.mvn/jvm.config` e `.mvn/maven.config` do original estavam vazios e foram omitidos desta cópia.

## Compilação, testes e cobertura

Execute os comandos na raiz do projeto:

```sh
mvn compile
mvn test
mvn verify
```

- `compile` compila as classes de produção.
- `test` compila e executa os testes JUnit e coleta os dados de cobertura pelo agente JaCoCo.
- `verify` percorre também as fases de testes e empacotamento e gera o relatório JaCoCo, vinculado a essa fase no POM.

Para reconstruir a saída a partir de uma pasta `target/` limpa:

```sh
mvn clean verify
```

O objetivo `clean` remove a saída anterior em `target/`, que é ignorada pelo Git nesta cópia pública. Relatórios ou evidências locais que precisem ser conservados devem ser preservados antes de uma limpeza.

Para executar somente uma classe de teste:

```sh
mvn -Dtest=BranchE2ETargetTest test
```

Uma execução filtrada não substitui a suíte completa e pode produzir dados de cobertura parciais.

As principais saídas são:

| Caminho | Conteúdo |
| --- | --- |
| `target/classes/` e `target/test-classes/` | Classes compiladas. |
| `target/surefire-reports/` | Resultados dos testes, incluindo arquivos `TEST-*.xml`. |
| `target/jacoco.exec` | Dados de execução do agente JaCoCo. |
| `target/site/jacoco/index.html` | Relatório de cobertura navegável, gerado em `verify`. |
| `target/site/jacoco/jacoco.csv` e `jacoco.xml` | Relatórios de cobertura em formatos estruturados. |
| `target/gamekins-demo-1.0-SNAPSHOT.jar` | Artefato do projeto gerado no empacotamento. |

Esses caminhos descrevem as saídas da configuração; não constituem uma afirmação de que um novo build foi executado para esta documentação.

## JUnit 5, JaCoCo e PIT

**JUnit 5:** o POM importa o BOM `5.11.0` e declara `junit-jupiter-api`, `junit-jupiter-params` e `junit-jupiter-engine` no escopo de teste. Os testes atuais usam `@Test` e asserções do Jupiter. O Maven Surefire está fixado em `3.3.0` no `pluginManagement`.

**JaCoCo:** o plugin `jacoco-maven-plugin` está na versão `0.8.13`. A execução `prepare-agent` instrumenta a execução dos testes e a execução `generate-report` chama `report` na fase `verify`. O POM não configura uma regra de cobertura mínima com o objetivo `check`.

**PIT:** o cenário de Mutation Challenge usa a comparação entre um mutante sobrevivente e sua eliminação após fortalecer o teste. Em `1401bc4`, foi preparada a base do cenário; em `1c201e8`, o teste passou a verificar o resultado exato de `increment(3)`.

O **POM principal não declara `pitest-maven` nem o adaptador JUnit 5 do PIT**. Portanto, `mvn test` e `mvn verify` não executam análise de mutação automaticamente, e este README não apresenta `mvn pitest:mutationCoverage` como um comando pronto para a raiz deste checkout.

A validação no ambiente original utilizou uma cópia isolada com configuração adicional de PIT `1.9.10`, adaptador `pitest-junit5-plugin` `1.1.0`, saída XML e seleção de `br.edu.tcc.MutationE2ETarget*`. Essa cópia isolada e seus relatórios pertencem ao ambiente original e não são distribuídos neste repositório. A execução de Mutation Challenge no Jenkins depende da preparação e do executor PIT do Gamekins; seus requisitos estão documentados no repositório do plugin. A configuração do cenário não deve ser inferida apenas do POM deste projeto.

## Configuração de um job no Jenkins

O cenário E2E documentado na integração utilizou um job **Freestyle**. Este repositório não inclui `Jenkinsfile` nem exportação da configuração do job. Para configurar um novo job:

1. Instale o fork do Gamekins com a integração GamAPI e configure JDK 17, Git e Maven no ambiente de execução.
2. Crie um job Freestyle. Em **Source Code Management**, selecione Git, informe a URL do repositório publicado e selecione a branch `gamapi-e2e` (por exemplo, `*/gamapi-e2e` no seletor de branch do Git). Cadastre credenciais de acesso no Jenkins se o repositório exigir autenticação.
3. Adicione uma etapa de execução de Maven. Com o `pom.xml` na raiz, utilize os objetivos `clean verify`. Essa configuração executa a suíte e gera os relatórios JaCoCo esperados pelo Gamekins.
4. Para visualizar resultados no Jenkins, configure a publicação de resultados JUnit com o padrão `target/surefire-reports/TEST-*.xml`.
5. Na seção **Gamekins**, habilite **Activate Gamekins** e **Show Challenges**. Cadastre o participante em **Choose User**, por equipe ou participação individual, e confira os limites e opções de geração aplicáveis aos cenários.
6. Em **Post-build Actions**, adicione o publisher Gamekins com os campos abaixo, conforme a convenção do plugin:

   | Campo | Valor |
   | --- | --- |
   | Root folder of JaCoCo results | `**/target/site/jacoco/` |
   | Path to jacoco.csv | `**/target/site/jacoco/jacoco.csv` |

7. Na seção **Gamekins - GamAPI**, configure a URL base da GamAPI, **Application IRI**, **Project IRI** e as IRIs dos sete tipos de Challenge cadastrados no catálogo. Para o ranking, configure também **GamAPI project ID**. Habilite a integração após preparar o catálogo e o participante, conforme o guia do plugin.
8. Confira a identidade do participante no Jenkins e seu reconhecimento como autor dos commits pelo Gamekins. O perfil usa **Git Names** para o reconhecimento Git; a identidade xAPI depende do e-mail configurado no Jenkins. Utilize identidades apropriadas ao ambiente de teste e mantenha esses dados fora do repositório.

URLs, identificadores do catálogo, participantes e credenciais devem ser definidos no ambiente. Não há valores universais que possam ser copiados deste README. A criação desse job e sua execução são operações separadas da execução local dos testes.

## Tipos de Challenge contemplados

O escopo da validação E2E do TCC compreende os sete tipos abaixo. O histórico do repositório original registra etapas de preparação e resolução; o registro completo de conclusão depende do ambiente Jenkins/Gamekins e dos serviços da integração.

| Tipo | Papel do projeto auxiliar |
| --- | --- |
| Method Coverage | Introduzir e depois exercitar métodos antes não cobertos; há uma etapa de aumento de cobertura no commit `83bf93f`. |
| Line Coverage | Exercitar linhas antes não executadas, como caminhos de classificação de números. A conclusão é verificada pelo Gamekins a partir dos relatórios. |
| Branch Coverage | Exercitar alternativas condicionais; o histórico contém a preparação `0dc900f` e a etapa de conclusão `4500e01`. |
| Class Coverage | Aumentar a cobertura de uma classe, incluindo sua instanciação; etapa registrada em `61b5262`. |
| Test Challenge | Adicionar testes ao projeto; etapa registrada em `49f11a8`. |
| Build Challenge | Fornecer o projeto e seus builds ao desafio acompanhado pelo Gamekins. O checkout não contém um comprovante autônomo de conclusão desse tipo. |
| Mutation Challenge | Preparar um mutante sobrevivente (`1401bc4`) e fortalecer a asserção para eliminá-lo (`1c201e8`). |

Essa tabela descreve os cenários utilizados; não declara que um clone novo recriará desafios ou comprovará sozinho as sete conclusões.

## Execução local e conclusão pelo Gamekins

Executar Maven localmente verifica o código e produz resultados de testes e cobertura. Esses resultados, isoladamente, não criam um desafio associado a um participante, não registram sua conclusão no Gamekins e não comprovam recebimento pela GamAPI ou persistência no Ralph.

No fluxo integrado, o Gamekins precisa ter gerado um desafio válido para o participante e avaliar uma alteração ou sequência de builds que satisfaça seus critérios. Após reconhecer a conclusão, a integração captura e publica o evento para os serviços configurados. A aprovação de testes, a conclusão do desafio e o processamento do evento são etapas distintas.

## Limitações de reprodução dos cenários E2E

- O checkout atual já contém os testes acrescentados durante a validação. Executá-los novamente não recria automaticamente uma oportunidade de aumento de cobertura ou de eliminação de um mutante sobrevivente.
- Alguns cenários dependem da comparação entre commits e builds, da identificação do autor, dos desafios ativos e do estado persistido pelo Gamekins. Esta cópia pública não inclui o histórico original nem o estado do Jenkins.
- Não são distribuídos a configuração do job, usuários, desafios persistidos, catálogo da GamAPI, banco de dados ou conteúdo do Ralph LRS. Esses elementos precisam ser preparados em um ambiente de teste separado.
- A geração e a conclusão dependem das opções e dos limites configurados no Gamekins, além da elegibilidade do código. Um build bem-sucedido não garante a criação de cada tipo de desafio.
- O cenário de PIT depende de configuração adicional e das versões utilizadas pelo executor. Sua base isolada local não faz parte da configuração Maven principal.
- Os relatórios do ambiente original não são distribuídos. Gere novos relatórios localmente para verificar o código desta cópia.
- Reproduzir o E2E exige validar separadamente a conclusão no Gamekins e o processamento na GamAPI/Ralph. Uma execução local bem-sucedida não comprova todo o fluxo.

## Artefatos gerados e publicação

Código de produção, testes, `pom.xml`, `.gitignore` e esta documentação compõem a cópia pública. Classes compiladas, JARs, dados JaCoCo, relatórios Surefire/PIT, logs e cópias isoladas de validação são saídas geradas.

Esta cópia foi preparada apenas com os fontes, testes, POM e documentação revisados, sem copiar `.git/` ou `target/` do original. O novo repositório Git é independente e a regra `target/` no `.gitignore` mantém as saídas de build fora do versionamento.

Relatórios XML e listas do compilador podem expor caminhos absolutos e propriedades da máquina. Logs e evidências de validação também precisam de revisão de privacidade antes de qualquer divulgação. O histórico e os artefatos gerados do repositório original não fazem parte desta cópia pública.
