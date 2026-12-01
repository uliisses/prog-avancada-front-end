import { Component, inject, OnInit, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { BarraComandos } from '../../../compartilhado/componentes/barra-comandos/barra-comandos';
import { Usuario } from '../usuario';
import { UsuarioApi } from '../usuario-api';

@Component({
  selector: 'app-usuario-list',
  imports: [BarraComandos, RouterLink],
  templateUrl: './usuario-list.html',
  styles: ``,
})
export class UsuarioList implements OnInit {
  private servico = inject(UsuarioApi);

  registros = signal<Usuario[]>([]);

  ngOnInit(): void {
    this.consultar();
  }

  consultar(termoBusca?: string): void {
    this.servico.consultar(termoBusca).subscribe({
      next: resposta => this.registros.set(resposta.content)
    });
  }

  remover(id: number): void {
    if (confirm('Confirma exclusão do registro?')) {
      this.servico.remover(id).subscribe({
        complete: () => {
          alert('Registro excluído com sucesso.');
          this.consultar();
        }
      });
    }
  }
}
