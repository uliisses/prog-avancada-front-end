export type Status = 'CANCELADO' | 'AGENDADO' | 'CONFIRMADO' | 'CHEGADA' | 'ATENDIMENTO' | 'ENCERRADO';

export type Atendimento = {
  id: number;
  data: string;
  hora: string;
  status: Status;
  convenio_id: number | null;
  convenio_nome: string | null;
  paciente_id: number;
  paciente_nome: string;
  profissional_id: number;
  profissional_nome: string;
  unidade_nome: string;
}
