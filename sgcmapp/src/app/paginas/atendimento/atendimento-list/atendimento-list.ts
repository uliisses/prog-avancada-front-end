import { DatePipe, SlicePipe, NgClass } from '@angular/common';
import { Component, inject, OnInit, signal } from '@angular/core';
import { Atendimento, Status } from '../atendimento';
import { BarraComandos } from '../../../compartilhado/componentes/barra-comandos/barra-comandos';
import { AtendimentoApi } from '../atendimento-api';

@Component({
  selector: 'app-atendimento-list',
  imports: [DatePipe, SlicePipe, NgClass, BarraComandos],
  templateUrl: './atendimento-list.html',
  styles: `
    ::ng-deep div#comandos a.botao { visibility: hidden; }
  `,
})
export class AtendimentoList implements OnInit {
  private servico = inject(AtendimentoApi);

  registros = signal<Atendimento[]>([]);

  ngOnInit(): void {
    this.consultar();
  }

  consultar(termoBusca?: string): void {
    const status: Status[] = ['CHEGADA', 'ATENDIMENTO'];
    this.servico.consultar(termoBusca, status).subscribe({
      next: resposta => this.registros.set(resposta.content)
    });
  }

  atualizarStatus(id: number): void {
    if (confirm('Confirma alteração no status do atendimento?')) {
      this.servico.atualizarStatus(id).subscribe({
        next: status => alert(`Novo status: ${status}`),
        complete: () => this.consultar()
      });
    }
  }
}
