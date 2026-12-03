# Programação Avançada Front-end

Este texto reúne o conteúdo da disciplina Programação Avançada Front-end. Aborda técnicas avançadas de estilização com pré-processadores CSS e frameworks CSS, resolução de problemas de acessibilidade, validação de dados com formulários reativos, e mecanismos de autenticação e controle de acesso no front-end.

## CSS e Acessibilidade

À medida que aplicações front-end crescem em complexidade, manter o CSS organizado e escalável se torna um desafio. Pré-processadores como o Sass ajudam a estruturar melhor o código de estilos, enquanto frameworks CSS fornecem componentes prontos que aceleram o desenvolvimento. Ao mesmo tempo, garantir que a interface seja utilizável pelo maior número possível de pessoas, independentemente de suas limitações, é uma responsabilidade que vai além da aparência visual. Esta seção aborda ferramentas e práticas para estilização avançada e acessibilidade na web.

### Pré-processadores CSS

Pré-processadores CSS estendem a funcionalidade padrão do CSS com recursos adicionais como variáveis, mixins (blocos de código reutilizáveis), funções, herança e aninhamento de regras. O código escrito em um pré-processador precisa ser compilado para gerar o CSS suportado pelo navegador. Essa etapa de compilação permite que o desenvolvedor trabalhe com uma linguagem mais expressiva e organizada, enquanto o resultado final continua sendo CSS puro e compatível com qualquer navegador.

Pré-processadores resolvem certas limitações do CSS, que foi projetado para ser simples e declarativo. No entanto, atualizações mais recentes do CSS já incorporam recursos inspirados nos pré-processadores, como o suporte nativo a variáveis (Custom Properties) e aninhamento (CSS Nesting). Mesmo assim, pré-processadores continuam relevantes por oferecerem outros funcionalidades que o CSS nativo ainda não possui.

Exemplos de pré-processadores:

- **Sass/SCSS**: <https://sass-lang.com>
- **Less**: <https://lesscss.org>

O Sass (Syntactically Awesome Stylesheets) é o pré-processador CSS mais popular entre os dois. Possui duas sintaxes:

| Sintaxe | Extensão | Características |
| --- | --- | --- |
| **Sass** (indentada) | `.sass` | Usa indentação para definir blocos, sem ponto e vírgula nem chaves |
| **SCSS** | `.scss` | Mais próxima do CSS convencional (todo CSS válido é SCSS válido) |

Muitos desenvolvedores acabam optando pelo SCSS por ser mais familiar e compatível com o CSS existente, enquanto ainda oferece os recursos avançados do Sass. Além disso, uma vez que suporta todo CSS válido, é possível migrar gradualmente um projeto existente para SCSS sem precisar reescrever todo o código de uma vez.

**Exemplo de compilação SCSS → CSS:**

```scss
// SCSS
@use "sass:color";

$cor: darkred;
.button {
  background-color: $cor;
  &:hover {
    background-color: color.adjust($cor, $lightness: 20%);
  }
}
```

```css
/* CSS gerado */
.button {
  background-color: darkred;
}
.button:hover {
  background-color: #f10000;
}
```

> [!TIP]
> É possível experimentar Sass/SCSS interativamente em <https://sass-lang.com/playground>

#### Migrando para SCSS no Angular

O Angular possui suporte nativo a SCSS, sem necessidade de pacotes adicionais. Para migrar um projeto existente de CSS para SCSS:

1. Renomear os arquivos `.css` para `.scss` no diretório `src/`.
2. Alterar o parâmetro `styleUrl` nos componentes.
3. Renomear todas as referências ao arquivo `styles.css` para `styles.scss` no `angular.json`.
4. Configurar o Angular para gerar novos componentes com SCSS por padrão:

```json
// angular.json → projects → sgcmapp → schematics
"schematics": {
  "@schematics/angular:component": {
    "style": "scss"
  }
}
```

Alternativamente, o pacote `schematics-scss-migrate` automatiza essa migração.

```bash
ng add schematics-scss-migrate
```

Serão solicitados o formato de origem dos estilos (no caso, `css`), o formato de destino (`scss`) e qual projeto do workspace deve ser migrado (`sgcmapp`).

```text
Which stylesheet format are you migrating from? css
Which stylesheet format are you migrating to? scss
Which project do you want to migrate? sgcmapp
```

#### Variáveis

Variáveis permitem armazenar valores reutilizáveis (cores, tamanhos, fontes) em um único lugar, facilitando a manutenção:

```scss
$cor-botao: #2B5987;
$cor-botao-excluir: #dc2626;
$cor-botao-confirmacao: #ca8a04;

a.botao {
  background-color: $cor-botao;
}

a.botao.excluir {
  background-color: $cor-botao-excluir;
}
```

No CSS nativo, variáveis são declaradas na pseudoclasse `:root` com a sintaxe `--nome-variavel` e acessadas com `var()`. A vantagem das variáveis CSS nativas é que podem ser alteradas dinamicamente via JavaScript. A vantagem das variáveis Sass é que são resolvidas em tempo de compilação, sem custo em tempo de execução.

> [!NOTE]
> Variáveis Sass são substituídas pelos seus valores durante a compilação, então não há custo de processamento durante a execução no navegador. Variáveis CSS nativas existem no navegador e podem ser alteradas a qualquer momento com JavaScript, mas isso exige recursos extras do navegador. Em páginas muito complexas, isso pode afetar o desempenho. Na prática, Sass acaba sendo uma melhor opção para valores estáticos, e CSS nativo para variáveis que precisam mudar em tempo real, mesmo que isso afete o desempenho. Referência: <https://www.alwaystwisted.com/articles/css-vs-sass>

#### Aninhamento (Nesting)

O aninhamento permite agrupar seletores relacionados hierarquicamente, tornando o código mais legível e organizado:

```scss
nav {
  ul {
    list-style: none;
    padding: 0;

    li {
      display: inline-block;

      a {
        text-decoration: none;
        color: white;

        &:hover {
          text-decoration: underline;
        }
      }
    }
  }
}
```

O caractere `&` representa o seletor pai. No exemplo acima, `&:hover` é compilado para `nav ul li a:hover`.

#### Mixins

Mixins são blocos de código reutilizáveis que podem receber parâmetros, funcionando como "funções" para gerar CSS:

```scss
@use "sass:color";

@mixin corBotao($cor) {
  background-color: $cor;
  &:hover {
    background-color: color.adjust($cor, $blackness: 20%);
  }
}

a.botao, input[type="button"], input[type="submit"] {
  @include corBotao($cor-botao);
}

a.botao.excluir, a.botao.cancelar {
  @include corBotao($cor-botao-excluir);
}

a.botao.confirmacao {
  @include corBotao($cor-botao-confirmacao);
}
```

O `@use "sass:color"` importa o módulo de cores do Sass, e `color.adjust()` permite manipular propriedades da cor (como escurecê-la no hover).

#### Placeholders e @extend

Placeholders (`%nome`) definem estilos que só são incluídos no CSS final quando referenciados com `@extend`. Diferente de mixins, não geram código duplicado. O seletor que usa `@extend` é adicionado ao grupo de seletores do placeholder:

```scss
%shared-span {
  display: block;
  margin-bottom: 0.5em;
}

footer span {
  @extend %shared-span;
}

div#usuarioInfo span {
  @extend %shared-span;
}
```

O CSS compilado agrupa os seletores:

```css
footer span, div#usuarioInfo span {
  display: block;
  margin-bottom: 0.5em;
}
```

### Frameworks CSS

Frameworks CSS são ferramentas que oferecem conjuntos de regras de estilização pré-definidas, além de componentes como tabelas, layouts, botões e formulários prontos para uso, acelerando o desenvolvimento e garantindo consistência visual.

As regras pré-definidas cobrem aspectos fundamentais como tipografia, espaçamento, cores e responsividade. Sem um framework, o desenvolvedor precisa criar essas regras, lidando com diferenças de renderização entre navegadores e tamanhos de tela. Com um framework, essas decisões já estão tomadas e testadas, reduzindo o esforço inicial.

Os componentes reutilizáveis (botões, modais, formulários, cards, navegação, etc.) permitem montar interfaces completas combinando este componentes já prontos. Isso evita ter que criar compoentes que são comuns em muitos projetos, economizando tempo e esforço.

Neste sentido, a consistência visual é uma consequência direta do uso de frameworks CSS, pois todos os elementos seguem o mesmo conjunto de regras e estilos predefinidos. Isso é especialmente importante em projetos grandes ou com múltiplos desenvolvedores, onde manter uma aparência uniforme pode ser um desafio.

Exemplos:

