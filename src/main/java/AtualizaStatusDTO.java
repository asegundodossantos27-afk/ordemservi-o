
import br.dev.anacarol.OSApiApplication.domain.model.StatusOrdemServico;
import jakarta.validation.constraints.NotNull;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */

/**
 *
 * @author sesi3dia
 */
public record AtualizaStatusDTO (
        @NotNull (message = "Status é obrigatório")
      StatusOrdemServico status
        ) {}

        

