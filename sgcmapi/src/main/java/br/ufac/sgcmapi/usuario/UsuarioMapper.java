package br.ufac.sgcmapi.usuario;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    @Mapping(target = "senha", ignore = true)
    UsuarioDto toDto(Usuario usuario);

    Usuario toEntity(UsuarioDto dto);
}