- **Materialize**: Baseado no Material Design do Google. (<https://materializecss.com>)
- **Tailwind CSS**: Oferece muitos recursos de customização e controle granular. (<https://tailwindcss.com>)
- **Primer**: Design system do GitHub, usado para construir a interface da própria plataforma. (<https://primer.style>)
- **PrimeFaces / PrimeNG**: Se destaca por seus componentes de UI. O PrimeNG é a versão específica para Angular. (<https://primeng.org>)
- **Bootstrap**: Um dos mais populares, com foco em layout e componentes. (<https://getbootstrap.com>)

> [!NOTE]
> Alguns dos exemplos acima são classificados como *design systems*, que vão além de um framework CSS. Um design system inclui, além dos estilos e componentes, diretrizes de uso, princípios de design e outras padronizações (cores, tipografia, espaçamento). A fronteira entre os dois conceitos nem sempre é clara, já que muitos frameworks CSS evoluíram para se tornar design systems completos.

#### Bootstrap

Bootstrap é um framework de código aberto, originalmente desenvolvido pelo Twitter, para criação rápida de sites responsivos com estilos e componentes predefinidos. Suas principais características incluem uma biblioteca de componentes e suporte a customização com CSS e SASS.

Inclui um sistema de grid responsivo, uma extensa biblioteca de componentes prontos (botões, modais, formulários, cards, navegação, paginação, tooltips, entre outros) e classes utilitárias para espaçamento, cores e posicionamento.

Pode ser instalado via npm, CDN ou fazendo download e inserindo diretamente como conteúdo estático no projeto.

> [!TIP]
> Referência: <https://getbootstrap.com/docs/5.3/getting-started/introduction/>

#### Bootstrap no Angular

O Bootstrap pode ser utilizado no Angular de duas formas. A primeira é instalar apenas os estilos CSS via npm e registrá-los no `angular.json`:

```bash
npm install bootstrap
```

```json
"styles": [ "node_modules/bootstrap/dist/css/bootstrap.min.css" ]
```

Essa abordagem fornece apenas os estilos. Para componentes interativos (modais, tooltips, dropdowns), seria necessário incluir também o JavaScript do Bootstrap e inicializá-los manualmente.

A alternativa é o **[ng-bootstrap](https://ng-bootstrap.github.io)**, que oferece os componentes do Bootstrap como diretivas e componentes Angular nativos. Isso permite usar recursos como modais, tooltips e paginação diretamente nos templates, sem precisar escrever código JavaScript de inicialização. A integração com o Angular também é mais natural, pois os componentes funcionam com bindings, eventos e injeção de dependência da mesma forma que qualquer outro componente Angular.

Antes da instalação, devemos atualizar o Angular do projeto para a versão mais recente da série 21. O `ng add` instala dependências do Angular na versão mais recente disponível, e uma diferença em relação às versões já instaladas no projeto pode causar conflitos na instalação.

```bash
ng update @angular/core@21 @angular/cli@21
```

Em seguida, vamos instalar o ng-bootstrap:

```bash
ng add @ng-bootstrap/ng-bootstrap
```

Esse comando instala as dependências e configura automaticamente o import dos estilos do Bootstrap no projeto.

#### Utilizando o Bootstrap

Os estilos do Bootstrap são aplicados por meio de classes CSS. Em geral, há uma classe base, que define a estrutura do componente, e classes de variação, que definem cores, tamanhos e outros detalhes. No caso dos botões, a classe base é `btn`, e as variações incluem `btn-primary`, `btn-secondary`, `btn-danger`, entre outras.

Como exemplo, vamos substituir a classe `botao` do botão "Adicionar", no componente `BarraComandos`, pelas classes do Bootstrap:

```html
<a [routerLink]="linkForm()"
  id="adicionar"
  class="btn btn-primary">
  Adicionar
</a>
```

Como o `BarraComandos` é compartilhado pelas listagens, a mudança aparece em todas as telas.

> [!TIP]
> Referência: <https://getbootstrap.com/docs/5.3/components/buttons/>

#### Tooltips com ng-bootstrap

Os tooltips exibem uma descrição da ação quando o mouse passa sobre o elemento. Eles são um bom exemplo da diferença entre usar o Bootstrap puro e o ng-bootstrap.

Com o Bootstrap puro, além dos atributos no HTML, os tooltips precisam ser inicializados com JavaScript:

```html
<a data-bs-toggle="tooltip" data-bs-title="Confirmar agendamento">Confirmar</a>
```

```javascript
document.querySelectorAll('[data-bs-toggle="tooltip"]')
  .forEach(elemento => new bootstrap.Tooltip(elemento));
```

Com o ng-bootstrap, não é preciso escrever código de inicialização. Basta importar a diretiva `NgbTooltip` no componente:

```typescript
import { NgbTooltip } from '@ng-bootstrap/ng-bootstrap';

@Component({
  selector: 'app-agenda-list',
  imports: [DatePipe, SlicePipe, NgClass, BarraComandos, RouterLink, NgbTooltip],
  ...
})
```

E adicionar o atributo `ngbTooltip` no elemento, como no botão "Confirmar" da listagem de agendamentos:

```html
<a (click)="atualizarStatus(item.id)"
  class="botao confirmacao"
  [ngClass]="{ inativo: item.status == 'CONFIRMADO' }"
  ngbTooltip="Confirmar agendamento">Confirmar</a>
```

> [!TIP]
> Referência: <https://getbootstrap.com/docs/5.3/components/tooltips/>

#### Bootstrap Icons

[Bootstrap Icons](https://icons.getbootstrap.com) é uma biblioteca de ícones mantida pelo mesmo projeto do Bootstrap. Pode ser utilizada em qualquer projeto, com ou sem o Bootstrap. Os ícones são inseridos no HTML por meio de classes CSS com o prefixo `bi`.

Para utilizá-la no Angular, devemos instalar o pacote:

```bash
npm install bootstrap-icons
```

E registrar o SCSS no `angular.json`:

```json
// angular.json → projects → sgcmapp → architect → build → options → styles
"styles": [
  "node_modules/bootstrap-icons/font/bootstrap-icons.scss",
  "src/styles.scss"
]
```

Vamos adicionar ícones aos botões da listagem de agendamentos (`agenda-list.html`), que também recebem tooltips:

```html
<a (click)="atualizarStatus(item.id)"
  class="botao chegada"
  [ngClass]="{ inativo: item.status == 'AGENDADO' }"
  ngbTooltip="Informar chegada">
  <i class="bi bi-check-all"></i> Chegada</a>
<a (click)="atualizarStatus(item.id)"
  class="botao confirmacao"
  [ngClass]="{ inativo: item.status == 'CONFIRMADO' }"
  ngbTooltip="Confirmar agendamento">
  <i class="bi bi-check"></i> Confirmar</a>
<a routerLink="/agenda-form"
  [queryParams]="{ id: item.id }"
  class="botao"
  ngbTooltip="Editar agendamento">
  <i class="bi bi-pencil"></i> Editar</a>
<a (click)="cancelar(item.id)" class="botao excluir"
  ngbTooltip="Cancelar agendamento">
  <i class="bi bi-x-circle"></i> Cancelar</a>
```

Com os ícones, os botões precisam de mais espaço. Por isso, vamos aumentar a largura no `estilo.scss`:

```scss
a.botao.confirmacao,
a.botao.chegada,
a.botao.iniciar,
a.botao.finalizar {
  width: 7em;
}
```

Os ícones são carregados como web font quando utilizados via classes CSS. Cada classe `bi-*` mapeia para um caractere na fonte que renderiza o ícone correspondente. Por serem baseados em fonte, herdam as propriedades de texto do elemento pai, como `color` e `font-size`. Isso significa que mudar a cor ou o tamanho do ícone funciona da mesma forma que estilizar texto. O formato SVG também está disponível na documentação para casos que exigem mais controle sobre o ícone.

#### Modal de Confirmação

Substituir `window.confirm()` por modais do ng-bootstrap oferece uma experiência visual mais consistente e personalizável.

**Componente do modal:**

```bash
ng g component compartilhado/componentes/confirmacao/modal-confirmacao
```

```typescript
import { Component, inject } from '@angular/core';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

@Component({
  selector: 'app-modal-confirmacao',
  templateUrl: './modal-confirmacao.html',
})
export class ModalConfirmacao {
  activeModal = inject(NgbActiveModal);
  titulo = 'Confirmação';
  mensagem = 'Deseja continuar?';

  confirmar(): void {
    this.activeModal.close();
  }

  cancelar(): void {
    this.activeModal.dismiss();
  }
}
```

**Template do modal:**

```html
<div class="modal-header">
  <h5 class="modal-title">{{ titulo }}</h5>
</div>
<div class="modal-body">
  <p>{{ mensagem }}</p>
</div>
<div class="modal-footer">
  <button type="button" class="btn btn-secondary" (click)="cancelar()">Cancelar</button>
  <button type="button" class="btn btn-primary" (click)="confirmar()">Confirmar</button>
</div>
```

**Service de confirmação:**

```bash
ng g service compartilhado/componentes/confirmacao/confirmacao
```

```typescript
import { inject, Injectable } from '@angular/core';
import { NgbModal } from '@ng-bootstrap/ng-bootstrap';
import { ModalConfirmacao } from './modal-confirmacao/modal-confirmacao';

@Injectable({ providedIn: 'root' })
export class Confirmacao {
  private modal = inject(NgbModal);

  async confirmar(mensagem?: string): Promise<boolean> {
    const modalRef = this.modal.open(ModalConfirmacao);
    if (mensagem) {
      modalRef.componentInstance.mensagem = mensagem;
    }
    return modalRef.result.then(() => true).catch(() => false);
  }
}
```

**Uso nos componentes:**

```typescript
private confirmacao = inject(Confirmacao);

async remover(id: number): Promise<void> {
  const confirmado = await this.confirmacao.confirmar('Confirma exclusão?');
  if (confirmado) {
    this.servico.cancelar(id).subscribe({
      complete: () => this.consultar()
    });
  }
}
```

O método `confirmar()` retorna uma `Promise<boolean>`: `true` se o usuário clicar em "Confirmar" (`close`), `false` se clicar em "Cancelar" ou fechar o modal (`dismiss`).

#### Notificações com NgbToast

Substituir `alert()` por notificações (*toasts*) proporciona feedback visual não-intrusivo, que desaparece automaticamente após um tempo.

**Enum de tipos:**

```typescript
export enum ETipoNotificacao {
  INFO = 'primary',
  SUCESSO = 'success',
  ERRO = 'danger'
}
```

**Type da notificação:**

```typescript
export type Notificacao = {
  id?: string;
  tipo: ETipoNotificacao;
  mensagem: string;
}
```

**Service Notificador:**

```bash
ng g service compartilhado/componentes/notificacao/notificador
```

```typescript
import { Injectable, signal } from '@angular/core';
import { Notificacao } from './notificacao';
import { ETipoNotificacao } from './e-tipo-notificacao';

@Injectable({ providedIn: 'root' })
export class Notificador {
  notificacoes = signal<Notificacao[]>([]);

  exibir(notificacao: Notificacao): void {
    notificacao.id = crypto.randomUUID();
    this.notificacoes.update(lista => [...lista, notificacao]);
  }

  fechar(id: string): void {
    this.notificacoes.update(lista => lista.filter(n => n.id !== id));
  }

  enviarNotificacaoSucesso(mensagem?: string): void {
    this.exibir({
      tipo: ETipoNotificacao.SUCESSO,
      mensagem: mensagem || 'Operação realizada com sucesso!',
    });
  }

  enviarNotificacaoErro(mensagem?: string): void {
    this.exibir({
      tipo: ETipoNotificacao.ERRO,
      mensagem: mensagem || 'Ocorreu um erro durante a operação!',
    });
  }

  enviarNotificacaoInfo(mensagem: string): void {
    this.exibir({ tipo: ETipoNotificacao.INFO, mensagem });
  }
}
```

Cada notificação recebe um `id` único gerado por `crypto.randomUUID()`. Essa função nativa do navegador produz um identificador no formato UUID (ex: `"3b241101-e2bb-4d5a-a6c7-9472f0a1b3e4"`), que é uma string aleatória longa o suficiente para que a chance de gerar dois valores iguais seja praticamente inexistente. Esse `id` é usado para identificar qual notificação fechar, uma vez que múltiplas notificações podem estar visíveis ao mesmo tempo.

**Componente NotificacaoCard:**

```bash
ng g component compartilhado/componentes/notificacao/notificacao-card
```

```typescript
import { Component, inject } from '@angular/core';
import { NgbToast } from '@ng-bootstrap/ng-bootstrap';
import { Notificador } from '../notificador';

@Component({
  selector: 'app-notificacao-card',
  imports: [NgbToast],
  templateUrl: './notificacao-card.html',
  host: {
    class: 'toast-container position-fixed top-0 end-0 p-3'
  }
})
export class NotificacaoCard {
  servico = inject(Notificador);

  fechar(id: string): void {
    this.servico.fechar(id);
  }
}
```

```html
@for (notificacao of servico.notificacoes(); track notificacao.id) {
  <ngb-toast
      [class]="'bg-' + notificacao.tipo + ' text-light p-2'"
      [autohide]="true"
      [delay]="5000"
      (hidden)="fechar(notificacao.id!)">
    {{ notificacao.mensagem }}
  </ngb-toast>
}
```

O componente é adicionado uma única vez no template principal (`app.html`), e fica visível em todas as páginas.

```html
<main>
  <app-notificacao-card></app-notificacao-card>
  <router-outlet></router-outlet>
</main>
```

#### Paginação e Ordenação

Considerando que o back-end já disponibiliza recursos de paginação e ordenação por meio de parâmetros na requisição (`page`, `size`, `sort`), o papel do front-end é integrar esses recursos, enviando os parâmetros corretos nas requisições HTTP. Para paginação, o componente exibe controles de navegação entre páginas. Para ordenação, indicadores visuais nos cabeçalhos da tabela permitem que o usuário reorganize os resultados com cliques nas colunas.

**Tipos para paginação:**

```typescript
export class RequisicaoPaginada {
  page: number = 0;
  size: number = 5;
  sort: string[] = [];
}

type Page = {
  size: number;
  number: number;
  totalElements: number;
  totalPages: number;
}

export type RespostaRequisicao<T> = {
  content: T[];
  page: Page;
}
```

A classe `RequisicaoPaginada` representa os parâmetros enviados ao back-end para solicitar uma página específica. O campo `page` indica qual página se deseja (começando em 0), `size` indica quantos registros por página, e `sort` contém os critérios de ordenação no formato `"campo"` (ascendente) ou `"campo,desc"` (descendente), permitindo múltiplos critérios simultâneos.

O tipo `Page` representa os metadados de paginação que o back-end retorna na resposta. Contém o tamanho da página (`size`), o número da página atual (`number`), o total de registros existentes (`totalElements`) e o total de páginas disponíveis (`totalPages`).

O tipo `RespostaRequisicao<T>` é a estrutura completa da resposta da API. O campo `content` contém a lista de registros da página atual e `page` contém os metadados descritos acima.

**Service com paginação:**

```typescript
consultar(termoBusca?: string, paginacao?: RequisicaoPaginada): Observable<RespostaRequisicao<Atendimento>> {
  let parametros = new HttpParams();
  if (termoBusca) {
    parametros = parametros.set('termoBusca', termoBusca);
  }
  if (paginacao) {
    parametros = parametros.set('page', paginacao.page);
    parametros = parametros.set('size', paginacao.size);
  } else {
    parametros = parametros.set('paginado', 'false');
  }
  return this.http.get<RespostaRequisicao<Atendimento>>(`${this.apiUrl}/consultar`, { params: parametros });
}
```

**Componente com NgbPagination:**

```typescript
@Component({
  imports: [NgbPaginationModule],
})
export class AtendimentoList implements OnInit {
  registros = signal<Atendimento[]>([]);
  respostaRequisicao = signal<RespostaRequisicao<Atendimento>>({} as RespostaRequisicao<Atendimento>);
  private requisicaoPaginada = new RequisicaoPaginada();

  mudarPagina(pagina: number): void {
    this.requisicaoPaginada.page = pagina - 1;
    this.consultar();
  }

  consultar(): void {
    this.servico.consultar(this.termoBusca, this.requisicaoPaginada).subscribe({
      next: (resposta) => {
        this.registros.set(resposta.content);
        this.respostaRequisicao.set(resposta);
      }
    });
  }
}
```

Com a paginação, o total de registros exibido no rodapé da tabela deve vir de `respostaRequisicao().page.totalElements` em vez de `registros().length`, pois este último reflete apenas os registros da página atual.

```html
<tfoot>
  <tr>
    <td colspan="7">
      @if (registros().length > 0) {
        <span>Total de registros: {{ respostaRequisicao().page.totalElements }}</span>
      } @else {
        <span>Nenhum registro encontrado</span>
      }
    </td>
  </tr>
</tfoot>
```

O componente de paginação fica fora da tabela e só é exibido quando há mais de uma página de resultados.

```html
@if (respostaRequisicao().page && respostaRequisicao().page.totalPages > 1) {
  <ngb-pagination
    [collectionSize]="respostaRequisicao().page.totalElements"
    [page]="respostaRequisicao().page.number + 1"
    [pageSize]="respostaRequisicao().page.size"
    (pageChange)="mudarPagina($event)">
  </ngb-pagination>
}
```

> [!TIP]
> A API numera as páginas a partir de 0 (a primeira página é `page=0`), mas o `NgbPagination` numera a partir de 1. Por isso a conversão `page - 1` ao enviar para a API e `number + 1` ao exibir no componente.

O componente de paginação do Bootstrap pode ser customizado por meio de variáveis SCSS, passadas no momento do `@use`:

```scss
// styles.scss
@use './assets/css/estilo.scss';

@use 'bootstrap/scss/bootstrap' with (
  $pagination-border-color: gray,
  $pagination-hover-border-color: gray,
  $pagination-active-border-color: gray,
  $pagination-disabled-border-color: gray
);
```

**Diretiva de ordenação:**

Para permitir que o usuário ordene a tabela clicando nos cabeçalhos, uma diretiva customizada encapsula essa lógica.

```bash
ng g directive compartilhado/diretivas/ordenacao
```

```typescript
@Directive({ selector: 'thead[ordenacao]' })
export class Ordenacao implements AfterViewInit {
  ordenacaoAtualizada = output<string[]>();
  private ordenacao: string[] = [];
  private el = inject(ElementRef);

  ngAfterViewInit(): void {
    this.el.nativeElement.querySelectorAll('th[ordenar]').forEach(
      (th: HTMLElement) => th.addEventListener('click', () => this.ordenar(th))
    );
  }

  private ordenar(th: HTMLElement): void {
    const campo = th.getAttribute('ordenar') ?? '';
    if (this.ordenacao.includes(campo)) {
      const indice = this.ordenacao.indexOf(campo);
      this.ordenacao[indice] = `${campo},desc`;
    } else if (this.ordenacao.includes(`${campo},desc`)) {
      const indice = this.ordenacao.indexOf(`${campo},desc`);
      this.ordenacao.splice(indice, 1);
    } else {
      this.ordenacao.push(campo);
    }

    th.classList.toggle('asc', this.ordenacao.includes(campo));
    th.classList.toggle('desc', this.ordenacao.includes(`${campo},desc`));
    this.ordenacaoAtualizada.emit(this.ordenacao);
  }
}
```

A diretiva é aplicada no `<thead>` da tabela, e cada `<th>` que pode ser ordenado recebe o atributo `ordenar`.

```html
<thead ordenacao (ordenacaoAtualizada)="ordenar($event)">
  <tr>
    <th ordenar="data">Data</th>
    <th ordenar="hora">Hora</th>
    <th ordenar="paciente.nome">Paciente</th>
    <th>Ações</th>
  </tr>
</thead>
```

O ciclo de cliques em cada coluna segue: **ascendente → descendente → sem ordenação**. Indicadores visuais podem ser adicionados via CSS com caracteres Unicode.

```scss
table th[ordenar] {
  cursor: pointer;
  &.asc::after { content: " \25B2"; } // ▲
  &.desc::after { content: " \25BC"; } // ▼
}
```

> [!TIP]
> Caracteres Unicode são preferíveis a imagens para indicadores de ordenação: o tamanho da página é menor, e acompanham as características da fonte (cor, tamanho, etc.). Uma lista de símbolos está disponível em <https://symbl.cc/>.

Com a diretiva implementada, o service precisa ser atualizado para enviar os critérios de ordenação ao back-end.

```typescript
if (paginacao) {
  parametros = parametros.set('page', paginacao.page);
  parametros = parametros.set('size', paginacao.size);
  paginacao.sort.forEach(campo => {
    parametros = parametros.append('sort', campo);
  });
} else {
  parametros = parametros.set('paginado', 'false');
}
```

Note o uso de `append` (em vez de `set`) para o parâmetro `sort`. A API aceita múltiplos valores (ex: `?sort=data,desc&sort=hora,asc`), então cada critério é adicionado separadamente.

No componente, o método `ordenar` recebe o evento da diretiva, atualiza os critérios e recarrega os dados.

```typescript
ordenar(ordenacao: string[]): void {
  this.requisicaoPaginada.sort = ordenacao;
  this.requisicaoPaginada.page = 0;
  this.consultar();
}
```

**Preservando o termo de busca:**

Um problema comum ao combinar busca com paginação e ordenação é perder o filtro ativo. Por exemplo, se o usuário digita um termo de busca e depois clica para ordenar por uma coluna, chamar `consultar()` sem argumentos faria a consulta sem o filtro, retornando todos os registros.

Para resolver isso, o componente armazena o termo de busca em uma propriedade privada e o reutiliza em todas as operações. Além disso, quando um novo termo de busca é digitado, a página é automaticamente resetada para a primeira.

```typescript
private termoBusca = '';

mudarPagina(pagina: number): void {
  this.requisicaoPaginada.page = pagina - 1;
  this.consultar();
}

ordenar(ordenacao: string[]): void {
  this.requisicaoPaginada.sort = ordenacao;
  this.requisicaoPaginada.page = 0;
  this.consultar();
}

consultar(termoBusca?: string): void {
  if (termoBusca !== undefined) {
    this.termoBusca = termoBusca;
    this.requisicaoPaginada.page = 0;
  }
  this.servico.consultar(this.termoBusca, this.requisicaoPaginada).subscribe({
    next: (resposta) => {
      this.registros.set(resposta.content);
      this.respostaRequisicao.set(resposta);
    }
  });
}
```

Quando `consultar` recebe um argumento (novo termo de busca), ele atualiza `termoBusca` e reseta a página para 0. Quando chamado sem argumento (ex: ao mudar de página ou ordenar), o termo anterior é preservado e a página não é resetada.

### Acessibilidade na Web

Acessibilidade na web significa permitir que o maior número possível de pessoas possa usar a web, independente da sua limitação, removendo barreiras que possam impedir esse acesso. Exemplos de barreiras:

- Imagens que não possuem texto alternativo.
- Formulários que não podem ser navegados em uma sequência lógica ou que não estão rotulados.
- Páginas com tamanhos de fontes absolutos, que não podem ser aumentados ou reduzidos facilmente.

Os padrões web representam o básico para uma página web acessível. É também importante acrescentar aos padrões web as técnicas de acessibilidade associadas ao WCAG e suas recomendações.

É importante facilitar o uso de ferramentas como leitores de tela (ex: VLibras e NVDA).

#### WCAG

WCAG (Web Content Accessibility Guidelines) são padrões internacionais definidos pelo W3C para tornar o conteúdo web mais acessível, sobretudo para pessoas com algum tipo de limitação. Possui 3 níveis para representar o grau de acessibilidade.

- **Nível A** (básico): Requisitos mínimos para ser acessível.
- **Nível AA** (intermediário): Padrão recomendado para a maioria dos casos.
- **Nível AAA** (avançado): O padrão mais elevado, mas nem sempre prático para todos os conteúdos.

A organização da especificação é hierárquica: **Princípios → Diretrizes → Critérios de Sucesso**. Princípios estabelecem os fundamentos (perceptível, operável, compreensível e robusto), diretrizes detalham objetivos dentro de cada princípio, e critérios de sucesso são requisitos testáveis classificados nos três níveis.

> [!TIP]
> Referência: <https://www.w3c.br/traducoes/wcag/wcag22-pt-BR>

Para ilustrar como os critérios se aplicam na prática, vamos considerar o exemplo do contraste. Contraste refere-se à diferença na percepção visual que torna um objeto distinguível de outros elementos e do fundo. É um critério importante para todos os usuários, sobretudo na leitura de textos, mas é especialmente relevante para pessoas com algum tipo de deficiência visual. O WCAG define razões mínimas de contraste em diferentes níveis. O nível AA exige uma razão de pelo menos 4.5:1 para texto normal, enquanto o nível AAA exige 7:1.

Essa progressão entre níveis revela por que o nível AAA, embora desejável, nem sempre é viável na prática. Um contraste de 7:1 pode conflitar com a identidade visual do produto ou com conteúdo essencialmente visual.

Outros exemplos de desafios com critérios AAA:

- Vídeos e imagens com muitos detalhes podem tornar inviável fornecer descrições textuais completas.
  - **Alternativa de mídia (1.2.8):** Exige transcrição textual completa equivalente ao conteúdo de vídeo. Para vídeos com muitos detalhes visuais simultâneos, produzir uma descrição textual que transmita toda a informação pode ser impraticável.
- Navegação e estrutura de sites altamente interativos podem ser complexas demais para atender todos os critérios AAA.
  - **Sem limite de tempo (2.2.3):** Exige que nenhuma restrição temporal faça parte da atividade. Leilões online, jogos multijogador ou videoconferências dependem fundamentalmente de tempo e não podem eliminar essa restrição.
  - **Mudança por solicitação (3.2.5):** Toda mudança de contexto deve ser iniciada explicitamente pelo usuário. Dashboards com atualização em tempo real, feeds de redes sociais ou mapas interativos mudam conteúdo automaticamente, e exigir uma ação do usuário para cada atualização tornaria esses produtos inutilizáveis.
  - **Nível de leitura (3.1.5):** Todo texto deve ser compreensível por alguém com ensino fundamental completo. Conteúdo técnico, jurídico ou científico não pode ser simplificado a esse nível sem perder precisão.

Por essa razão, o nível AA é considerado o padrão recomendado para a maioria dos projetos, equilibrando acessibilidade real com viabilidade prática. A própria especificação WCAG 2.2 afirma isso.

> "Não é recomendado que a conformidade Nível AAA seja requerida como política geral para sites inteiros porque, para alguns conteúdos, não é possível satisfazer todos os Critérios de Sucesso de Nível AAA." (WCAG 2.2, Seção 5.2.1)

#### Resolução de Problemas de Acessibilidade

Identificar e resolver problemas de acessibilidade é um processo que envolve uma combinação de recursos:

- Ferramentas de avaliação automática.
- Testes manuais.
- Envolvimento do público-alvo (usuários com diversos tipos de limitações).

Desses três, o envolvimento do público-alvo é sempre o mais importante. Nenhuma ferramenta automatizada substitui a avaliação feita por pessoas que realmente dependem de recursos de acessibilidade no dia a dia. Ferramentas podem apontar problemas técnicos (contraste, atributos ausentes), mas não conseguem avaliar se a experiência de navegação faz sentido para quem usa um leitor de tela ou navega apenas pelo teclado.

**Ferramentas:** [Siteimprove Accessibility Checker](https://www.siteimprove.com/integrations/browser-extensions/) (extensão Chrome), [Lighthouse](https://developer.chrome.com/docs/lighthouse/) (extensão Chrome), [NVDA](https://www.nvaccess.org/).

> [!TIP]
> Ferramentas que geram relatórios são úteis como documentação, ou seja, para comprovar acessibilidade a partir de determinados critérios. Porém, mesmo com um bom resultado, podem existir problemas que apenas usuários reais detectam. Da mesma forma, um resultado ruim em uma ferramenta não significa necessariamente que a interface é inacessível para o público-alvo.

**Problemas comuns e soluções:**

- **Navegação pelo teclado**: Elementos interativos que não recebem foco com TAB devem receber `href="javascript:void(0)"` ou `tabindex="0"`.
- **Idioma da página**: O atributo `lang` em `index.html` deve refletir o idioma correto (ex: `pt-br`) para que leitores de tela pronunciem corretamente.
- **Descrição de tabelas**: Adicionar `<caption>` para melhorar a descrição. A classe `visually-hidden` do Bootstrap oculta visualmente mas mantém acessível para leitores de tela.
- **Navegação por submenu**: Usar `a:focus + div` e `:focus-within` para permitir acesso via teclado a menus dropdown.

Quando as soluções acima não são suficientes, especialmente em componentes de interface mais complexos como modais, menus dinâmicos ou abas, pode ser necessário recorrer a **ARIA** (Accessible Rich Internet Applications). ARIA é um conjunto de atributos HTML que descrevem o papel, estado e propriedades dos elementos para tecnologias assistivas, como leitores de tela. Não altera a aparência ou o comportamento do elemento, mas fornece informações extras que tornam componentes complexos compreensíveis para quem não pode vê-los. Quando usamos HTML semântico seguindo o padrão W3C, ARIA geralmente não é necessário, pois os elementos nativos já comunicam sua função. Porém, em interfaces com componentes customizados que não possuem equivalente semântico nativo, ARIA preenche essa lacuna.

## Validação

Formulários são o principal ponto de entrada de dados em uma aplicação web. Quando o usuário preenche um formulário incorretamente, quanto antes ele receber um feedback, melhor será sua experiência. A validação no front-end cumpre esse papel, oferecendo validações rápidas sobre campos obrigatórios, formatos incorretos ou valores fora do esperado. Embora não substitua a validação no back-end (que tem o papel de garantir a integridade dos dados), ela reduz requisições desnecessárias ao servidor e guia o usuário na correta utilização do sistema antes mesmo do envio. No Angular, os formulários reativos facilitam a implementação de validações, funcionando também como uma alternativa aos formulários baseados em template.

### Formulários Reativos

Formulários reativos (*Reactive Forms*) são um tipo de formulário no Angular, baseado em [Observables](https://rxjs.dev/guide/observable), que permite controlar seus campos e validações de maneira mais direta e organizada, na própria classe do componente. Diferente dos formulários baseados em template, formulários reativos oferecem mais controle, o que pode ser útil para formulários mais complexos.

O nome "reativo" reflete a capacidade do formulário de se atualizar automaticamente em resposta a mudanças, usando Observables, para manter o comportamento sincronizado com as ações do usuário.

> [!TIP]
> Além dos formulários reativos e dos formulários baseados em template, mais recentemente o Angular introduziu os *[Signal Forms](https://v21.angular.dev/guide/forms/signals/overview)* (em caráter experimental na versão 21, estável na 22), que funcionam de forma semelhante aos reativos, mas com uma abordagem baseada em *signals* em vez de *observables*.

#### Principais Diferenças

| Característica | Formulários Reativos | Formulários Baseados em Template |
| --- | --- | --- |
| Configuração do Modelo | Explícita, criada na classe do componente | Implícita, criada por diretivas |
| Modelo de Dados | Estruturado | Não estruturado |
| Fluxo de Dados | Síncrono | Assíncrono |
| Validação | Funções | Diretivas |

Em formulários reativos, o modelo é criado de forma explícita na classe do componente com `FormGroup` e `FormControl`, enquanto em formulários baseados em template o Angular cria e gerencia o modelo automaticamente a partir de diretivas como `NgModel`. Essa diferença se reflete no modelo de dados. Formulários reativos tratam o modelo como imutável, onde cada alteração gera um novo valor rastreável via Observable. Já nos baseados em template, o modelo é mutável e alterado diretamente pela atribuição bidirecional entre o campo e a propriedade do componente.

O fluxo de dados também é diferente. Em reativos, as atualizações entre a interface e o modelo são síncronas e imediatas. Em formulários baseados em template, as atualizações são assíncronas, dependendo do ciclo de detecção de mudanças do Angular. Na prática, isso significa que em reativos o estado do formulário está sempre disponível no momento em que é consultado, sem necessidade de aguardar atualizações.

Por fim, a validação em reativos é feita por funções na classe do componente. Para criar um validador customizado, basta escrever uma função. Em formulários baseados em template, validadores customizados precisam ser encapsulados em diretivas, o que exige maior complexidade.

> [!TIP]
> Referência: <https://v21.angular.dev/guide/forms>

#### Estrutura Básica

Para usar formulários reativos, devemos importar `ReactiveFormsModule` no componente.

```typescript
import { FormControl, FormGroup, ReactiveFormsModule } from '@angular/forms';

@Component({
  imports: [ReactiveFormsModule, RouterLink],
})
export class ProfissionalForm implements OnInit {
  formProfissional = new FormGroup({
    id: new FormControl<number | null>(null),
    nome: new FormControl<string | null>(null),
    registroConselho: new FormControl<string | null>(null),
    especialidade_id: new FormControl<number | null>(null),
    unidade_id: new FormControl<number | null>(null),
    telefone: new FormControl<string | null>(null),
    email: new FormControl<string | null>(null),
  });
}
```

- **`FormGroup`**: Agrupa múltiplos `FormControl` em um formulário lógico.
- **`FormControl`**: Representa um campo individual com tipo definido e valor inicial.

#### Template com Reactive Forms

No template, o formulário é vinculado com `[formGroup]` e cada campo com `formControlName`.

```html
<form [formGroup]="formProfissional">
  <div class="grid">
    <label for="nome">Nome</label>
    <input type="text" name="nome" id="nome" formControlName="nome" />

    <label for="registroConselho">Registro</label>
    <input type="text" name="registroConselho" id="registroConselho" formControlName="registroConselho" />

    <label for="especialidade">Especialidade</label>
    <select name="especialidade" id="especialidade" formControlName="especialidade_id">
      @for (item of especialidades(); track item.id) {
        <option [ngValue]="item.id">{{ item.nome }}</option>
      }
    </select>

    <label for="unidade">Unidade</label>
    <select name="unidade" id="unidade" formControlName="unidade_id">
      @for (item of unidades(); track item.id) {
        <option [ngValue]="item.id">{{ item.nome }}</option>
      }
    </select>

    <label for="telefone">Telefone</label>
    <input type="text" name="telefone" id="telefone" formControlName="telefone" />

    <label for="email">E-mail</label>
    <input type="email" name="email" id="email" formControlName="email" />
  </div>

  <input type="button" value="Cancelar" routerLink="/profissional-list" />
  <input type="submit" value="Salvar" (click)="salvar()" [disabled]="formProfissional.invalid" />
</form>
```

> [!TIP]
> O `formControlName` substitui o `[(ngModel)]` dos formulários baseados em template.

#### Edição de Registros

Para preencher o formulário na edição, vamos utilizar o método `patchValue()`.

```typescript
ngOnInit(): void {
  // ...
  const id = this.route.snapshot.queryParamMap.get('id');
  if (id) {
    this.servico.consultarPorId(Number(id)).subscribe({
      next: (resposta) => this.formProfissional.patchValue(resposta)
    });
  }
}
```

O `patchValue()` atualiza apenas os campos que existem no objeto anterior, sem exigir que todos os campos do `FormGroup` estejam presentes.

#### Envio do Formulário

Diferente dos formulários baseados em template, onde uma propriedade do componente é atualizada automaticamente por meio da atribuição bidirecional, em formulários reativos os dados estão sempre armazenados no objeto que representa o formulário. Portanto, para enviar os dados, basta acessar a propriedade `value`, que retorna um objeto com os valores atuais de todos os campos.

```typescript
salvar(): void {
  const registro = this.formProfissional.value as Profissional;
  this.servico.salvar(registro).subscribe({
    // ... 
  });
}
```

### Validação de Dados no Front-end

A validação no front-end tem como objetivo principal melhorar a **experiência do usuário**, fornecendo validação imediata sobre os dados inseridos. Não garante segurança e integridade dos dados (o que é feito no back-end), mas pode funcionar de forma complementar, ajudando o usuário a corrigir erros antes de submeter os dados.

Quando a validação é feita no back-end, é necessário enviar os dados para o servidor e aguardar a resposta, para então o usuário receber o feedback.

```mermaid
sequenceDiagram
    participant U as Usuário
    participant F as Front-end
    participant B as Back-end

    U->>F: Preenche formulário
    F->>B: Envia dados
    B->>B: Validação
    B-->>F: Resposta com erros
    F-->>U: Feedback
    U->>F: Corrige o formulário
    F->>B: Envia dados
```

Por exemplo, se o usuário fornecer um telefone com formato incorreto, o sistema permite o envio dos dados, mas o back-end retornará uma mensagem de erro. Para verificar isso, vamos ajustar o interceptor de erros para exibir a mensagem retornada pelo back-end.

```typescript
export const erroInterceptor: HttpInterceptorFn = (req, next) => {
  const notificador = inject(Notificador);
  return next(req).pipe(
    catchError(erro => {
      let mensagemErro = erro.error?.erros || 'Falha na requisição.';
      [mensagemErro].flat().forEach((mensagem: string) => {
        notificador.enviarNotificacaoErro(mensagem);
      });
      return throwError(() => erro);
    })
  );
};
```

> [!TIP]
> O operador `flat()` é usado para garantir que, caso o back-end retorne múltiplas mensagens de erro, elas sejam exibidas individualmente. Se o back-end retornar apenas uma mensagem, o `flat()` não terá efeito, e a mensagem será exibida normalmente. Referência: <https://developer.mozilla.org/en-US/docs/Web/JavaScript/Reference/Global_Objects/Array/flat>

Por outro lado, quando a validação é feita no front-end, o feedback é instantâneo e não depende do servidor. O usuário recebe a informação de que há um erro antes mesmo de enviar os dados.

```mermaid
sequenceDiagram
    participant U as Usuário
    participant F as Front-end
    participant B as Back-end

    U->>F: Preenche formulário
    F->>B: Envia dados
    B->>B: Validação
    B-->>F: Resposta com erros
    F-->>U: Feedback
    U->>F: Corrige o formulário
    F->>B: Envia dados
```

Em muitos casos, a validação corre de forma transparente para o usuário, mesmo que feita no back-end. Isto é, o usuário não tem conhecimento sobre como a validação é realizada. Porém, a validação no front-end reduz a quantidade de requisições desnecessárias ao servidor, melhorando a experiência do usuário.

O HTML5 introduziu recursos de validação em formulários por meio dos tipos de entrada semânticos (ex: `email`) e atributos de validação (ex: `required`). O Angular oferece funções de validação nativas por meio da classe `Validators` (apenas em formulários reativos). Também é possível criar funções de validação customizadas.

#### Validadores Embutidos

O Angular fornece alguns validadores embutidos que podem ser aplicados aos campos do formulário.

| Validador | Descrição |
| --- | --- |
| `Validators.required` | Campo obrigatório |
| `Validators.email` | Formato de e-mail válido |
| `Validators.minLength(n)` | Tamanho mínimo |
| `Validators.maxLength(n)` | Tamanho máximo |
| `Validators.min(n)` | Valor numérico mínimo |
| `Validators.max(n)` | Valor numérico máximo |
| `Validators.pattern(regex)` | Deve corresponder à expressão regular |

```typescript
import { FormControl, FormGroup, ReactiveFormsModule } from '@angular/forms';

@Component({
  imports: [ReactiveFormsModule],
})
export class ProfissionalForm implements OnInit {
  formProfissional = new FormGroup({
    id: new FormControl<number | null>(null),
    nome: new FormControl<string | null>(null, Validators.required),
    registroConselho: new FormControl<string | null>(null, Validators.required),
    especialidade_id: new FormControl<number | null>(null, Validators.required),
    unidade_id: new FormControl<number | null>(null, Validators.required),
    telefone: new FormControl<string | null>(null, [Validators.required, Validators.pattern('^\\(\\d{2}\\) \\d{4,5}-\\d{4}$')]),
    email: new FormControl<string | null>(null, [Validators.required, Validators.email]),
  });
}
```

#### Feedback Visual com Bootstrap

Para reduzir a quantidade de código no template, podemos definir um método **getter** para acessar os campos do formulário.

```typescript
get form() {
  return this.formProfissional.controls;
}
```

As classes `is-valid` e `is-invalid` do Bootstrap ajudam a indicar visualmente para o usuário se o campo é válido ou inválido. São aplicadas dinamicamente com base no estado do campo. Por padrão, devem ser obrigatoriamente aplicadas em conjunto com as classes `form-control` (para elementos *Input*) ou `form-select` (para elementos *Select*).

```html
<input type="text" class="form-control" name="nome" id="nome" formControlName="nome"
  [class]="{'is-invalid': form.nome.invalid && form.nome.touched, 'is-valid': form.nome.valid}" />

<input type="text" class="form-control" name="registroConselho" id="registroConselho" formControlName="registroConselho"
  [class]="{'is-invalid': form.registroConselho.invalid && form.registroConselho.touched, 'is-valid': form.registroConselho.valid}" />

<select class="form-select" name="especialidade" id="especialidade" formControlName="especialidade_id"
  [class]="{'is-invalid': form.especialidade_id.invalid && form.especialidade_id.touched, 'is-valid': form.especialidade_id.valid}">
  <!-- ... -->
</select>

<select class="form-select" name="unidade" id="unidade" formControlName="unidade_id"
  [class]="{'is-invalid': form.unidade_id.invalid && form.unidade_id.touched, 'is-valid': form.unidade_id.valid}">
  <!-- ... -->
</select>

<input type="text" class="form-control" name="telefone" id="telefone" formControlName="telefone"
  [class]="{'is-invalid': form.telefone.invalid && form.telefone.touched, 'is-valid': form.telefone.valid && form.telefone.value}" />

<input type="email" class="form-control" name="email" id="email" formControlName="email"
  [class]="{'is-invalid': form.email.invalid && form.email.touched, 'is-valid': form.email.valid && form.email.value}" />
```

A condição `form.nome.touched` garante que a indicação de erro só seja exibida após o usuário interagir com o campo. Caso contrário, todos os campos apareceriam com erro antes mesmo do usuário começar a preencher o formulário.

> [!TIP]
> Ao usar a classe `is-invalid` do Bootstrap, as declarações CSS aplicadas aos campos do formulário que usam a pseudo-classe `:invalid` podem ser removidas.

> [!WARNING]
> No Google Chrome, quando o usuário preenche um campo selecionando uma sugestão do autocomplete do navegador, o ícone de validação (checkmark ✓) do Bootstrap não é exibido. Isso ocorre porque o Chrome aplica `background-image: none !important` internamente via `:-internal-autofill-selected`, sobrescrevendo o `background-image` do Bootstrap. Este é um bug conhecido e ainda sem correção oficial usando CSS ([twbs/bootstrap#21463](https://github.com/twbs/bootstrap/issues/21463), [#32366](https://github.com/twbs/bootstrap/issues/32366), [#40879](https://github.com/twbs/bootstrap/issues/40879)). Uma solução de contorno é usar `autocomplete="off"` nos inputs, porém isso desabilita o preenchimento automático do navegador para o usuário.

Esta indicação visual pode ser complementada com mensagens de erro específicas, exibidas apenas quando o campo é inválido e o usuário já interagiu com ele.

```html
<label for="nome">Nome</label>
<input type="text" class="form-control" name="nome" id="nome" formControlName="nome"
  [class]="{'is-invalid': form.nome.invalid && form.nome.touched, 'is-valid': form.nome.valid}" />
  @if (form.nome.touched && form.nome.hasError('required')) {
    <div class="invalid-feedback">Campo obrigatório</div>
  }

<!-- ... -->

<label for="telefone">Telefone</label>
<input type="text" class="form-control" name="telefone" id="telefone"
  formControlName="telefone"
  [class]="{'is-invalid': form.telefone.invalid && form.telefone.touched, 'is-valid': form.telefone.valid && form.telefone.value}" />
@if (form.telefone.touched) {
  @if (form.telefone.hasError('required')) {
    <div class="invalid-feedback">Campo obrigatório</div>
  }
  @if (form.telefone.hasError('pattern')) {
    <div class="invalid-feedback">Deve seguir o formato (55) 55555-5555</div>
  }
}

<label for="email">E-mail</label>
<input type="email" class="form-control" name="email" id="email"
  formControlName="email"
  [class]="{'is-invalid': form.email.invalid && form.email.touched, 'is-valid': form.email.valid && form.email.value}" />
@if (form.email.touched) {
  @if (form.email.hasError('required')) {
    <div class="invalid-feedback">Campo obrigatório</div>
  }
  @if (form.email.hasError('email')) {
    <div class="invalid-feedback">E-mail inválido</div>
  }
}
```

É importante notar que a mensagem de erro é condicionada a existência de um erro específico. Por exemplo, se o campo estiver vazio, a mensagem "Campo obrigatório" será exibida. Já em campos que podem conter múltiplos tipos de erro, a mensagem será exibida de acordo com o tipo de erro encontrado. Esta abordagem permite fornecer feedback mais detalhado e útil para o usuário, ajudando-o a corrigir os erros de forma eficiente.

Por padrão, a `div` com a classe `invalid-feedback` é exibida apenas se o elemento anterior estiver com a classe `is-invalid`.

Uma vez que os rótulos e campos do formulário estão organizados em um layout de grid, a exibição da mensagem de erro quebra o alinhamento. Para resolver o problema, precisamos corrigir o posicionamento da mensagem de erro no grid.

```scss
form div.grid {
  div.invalid-feedback {
    grid-column: 2;
    text-align: left;
    margin-top: 0;
  }
}
```

O `grid-column: 2` faz com que a mensagem de erro ocupe a segunda coluna do grid, alinhando-a com o campo correspondente.

#### Validador Customizado

Quando os validadores embutidos não atendem uma regra específica, é possível criar validadores customizados. Um validador é uma função que recebe um `AbstractControl` e retorna `null` (válido) ou um objeto de erro (inválido).

Por exemplo, o `Validators.required` exige que o campo tenha algum valor atribuído, porém não valida se contém apenas espaços em branco. Da mesma forma, `Validators.minLength(n)` valida o tamanho do valor atribuído, mas não ignora espaços em branco. Um validador customizado pode ajudar a resolver esse problema.

```typescript
import { AbstractControl, ValidationErrors, ValidatorFn } from '@angular/forms';

export function textoUtilValidador(tamanhoMinimo: number = 1): ValidatorFn {
  return (controle: AbstractControl): ValidationErrors | null => {
    const valor = controle.value ?? '';
    const conteudoSemEspacos = valor.replace(/\s+/g, '');
    if (conteudoSemEspacos.length < tamanhoMinimo) {
      const restantes = tamanhoMinimo - conteudoSemEspacos.length;
      return { textoUtil: { restantes } };
    }
    return null;
  };
}
```

Este validador:

1. Recebe um parâmetro `tamanhoMinimo` (caso não seja fornecido, usa o valor padrão 1).
2. Remove todos os espaços em branco do valor do campo.
3. Verifica se o tamanho do conteúdo restante é menor que `tamanhoMinimo`.
4. Retorna um objeto de erro com a quantidade de caracteres restantes, caso inválido, ou `null` se válido.

O uso é direto na definição do `FormControl`.

```typescript
nome: new FormControl<string | null>(null, [Validators.required, textoUtilValidador(5)]),
```

E a mensagem de erro no template pode acessar os dados retornados.

```html
@if (form.nome.hasError('textoUtil')) {
  <div class="invalid-feedback">Faltam {{ form.nome.errors?.['textoUtil'].restantes }} caracteres</div>
}
```

## Segurança

Uma aplicação web que exibe dados sensíveis ou permite operações de escrita precisa garantir que apenas usuários autorizados possam acessá-la. Quando o back-end implementa mecanismos de segurança, como autenticação (verificar a identidade do usuário) e autorização (verificar suas permissões), o front-end precisa se adequar a esses requisitos para que a comunicação entre as duas partes funcione corretamente. Embora a segurança real seja garantida pelo back-end, o front-end é responsável por conduzir o fluxo de autenticação, proteger rotas da UI e manter a comunicação autenticada com o servidor. Esta seção aborda a implementação de autenticação com JWT, interceptors para gerenciamento de tokens e controle de acesso por rotas no Angular.

### Autenticação JWT

**JSON Web Token (JWT)** é um padrão aberto para transmissão segura de informações entre partes como um objeto JSON compacto. No contexto de autenticação, o JWT permite que o servidor valide a identidade do usuário sem manter estado de sessão.

O fluxo de autenticação com JWT segue o padrão:

```mermaid
sequenceDiagram
    participant C as Cliente (Front-end)
    participant S as Servidor (Back-end)
    C->>S: POST /login (usuário e senha)
    S->>S: Valida credenciais e cria JWT
    S-->>C: Envia JWT na resposta
    C->>S: Requisição com JWT
    S->>S: Valida JWT
    S-->>C: Envia resposta (ex: JSON)
```

Quando o JWT é armazenado em **cookies HttpOnly**, o navegador envia automaticamente o token em todas as requisições ao domínio, sem que o JavaScript tenha acesso ao valor do token (proteção contra XSS).

#### Proxy em Desenvolvimento

Em desenvolvimento, o front-end (porta 4200) e o back-end (porta 9000) rodam em portas diferentes. Cookies são enviados automaticamente pelo navegador apenas para o mesmo domínio de origem. Para contornar isso, vamos utilizar um **proxy reverso** no servidor de desenvolvimento do Angular.

O proxy funciona como um intermediário: quando o front-end faz uma requisição para um caminho específico (como `/api` ou `/autenticacao`), o servidor de desenvolvimento intercepta essa requisição e a repassa para o back-end na porta 9000. Do ponto de vista do navegador, a requisição foi feita para `localhost:4200` (mesmo domínio), o que permite o envio automático de cookies.

São configurados dois prefixos porque o back-end separa os endpoints de autenticação (login, logout, renovação) dos endpoints da API (dados de negócio). O prefixo `/autenticacao` é repassado diretamente ao back-end, pois o back-end já possui esse caminho. O prefixo `/api` é um prefixo artificial usado apenas em desenvolvimento para diferenciar as requisições de dados das de autenticação, sendo que ele é removido antes de chegar ao back-end (que não conhece esse prefixo).

```javascript
// proxy.conf.mjs
export default {
  '/autenticacao': {
    target: 'http://localhost:9000',
    changeOrigin: true
  },
  '/api': {
    target: 'http://localhost:9000',
    changeOrigin: true,
    rewrite: (path) => path.replace(/^\/api/, '')
  }
};
```

- **`/autenticacao`**: Requisições de login, logout e renovação são repassadas diretamente ao back-end (ex: `/autenticacao/login` → `localhost:9000/autenticacao/login`).
- **`/api`**: Requisições da API têm o prefixo `/api` removido antes de chegar ao back-end (ex: `/api/paciente/consultar` → `localhost:9000/paciente/consultar`).

O proxy é registrado no `angular.json` (serve → options → proxyConfig).

```json
// angular.json -> projects -> sgcmapp -> architect -> serve
"serve": {
  "builder": "@angular/build:dev-server",
  "options": {
    "proxyConfig": "proxy.conf.mjs"
  },
  // ...
},
```

As URLs são configuradas por ambiente.

```typescript
// environment.development.ts (usa proxy, URLs relativas)
export const environment = {
  API_URL: '/api',
  AUTH_URL: '/autenticacao'
};

// environment.ts (produção, URL absoluta)
export const environment = {
  API_URL: 'http://localhost:9000',
  AUTH_URL: 'http://localhost:9000/autenticacao'
};
```

As URLs usadas em produção dependem dos requisitos de implantação do projeto, mas não afetam o ambiente de desenvolvimento.

### Login

O primeiro passo no front-end é implementar o fluxo de login, enviando as credenciais do usuário ao back-end.

#### Serviço de Autenticação

```bash
ng g service compartilhado/seguranca/autenticacao
```

O serviço centraliza a comunicação com o back-end para o recurso de autenticação. O método `login()` envia as credenciais via POST e redireciona o usuário para a página inicial se não ocorrer nenhum erro.

```typescript
import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { environment } from '../../../environments/environment';
import { Usuario } from '../../paginas/usuario/usuario';

@Injectable({ providedIn: 'root' })
export class Autenticacao {
  private http = inject(HttpClient);
  private router = inject(Router);
  private apiUrl = environment.AUTH_URL;

  login(nomeUsuario: string, senha: string): void {
    this.http.post<Usuario>(`${this.apiUrl}/login`, { nomeUsuario, senha }).subscribe({
      complete: () => {
        this.router.navigate(['/']);
      }
    });
  }
}
```

#### Componente de Login

```bash
ng g component paginas/login
```

O componente utiliza um formulário reativo com dois campos (`nomeUsuario` e `senha`), ambos obrigatórios. Ao submeter, as credenciais são enviadas ao serviço de autenticação.

**Classe do compoente:**

```typescript
import { Component, inject } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Autenticacao } from '../../compartilhado/seguranca/autenticacao';

@Component({
  selector: 'app-login',
  imports: [ReactiveFormsModule],
  templateUrl: './login.html',
  styleUrl: './login.scss',
})
export class Login {
  private autenticacao = inject(Autenticacao);

  formLogin = new FormGroup({
    nomeUsuario: new FormControl('', Validators.required),
    senha: new FormControl('', Validators.required),
  });

  login(): void {
    const nomeUsuario = this.formLogin.value.nomeUsuario ?? '';
    const senha = this.formLogin.value.senha ?? '';
    this.autenticacao.login(nomeUsuario, senha);
  }
}
```

**Template:**

```html
<form [formGroup]="formLogin" (submit)="login()">
  <h1><span class="icone">&#128274;</span> Login</h1>
  <div class="grid">
    <label for="nomeUsuario">Usuário</label>
    <input type="text" id="nomeUsuario" formControlName="nomeUsuario">
    <label for="senha">Senha</label>
    <input type="password" id="senha" formControlName="senha">
  </div>
  <input type="submit" value="Login" [disabled]="formLogin.invalid">
</form>
```

**Estilos:**

```scss
:host {
    display: flex;
    height: 100%;
}

form {
    margin: auto;
}

h1 {
    color: #2B5987;
    font-weight: bold;
    margin-bottom: 1em;
    text-align: center;
}
```

O `:host` aplica estilos ao próprio elemento do componente. Com `display: flex` e `height: 100%`, o formulário é centralizado vertical e horizontalmente na página por meio do `margin: auto`.

A rota do componente de login deve ser adicionada ao arquivo de rotas.

```typescript
{ path: 'login', component: Login }
```

#### Exibição Condicional da Interface

Para exibir os dados do usuário autenticado (nome e papel) e controlar a visibilidade da interface, o serviço precisa armazenar as informações do usuário retornadas pelo back-end. Um `signal` permite que o componente principal reaja automaticamente a mudanças no estado de autenticação. O `sessionStorage` garante a persistência dos dados entre recarregamentos da página.

Primeiro, um `signal` e o construtor que recupera os dados do `sessionStorage` são adicionados ao serviço. O construtor é necessário porque, ao recarregar a página, o Angular reinicializa toda a aplicação e os `signals` perdem seus valores. Sem essa recuperação, o usuário apareceria como deslogado após qualquer recarregamento, mesmo que o cookie JWT ainda esteja válido.

```typescript
usuarioAutenticado = signal<Usuario | null>(null);

constructor() {
  const usuario = sessionStorage.getItem('usuario');
  if (usuario) {
    this.usuarioAutenticado.set(JSON.parse(usuario));
  }
}
```

O método `login()` passa a armazenar os dados do usuário no `sessionStorage` e atualizar o `signal`.

```typescript
login(nomeUsuario: string, senha: string): void {
  this.http.post<Usuario>(`${this.apiUrl}/login`, { nomeUsuario, senha }).subscribe({
    next: (usuario) => {
      sessionStorage.setItem('usuario', JSON.stringify(usuario));
      this.usuarioAutenticado.set(usuario);
    },
    complete: () => {
      this.router.navigate(['/']);
    }
  });
}
```

E dois métodos auxiliares permitem verificar o estado de autenticação e o papel do usuário.

```typescript
isUsuarioAutenticado(): boolean {
  return this.usuarioAutenticado() !== null;
}

isAdmin(): boolean {
  return this.usuarioAutenticado()?.papel === 'ROLE_ADMIN';
}
```

> [!NOTE]
> O `sessionStorage` armazena apenas os dados do usuário (nome, papel) durante a sessão do navegador. Não armazena tokens, pois estes ficam nos cookies HttpOnly (inacessíveis ao JavaScript).

Com isso, o componente principal pode exibir a interface condicionalmente. O `app.ts` injeta o serviço de autenticação e expõe os métodos necessários para o template.

```typescript
export class App {
  protected readonly title = signal('SGCM');
  private autenticacao = inject(Autenticacao);

  get usuario() {
    return this.autenticacao.usuarioAutenticado();
  }

  isUsuarioAutenticado(): boolean {
    return this.autenticacao.isUsuarioAutenticado();
  }

  isAdmin(): boolean {
    return this.autenticacao.isAdmin();
  }
}
```

As informações do usuário autenticado são exibidas apenas quando há um usuário logado.

```html
@if (isUsuarioAutenticado()) {
<div id="usuarioInfo">
  <span>Usuário: {{ usuario?.nomeCompleto }} ({{ usuario?.nomeUsuario }})</span>
  <span>Papel: {{ usuario?.papel }}</span>
  <a href="javascript:void(0)" class="botao"><i class="bi bi-box-arrow-right"></i> Logout</a>
</div>
}
```

A navegação também é condicionada à autenticação. Além disso, o método `isAdmin()` verifica se o papel do usuário é `ROLE_ADMIN`, permitindo exibir o menu de configurações apenas para administradores.

```html
@if (isUsuarioAutenticado()) {
<nav>
  <ul>
    <li><a routerLink="/agenda-list">Agenda</a></li>
    <li><a routerLink="/atendimento">Atendimento</a></li>
    <li><a routerLink="/paciente-list">Pacientes</a></li>
    <li><a routerLink="/profissional-list">Profissionais</a></li>
    <li><a routerLink="/convenio-list">Convênios</a></li>
    @if (isAdmin()) {
    <li id="dropdown">
      <a href="javascript:void(0)">
        Configurações
        <span>&#9660;</span>
      </a>
      <div id="dropdown_menu">
        <a routerLink="/config/unidade-list">Unidades</a>
        <a routerLink="/config/especialidade-list">Especialidades</a>
        <a routerLink="/config/usuario-list">Usuários</a>
      </div>
    </li>
    }
  </ul>
</nav>
}
```

### Interceptor de Erros (atualização)

Com a introdução da autenticação, novas respostas de erro passam a ser possíveis (como 401 e 403). O interceptor de erros pode ser atualizado para traduzir esses códigos HTTP em mensagens mais amigáveis para o usuário, usando um mapa que associa cada código a uma mensagem específica.

```typescript
const ERRO_HTTP: Record<number, string> = {
  401: 'Acesso não autorizado: falha na autenticação.',
  403: 'Suas credenciais não permitem acesso a este recurso.',
  404: 'Recurso não encontrado.',
  500: 'Erro interno do servidor.'
}

export const erroInterceptor: HttpInterceptorFn = (req, next) => {
  const notificador = inject(Notificador);
  return next(req).pipe(
    catchError(erro => {
      let mensagemErro = ERRO_HTTP[erro.status] || erro.error?.erros || 'Falha na requisição.';
      [mensagemErro].flat().forEach((mensagem: string) => {
        notificador.enviarNotificacaoErro(mensagem);
      });
      return throwError(() => erro);
    })
  );
};
```

### Logout

Para completar o ciclo de autenticação, o método `logout()` é adicionado ao serviço.

```typescript
logout(): void {
  this.http.post<void>(`${this.apiUrl}/logout`, null).subscribe();
  sessionStorage.removeItem('usuario');
  this.usuarioAutenticado.set(null);
  this.router.navigate(['/login']);
}
```

O logout envia uma requisição ao back-end (que invalida o cookie/token no servidor), limpa os dados do `sessionStorage`, reseta o `signal` e redireciona o usuário para a página de login.

No componente principal, o método `logout()` deve ser vinculado ao botão já existente no template.

**app.ts:**

```typescript
logout(): void {
  this.autenticacao.logout();
}
```

**app.html:**

```html
<a href="javascript:void(0)" class="botao" (click)="logout()"><i class="bi bi-box-arrow-right"></i> Logout</a>
```

### Renovação de Token

Tokens JWT possuem um tempo de expiração. Quando o token expira, as requisições passam a retornar 401. Para evitar que o usuário precise fazer login novamente, o back-end suporta a renovação do token de acesso por meio de um token de renovação (*refresh token*), o que é uma operação comum neste tipo de autenticação.

Existem diversas estratégias para renovar o token de acesso no front-end. Uma delas é renovar preventivamente dentro de um intervalo de tempo (antes que o token expire). Outra, que será utilizada aqui, é tentar renovar o token quando uma requisição falhar com 401, ou seja, somente quando o acesso for negado por token expirado.

Primeiro, o método `renovarToken()` deve ser adicionado ao serviço de autenticação.

```typescript
renovarToken(): Observable<void> {
  return this.http.post<void>(`${this.apiUrl}/renovar`, null);
}
```

#### Interceptor de Autenticação

A lógica de renovação será implementada em um interceptor. Esse interceptor também resolve o envio de cookies em requisições cross-origin.

```bash
ng g interceptor compartilhado/interceptor/autenticacao
```

Em desenvolvimento, o proxy do Angular (`proxy.conf.mjs`) redireciona as requisições para o back-end, fazendo com que, do ponto de vista do navegador, tudo seja *same-origin*. Nesse cenário, os cookies (que contêm o JWT) são enviados automaticamente, sem configuração adicional.

Porém, em um ambiente de produção, é comum que front-end e back-end estejam em origens diferentes (por exemplo, `https://app.meusite.com` e `https://api.meusite.com`). Nesse cenário *cross-origin*, o navegador **não envia** cookies automaticamente. Para que os cookies sejam incluídos nas requisições, duas configurações são necessárias.

1. No front-end, adicionar `withCredentials: true` às requisições HTTP.
2. No back-end, configurar o CORS com `allowCredentials: true` e especificar as origens permitidas.

O interceptor a seguir resolve ambos os cenários (same-origin e cross-origin) e implementa a lógica de renovação de token.

```typescript
import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { catchError, switchMap, throwError } from 'rxjs';
import { Autenticacao } from '../seguranca/autenticacao';

export const autenticacaoInterceptor: HttpInterceptorFn = (req, next) => {
  const autenticacao = inject(Autenticacao);
  const reqComCredenciais = req.clone({ withCredentials: true });

  return next(reqComCredenciais).pipe(
    catchError((erro) => {
      const path = new URL(req.url, window.location.origin).pathname;
      if (erro.status === 401 && !path.startsWith('/autenticacao')) {
        return autenticacao.renovarToken().pipe(
          switchMap(() => next(reqComCredenciais)),
          catchError(() => {
            autenticacao.logout();
            return throwError(() => erro);
          })
        );
      }
      return throwError(() => erro);
    })
  );
};
```

**Fluxo de renovação:**

1. Requisição original retorna 401 (token expirado).
2. Se não for rota `/autenticacao`, tenta renovar o token (`POST /autenticacao/renovar`).
3. Se a renovação funcionar, repete a requisição original com `switchMap`.
4. Se a renovação falhar, faz logout e propaga o erro.

A verificação `!path.startsWith('/autenticacao')` evita um loop infinito. Se a renovação em si retornar 401, o interceptor não tenta renovar novamente. O erro 401 só chega ao interceptor de erros se a renovação falhou.

> [!NOTE]
> A opção `withCredentials: true` não causa problemas em requisições same-origin (como no ambiente de desenvolvimento com proxy). Ela simplesmente não tem efeito nesse caso, pois os cookies já são enviados por padrão. Isso permite usar o mesmo interceptor em ambos os ambientes.

O interceptor é registrado no `app.config.ts`:

```typescript
export const appConfig: ApplicationConfig = {
  providers: [
    provideRouter(routes),
    provideHttpClient(withInterceptors([
      erroInterceptor,
      autenticacaoInterceptor
    ])),
  ],
};
```

A ordem de registro importa. Na resposta, os interceptors são executados na ordem inversa: o `autenticacaoInterceptor` processa primeiro, e depois o `erroInterceptor`.

#### Interceptor de Erros (renovação silenciosa)

Com a renovação de token, o interceptor de erros precisa ser atualizado para não exibir notificações durante tentativas de renovação (que são tratadas silenciosamente pelo interceptor de autenticação).

```typescript
export const erroInterceptor: HttpInterceptorFn = (req, next) => {
  const notificador = inject(Notificador);
  return next(req).pipe(
    catchError((erro) => {
      const path = new URL(req.url, window.location.origin).pathname;
      if (!path.startsWith('/autenticacao/renovar')) {
        let mensagemErro = ERRO_HTTP[erro.status] || erro.error?.erros || 'Falha na requisição.';
        [mensagemErro].flat().forEach((mensagem: string) => {
          notificador.enviarNotificacaoErro(mensagem);
        });
      }
      return throwError(() => erro);
    })
  );
};
```

A verificação `!path.startsWith('/autenticacao/renovar')` evita exibir notificações de erro quando a renovação falha, já que o interceptor de autenticação cuida de fazer o logout nesse caso.

### Controle de Acesso por Rotas

Até agora, a autenticação protege apenas a comunicação com o back-end: requisições sem token válido são rejeitadas. Porém, nada impede que um usuário não autenticado navegue diretamente para uma rota protegida (digitando a URL, por exemplo), visualizando a interface mesmo sem dados. Da mesma forma, um usuário autenticado sem permissão poderia acessar uma rota que exige um perfil específico.

Para resolver isso, o Angular oferece *Route Guards*, que consistem em funções que são executadas antes de ativar uma rota e podem permitir ou bloquear o acesso, redirecionando o usuário quando necessário.

| Tipo | Descrição |
| --- | --- |
| `canActivate` | Controla se uma rota pode ser acessada |
| `canActivateChild` | Controla se uma rota "filha" pode ser acessada |
| `canDeactivate` | Controla se o usuário pode sair de uma rota |
| `canMatch` | Controla se uma rota pode ser carregada (útil para lazy loading) |

> [!TIP]
> Exemplos de uso: <https://v21.angular.dev/guide/routing/route-guards>

#### Implementação

Um guard funcional recebe os parâmetros `route` e `state`, e retorna `boolean`.

```typescript
import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { Autenticacao } from './autenticacao';

export const autenticacaoGuard: CanActivateFn = (route, state) => {
  const autenticacao = inject(Autenticacao);
  const router = inject(Router);

  if (!autenticacao.isUsuarioAutenticado()) {
    router.navigate(['/login']);
    return false;
  }

  const papelExigido = route.data['papel'];
  const papelUsuario = autenticacao.usuarioAutenticado()?.papel;
  if (papelExigido && papelExigido != papelUsuario) {
    return false;
  }

  return true;
};
```

O guard verifica duas condições:

1. **Autenticação**: Se o usuário não está autenticado, redireciona para `/login`.
2. **Autorização**: Se a rota exige um papel específico e o usuário não o possui, o acesso à rota é negado.

Nos demais casos, o guard retorna `true` e a rota é ativada.

#### Configuração das Rotas

O guard é aplicado nas rotas por meio da propriedade `canActivate`. Rotas filhas herdam o guard do pai.

```typescript
export const routes: Routes = [
  // Rotas protegidas (exigem autenticação)
  { path: '', canActivate: [autenticacaoGuard], children: [
    { path: 'agenda-list', component: AgendaList },
    { path: 'agenda-form', component: AgendaForm },
    { path: 'atendimento', component: AtendimentoList },
    { path: 'convenio-list', component: ConvenioList },
    { path: 'convenio-form', component: ConvenioForm },
    { path: 'paciente-list', component: PacienteList },
    { path: 'paciente-form', component: PacienteForm },
    { path: 'profissional-list', component: ProfissionalList },
    { path: 'profissional-form', component: ProfissionalForm },
    // Rotas restritas o perfil 'ADMIN'
    { path: 'config', canActivate: [autenticacaoGuard], data: { papel: 'ROLE_ADMIN' }, children: [
      { path: 'especialidade-list', component: EspecialidadeList },
      { path: 'especialidade-form', component: EspecialidadeForm },
      { path: 'unidade-list', component: UnidadeList },
      { path: 'unidade-form', component: UnidadeForm },
      { path: 'usuario-list', component: UsuarioList },
      { path: 'usuario-form', component: UsuarioForm },
    ] },
  ] },
  // Rotas públicas (fora do grupo protegido)
  { path: 'login', component: Login },
];
```

A propriedade `data` permite passar metadados para a rota, acessíveis no guard via `route.data`. No exemplo, `data: { papel: 'ROLE_ADMIN' }` indica que apenas administradores podem acessar as rotas de configuração.

> [!TIP]
> A rota `login` fica **fora** do grupo protegido, caso contrário o guard bloquearia o acesso à própria página de login, criando um loop de redirecionamento.
