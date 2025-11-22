package com.example.Requerimiento.mapper;


import com.example.Requerimiento.dto.ChoferDTO;
import com.example.Requerimiento.entity.Chofer;
import com.example.Requerimiento.mapper.base.BaseMapper;


import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface ChoferMapper  extends BaseMapper<Chofer, ChoferDTO> {
}

