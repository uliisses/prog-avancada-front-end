package br.ufac.sgcmapi.atendimento;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeanMapping;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(componentModel = "spring")
public interface AtendimentoMapper {
    @Mapping(target = "profissional_id", source = "profissional.id")
    @Mapping(target = "profissional_nome", source = "profissional.nome")
    @Mapping(target = "unidade_nome", source = "profissional.unidade.nome")
    @Mapping(target = "convenio_id", source = "convenio.id")
    @Mapping(target = "convenio_nome", source = "convenio.nome")
    @Mapping(target = "paciente_id", source = "paciente.id")
    @Mapping(target = "paciente_nome", source = "paciente.nome")
    AtendimentoDto toDto(Atendimento atendimento);

    @InheritInverseConfiguration
    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    @Mapping(target = "observacoes", ignore = true)
    Atendimento toEntity(AtendimentoDto dto);

    @AfterMapping
    default void mapConvenio(@MappingTarget Atendimento atendimento, AtendimentoDto dto) {
        if (dto.convenio_id() == null) {
            atendimento.setConvenio(null);
        }
    }
}
