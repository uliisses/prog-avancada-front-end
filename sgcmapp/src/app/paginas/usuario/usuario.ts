export type Papel = 'ADMIN' | 'ATENDENTE';

export type Usuario = {
  id: number;
  nomeCompleto: string | null;
  nomeUsuario: string;
  senha: string;
  papel: Papel;
  ativo: boolean;
}
