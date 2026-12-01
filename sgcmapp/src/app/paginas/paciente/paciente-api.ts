import { HttpClient, HttpParams } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { environment } from '../../../environments/environment';
import { Observable } from 'rxjs';
import { Paciente } from './paciente';
import { RespostaRequisicao } from '../../compartilhado/resposta-requisicao';

@Injectable({
  providedIn: 'root',
})
export class PacienteApi {
  private http = inject(HttpClient);
  private apiUrl = `${environment.API_URL}/paciente`;

  consultar(termoBusca?: string): Observable<RespostaRequisicao<Paciente>> {
    let url = `${this.apiUrl}/consultar`;
    let parametros = new HttpParams();

    if (termoBusca) {
      parametros = parametros.set('termoBusca', termoBusca);
    }
    parametros = parametros.set('paginado', 'false');

    return this.http.get<RespostaRequisicao<Paciente>>(url, { params: parametros });
  }

  consultarPorId(id: number): Observable<Paciente> {
    let url = `${this.apiUrl}/consultar/${id}`;
    return this.http.get<Paciente>(url);
  }

  salvar(objeto: Paciente): Observable<number | void> {
    let url = `${this.apiUrl}`;
    if (objeto.id) {
      url += '/atualizar';
      return this.http.put<void>(url, objeto);
    } else {
      url += '/inserir';
      return this.http.post<number>(url, objeto);
    }
  }

  remover(id: number): Observable<void> {
    let url = `${this.apiUrl}/remover/${id}`;
    return this.http.delete<void>(url);
  }
}
