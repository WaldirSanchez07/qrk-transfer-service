package pe.qrk.transfer.in.web.own.controller;

import jakarta.validation.Valid;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import pe.qrk.transfer.core.in.own.port.ExecuteQueryMovementsInPort;
import pe.qrk.transfer.core.in.own.port.ExecuteTransferInPort;
import pe.qrk.transfer.in.web.own.dto.TransferOwnRequestDto;
import pe.qrk.transfer.in.web.own.mapper.TransferOwnWebMapper;

@Path("/api/v1/transfer/own")
@RequiredArgsConstructor
public class TransferOwnController {
    private final ExecuteTransferInPort executeTransferInPort;
    private final ExecuteQueryMovementsInPort executeQueryMovementsInPort;
    private final TransferOwnWebMapper transferOwnWebMapper;

    @POST
    @Path("/process")
    public Response withdrawal(@Valid TransferOwnRequestDto request) {
        return Response
                .ok(executeTransferInPort.execute(transferOwnWebMapper.map(request)))
                .build();
    }

    @POST
    @Path("/movements")
    public Response movements(@QueryParam(value = "account") String account) {
        return Response
                .ok(executeQueryMovementsInPort.execute(account))
                .build();
    }

}
