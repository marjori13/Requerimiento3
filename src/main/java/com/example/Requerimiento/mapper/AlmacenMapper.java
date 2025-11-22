package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.AlmacenDTO;
import com.example.Requerimiento.entity.Almacen;
import com.example.Requerimiento.mapper.base.BaseMapper;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface AlmacenMapper extends BaseMapper<Almacen, AlmacenDTO> {
}

