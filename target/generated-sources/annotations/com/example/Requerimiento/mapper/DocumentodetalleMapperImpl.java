package com.example.Requerimiento.mapper;

import com.example.Requerimiento.dto.DocumentodetalleDTO;
import com.example.Requerimiento.entity.Detalle;
import com.example.Requerimiento.entity.Documentodetalle;
import com.example.Requerimiento.entity.Estado;
import com.example.Requerimiento.entity.Tipodocumento;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-21T01:51:16-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class DocumentodetalleMapperImpl implements DocumentodetalleMapper {

    @Override
    public DocumentodetalleDTO toDTO(Documentodetalle documentoDetalle) {
        if ( documentoDetalle == null ) {
            return null;
        }

        DocumentodetalleDTO.DocumentodetalleDTOBuilder documentodetalleDTO = DocumentodetalleDTO.builder();

        documentodetalleDTO.tipoDocumentoId( documentoDetalleTipoDocumentoId( documentoDetalle ) );
        documentodetalleDTO.detalleId( documentoDetalleDetalleId( documentoDetalle ) );
        documentodetalleDTO.estadoId( documentoDetalleEstadoId( documentoDetalle ) );
        documentodetalleDTO.id( documentoDetalle.getId() );
        documentodetalleDTO.observacion( documentoDetalle.getObservacion() );
        documentodetalleDTO.url1( documentoDetalle.getUrl1() );
        documentodetalleDTO.fecha1( documentoDetalle.getFecha1() );
        documentodetalleDTO.url2( documentoDetalle.getUrl2() );
        documentodetalleDTO.fecha2( documentoDetalle.getFecha2() );

        return documentodetalleDTO.build();
    }

    @Override
    public Documentodetalle toEntity(DocumentodetalleDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Documentodetalle.DocumentodetalleBuilder documentodetalle = Documentodetalle.builder();

        documentodetalle.tipoDocumento( documentodetalleDTOToTipodocumento( dto ) );
        documentodetalle.detalle( documentodetalleDTOToDetalle( dto ) );
        documentodetalle.estado( documentodetalleDTOToEstado( dto ) );
        documentodetalle.id( dto.getId() );
        documentodetalle.observacion( dto.getObservacion() );
        documentodetalle.url1( dto.getUrl1() );
        documentodetalle.fecha1( dto.getFecha1() );
        documentodetalle.url2( dto.getUrl2() );
        documentodetalle.fecha2( dto.getFecha2() );

        return documentodetalle.build();
    }

    @Override
    public List<DocumentodetalleDTO> toDTOs(List<Documentodetalle> list) {
        if ( list == null ) {
            return null;
        }

        List<DocumentodetalleDTO> list1 = new ArrayList<DocumentodetalleDTO>( list.size() );
        for ( Documentodetalle documentodetalle : list ) {
            list1.add( toDTO( documentodetalle ) );
        }

        return list1;
    }

    private Long documentoDetalleTipoDocumentoId(Documentodetalle documentodetalle) {
        if ( documentodetalle == null ) {
            return null;
        }
        Tipodocumento tipoDocumento = documentodetalle.getTipoDocumento();
        if ( tipoDocumento == null ) {
            return null;
        }
        Long id = tipoDocumento.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long documentoDetalleDetalleId(Documentodetalle documentodetalle) {
        if ( documentodetalle == null ) {
            return null;
        }
        Detalle detalle = documentodetalle.getDetalle();
        if ( detalle == null ) {
            return null;
        }
        Long id = detalle.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long documentoDetalleEstadoId(Documentodetalle documentodetalle) {
        if ( documentodetalle == null ) {
            return null;
        }
        Estado estado = documentodetalle.getEstado();
        if ( estado == null ) {
            return null;
        }
        Long id = estado.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected Tipodocumento documentodetalleDTOToTipodocumento(DocumentodetalleDTO documentodetalleDTO) {
        if ( documentodetalleDTO == null ) {
            return null;
        }

        Tipodocumento.TipodocumentoBuilder tipodocumento = Tipodocumento.builder();

        tipodocumento.id( documentodetalleDTO.getTipoDocumentoId() );

        return tipodocumento.build();
    }

    protected Detalle documentodetalleDTOToDetalle(DocumentodetalleDTO documentodetalleDTO) {
        if ( documentodetalleDTO == null ) {
            return null;
        }

        Detalle.DetalleBuilder detalle = Detalle.builder();

        detalle.id( documentodetalleDTO.getDetalleId() );

        return detalle.build();
    }

    protected Estado documentodetalleDTOToEstado(DocumentodetalleDTO documentodetalleDTO) {
        if ( documentodetalleDTO == null ) {
            return null;
        }

        Estado.EstadoBuilder estado = Estado.builder();

        estado.id( documentodetalleDTO.getEstadoId() );

        return estado.build();
    }
}
