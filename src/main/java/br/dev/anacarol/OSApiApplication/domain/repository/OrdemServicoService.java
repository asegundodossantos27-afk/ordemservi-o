/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.dev.anacarol.OSApiApplication.domain.repository;

import br.dev.anacarol.OSApiApplication.domain.model.OrdemServico;
import br.dev.anacarol.OSApiApplication.domain.model.StatusOrdemServico;
import br.eti.anacarol.OSApiApplication.domain.exception.DomainException;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author sesi3dia
 */
@Service
public class OrdemServicoService {
    @Autowired
private OrdemServicoRepository ordemServicoRepository;

public OrdemServico criar(OrdemServico ordemServico) {
    ordemServico.setStatus(StatusOrdemServico.ABERTA);
    ordemServico.setDataAbertura(LocalDateTime.now());

    return ordemServicoRepository.save(ordemServico);
}
public Optional<OrdemServico> atualizaStatus(Long ordemServicoID, StatusOrdemServico status) {

    Optional<OrdemServico> optOrdemServico = ordemServicoRepository.findById(ordemServicoID);
    if (optOrdemServico.isPresent()) {

        OrdemServico ordemServico = optOrdemServico.get();

        // Verifica se ordem está ABERTA.
        if (ordemServico.getStatus() == StatusOrdemServico.ABERTA
            && status != StatusOrdemServico.ABERTA) {

            ordemServico.setStatus(status);
            ordemServico.setDataFinalizacao(LocalDateTime.now());
            ordemServicoRepository.save(ordemServico);
            return Optional.of(ordemServico);

        } else {
            // Ops.. ordem FINALIZADA ou CANCELADA. Não alterar.
            return Optional.empty();
        }

    } else {
        // Lança exception se ID não encontrado.
        throw new DomainException("Não existe OS com o id " + ordemServicoID);
    }
}
public void remover (Long Id) {
    ordemServicoRepository.deleteById(Id);
}
  public OrdemServico buscar(Long id) {
    return ordemServicoRepository.findById(id).orElse(null);
}
public Optional<OrdemServico> updateStatus(Long ordemServicoId, StatusOrdemServico status) {

    Optional<OrdemServico> optOrdemServico = ordemServicoRepository.findById(ordemServicoId);

    if (optOrdemServico.isPresent()) {

        OrdemServico ordemServico = optOrdemServico.get();

        // Check if it must remain OPEN.
        if (ordemServico.getStatus() == StatusOrdemServico.ABERTA
                && status != StatusOrdemServico.ABERTA) {

            ordemServico.setStatus(status);
            ordemServico.setDataFinalizacao(LocalDateTime.now());
            ordemServicoRepository.save(ordemServico);

            return Optional.of(ordemServico);

        } else {
            // Oops... order is FINISHED or CANCELED. Do not change.
            return Optional.empty();
        }

    } else {
        // Throw exception if ID not found
        throw new DomainException("No service order exists with id " + ordemServicoId);
    }
}
}
