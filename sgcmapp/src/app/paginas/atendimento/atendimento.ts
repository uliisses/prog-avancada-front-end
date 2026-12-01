import { Convenio } from '../convenio/convenio';
import { Paciente } from '../paciente/paciente';
import { Profissional } from '../profissional/profissional';

export type Status = 'CANCELADO' | 'AGENDADO' | 'CONFIRMADO' | 'CHEGADA' | 'ATENDIMENTO' | 'ENCERRADO';

export type Atendimento = {
  id: number;
  data: string;
  hora: string;
  status: Status;
  convenio: Convenio | null;
  paciente: Paciente;
  profissional: Profissional;
}
