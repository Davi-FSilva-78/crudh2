package school.sptech.crudh2.controller;

import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import school.sptech.crudh2.NovoProduto;
import school.sptech.crudh2.entity.Produto;
import school.sptech.crudh2.repository.ProdutoRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    //Injeção de dependência
    private final ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

//    @Autowired
//    private ProdutoRepository repository;

    @GetMapping
    public ResponseEntity<List<Produto>> getProduto () {
        List<Produto> produtos = produtoRepository.findAll();
        if (produtos.isEmpty()) {
            return ResponseEntity.status(204).build();
        }

        return ResponseEntity.status(200).body(produtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> getProdutoPorId (@PathVariable Long id) {
        Optional <Produto> produtoOpt = produtoRepository.findById(id);
        if (produtoOpt.isEmpty()) {
            return ResponseEntity.status(404).build();
        }

        Produto produto = produtoOpt.get();
        return ResponseEntity.status(200).body(produto);

    }

    @PostMapping
    public ResponseEntity<Produto> criarProduto(@RequestBody NovoProduto novoProduto) {
        if (novoProduto.getNome() == null || novoProduto.getNome().isBlank()) {
            return ResponseEntity.status(400).build();
        }

        System.out.println(novoProduto.toString());

        Produto produto = new Produto();

        produto.setNome(novoProduto.getNome());
        produto.setPreco(novoProduto.getPreco());
        produto.setEstoque(novoProduto.getEstoque());

        Produto produtoSalvo = produtoRepository.save(produto);
        return ResponseEntity.status(201).body(produtoSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizarProduto (@PathVariable Long id, @RequestBody Produto produto) {
        Boolean existsById = produtoRepository.existsById(id);
        if (!existsById) {
            return ResponseEntity.status(404).build();
        }

        produto.setId(id);
        Produto produtoSalvo = produtoRepository.save(produto);
        return ResponseEntity.status(200).body(produtoSalvo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto (@PathVariable Long id) {
        Boolean existsById = produtoRepository.existsById(id);
        if (!existsById) {
            return ResponseEntity.status(404).build();
        }

        produtoRepository.deleteById(id);
        return ResponseEntity.status(200).build();
    }

}
