package br.dev.anacarol.OSApiApplication.domain.repository;


import br.dev.anacarol.OSApiApplication.domain.model.Cliente;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author sesi3dia
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente,Long > {
    List<Cliente> findByNome(String nome);
    List<Cliente> findyByNomeContaining (String nome);
    Cliente findByEmail (String email);
}
