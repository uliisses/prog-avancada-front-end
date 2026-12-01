export type Papel = 'ROLE_ADMIN' | 'ROLE_ATENDENTE';

export type Usuario = {
  id: number;
  nomeCompleto: string | null;
  nomeUsuario: string;
  senha: string;
  papel: Papel;
  ativo: boolean;
}
