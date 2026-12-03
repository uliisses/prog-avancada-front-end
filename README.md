# programacao-avancada-front-end-t10

Repositório da disciplina Programação Avançada Front-end (Turma 10)

## Atualizando o repositório local

O código produzido em sala de aula, e compartilhado neste repositório, pode ser atualizado no repositório local com o comando:

```console
git pull
```

No entanto, se foram feitas alterações no repositório local, o comando acima pode gerar conflitos. Para evitar lidar com isso, é possível forçar uma atualização com o repositório remoto por meio dos comandos:

```console
git fetch origin
git reset --hard origin/main
```

O primeiro comando recebe as atualizações mais recentes do repositório remoto, e o segundo descarta todas as alterações locais e atualiza com o histórico mais recente do repositório remoto (branch main).

## Ambiente de Desenvolvimento

> [!WARNING]
> A preparação adequada do ambiente de desenvolvimento é fundamental para o bom andamento das atividades da disciplina. Dedique atenção a esse passo e certifique-se de que o ambiente está corretamente configurado.

- [Preparação do Ambiente de Desenvolvimento Back-end](https://github.com/webacademyufac/tutoriais/blob/main/ambiente-desenvolvimento-backend.md)
- [Preparação do Ambiente de Desenvolvimento Front-end](https://github.com/webacademyufac/tutoriais/blob/main/ambiente-desenvolvimento-frontend.md)

- **Arquivo `.env`**
  - As credenciais de acesso ao banco de dados e outros valores sensíveis do back-end são lidos do arquivo `.env`, na raiz do projeto `sgcmapi`, que não é versionado.
  - Para criá-lo, copie o arquivo `.env.example` para `.env` e preencha os valores de acordo com o seu ambiente.

## Dependências do projeto

As dependências do projeto front-end não são compartilhadas no repositório. Para instalá-las, acesse a pasta `sgcmapp` no prompt de comandos e digite:

```console
npm install
```

## Material de Apoio

### Sites de referência

- Angular Docs: <https://v21.angular.dev/overview>
- Using Angular in Visual Studio Code: <https://code.visualstudio.com/docs/nodejs/angular-tutorial>
- TypeScript Documentation: <https://www.typescriptlang.org/docs/>
- MDN Web Docs - Aprendendo desenvolvimento web: <https://developer.mozilla.org/pt-BR/docs/Learn>
- Bootstrap: <https://getbootstrap.com/docs/5.3/getting-started/introduction/>
- Sass Documentation: <https://sass-lang.com/documentation/>
- Engenharia de Software Moderna: <https://engsoftmoderna.info/>
- WCAG 2.2: <https://www.w3c.br/traducoes/wcag/wcag22-pt-BR>
- Testing Web Pages with NVDA: <https://www.unimelb.edu.au/accessibility/tools/testing-web-pages-with-nvda>
- NVDA Keyboard Shortcuts: <https://dequeuniversity.com/screenreaders/nvda-keyboard-shortcuts>

### SGCM - Sistema de Gerenciamento de Clínica Médica

A demonstração de uso das ferramentas e tecnologias abordadas na capacitação é baseada em um projeto de exemplo, o SGCM. A documentação do projeto está disponível [em outro repositório](https://github.com/webacademyufac/sgcmdocs):

- [Principais funcionalidades](https://github.com/webacademyufac/sgcmdocs#principais-funcionalides)
- [Histórias de usuário](https://github.com/webacademyufac/sgcmdocs#histórias-de-usuário)
- [Fluxo de Atendimento](https://github.com/webacademyufac/sgcmdocs#fluxo-de-atendimento)
- [Diagrama de Classes](https://github.com/webacademyufac/sgcmdocs#diagrama-de-classes)
- [Diagrama Entidade Relacionamento](https://github.com/webacademyufac/sgcmdocs#diagrama-entidade-relacionamento)

### Conteúdo da Disciplina

O [texto de referência](./docs/README.md) reúne os fundamentos teóricos e exemplos práticos da disciplina, abordando o uso de pré-processadores CSS e frameworks CSS, a acessibilidade na web, os formulários reativos e a validação de dados, e a autenticação e o controle de acesso no front-end, com base na evolução do front-end do SGCM.

> [!NOTE]
> Encontrou algum erro ou tem uma sugestão de melhoria no texto de referência? Abra uma [issue](../../issues) ou envie um [pull request](../../pulls).

## Atividades práticas

> [!NOTE]
>
> - As atividades serão realizadas com o GitHub e podem ser acessadas pelos links nas descrições das atividades.
> - No primeiro acesso, _**cada aluno se identifica pela própria conta do GitHub**_ (autorização via GitHub), sendo necessário já ser **membro da organização** `webacademyufac`.
> - O repositório da atividade prática será criado automaticamente para cada aluno ou grupo (compartilhado entre os membros).
> - O aluno deverá clonar o repositório para seu computador, fazer as modificações necessárias e subir o repositório para o GitHub (`git push`).
> - Não é necessário nenhuma outra ação para submeter a atividade.
> - Nas atividades em grupo, os **grupos são definidos previamente no GitHub**. Quando o primeiro integrante acessar a atividade, o repositório do grupo será criado, e os demais passarão a ter acesso automaticamente, sendo redirecionados para o repositório do grupo ao acessar a atividade. Não é preciso criar nem ingressar em grupo manualmente.

<!-- -->

> [!IMPORTANT]
> _**Todos os membros dos grupos devem participar das atividades**_, registrando esta participação por meio da identificação dos commits com seus respectivos usuários no GitHub.

<!-- -->

> [!CAUTION]
> Para atividades avaliadas automaticamente, **não modifique ou exclua** os arquivos responsáveis pela avaliação. Dependendo do escopo da atividade, isso pode incluir arquivos localizados nos diretórios `src/test/java` e `.github/workflows`, bem como arquivos com extensão `*.spec.ts`, ou quaisquer outros destinados exclusivamente à automação da avaliação.

1. [INDIVIDUAL] Reescrever as regras CSS no arquivo `sgcmapp/src/assets/css/estilo.scss`, utilizando recursos do SASS/SCSS.

    - Copie o conteúdo do arquivo `estilo.scss` criado na aula.
    - Adicione novos recursos do SASS/SCSS, como variáveis, aninhamento, mixins, etc.
    - Link da atividade: <https://classroom.srv750236.hstgr.cloud/aceitar?atividade=avanf-t10-scss>
    - Entrega: 03/12/2026 - 18:00h
