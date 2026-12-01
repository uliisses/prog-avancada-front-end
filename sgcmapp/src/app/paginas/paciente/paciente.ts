export type Sexo = 'M' | 'F';

export type GrupoSanguineo = 'A_POSITIVO' | 'A_NEGATIVO' | 'B_POSITIVO' | 'B_NEGATIVO' | 'AB_POSITIVO' | 'AB_NEGATIVO' | 'O_POSITIVO' | 'O_NEGATIVO';

export type Paciente = {
  id: number;
  nome: string;
  email: string | null;
  telefone: string;
  dataNascimento: string;
  grupoSanguineo: GrupoSanguineo | null;
  sexo: Sexo;
  cep: string | null;
  cidade: string | null;
  estado: string | null;
  endereco: string | null;
}
