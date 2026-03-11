package school.sptech.crudh2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import school.sptech.crudh2.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
