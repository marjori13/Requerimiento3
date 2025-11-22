package com.example.Requerimiento.mapper;


import com.example.Requerimiento.dto.TipodocumentoDTO;
import com.example.Requerimiento.entity.Tipodocumento;
import com.example.Requerimiento.mapper.base.BaseMapper;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface TipodocumentoMapper extends BaseMapper<Tipodocumento, TipodocumentoDTO> {
}

