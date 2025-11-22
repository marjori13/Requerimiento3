package com.example.Requerimiento.mapper;



import com.example.Requerimiento.dto.EstadoDTO;
import com.example.Requerimiento.entity.Estado;
import com.example.Requerimiento.mapper.base.BaseMapper;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface EstadoMapper extends BaseMapper<Estado, EstadoDTO> {
}

