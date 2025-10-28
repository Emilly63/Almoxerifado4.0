package com.example.demo.controle;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entidade.movimentacao;
import com.example.demo.entidade.movimentacao.TipoMovimentacao;
import com.example.demo.servico.MovimentacaoService;

// ... (Outros imports)

@RestController
@RequestMapping("/api/movimentacoes") // Exemplo de path base
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    // Injeção de dependência (Constructor Injection)
    public MovimentacaoController(MovimentacaoService movimentacaoService) {
        this.movimentacaoService = movimentacaoService;
    }

    // ... (Seu método buscarPorTipo está OK)
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<movimentacao>> buscarPorTipo(@PathVariable TipoMovimentacao tipo) {
        return ResponseEntity.ok(movimentacaoService.buscarPorTipo(tipo));
    }

    // **********************************************
    // 1. CORREÇÃO DO ERRO 'buscarPorData(String) is not applicable...'
    // Recebe a data como String, converte no Controller e passa LocalDateTime para o Service.
    // **********************************************
    @GetMapping("/data")
    public ResponseEntity<?> buscarPorData(@RequestParam("data") String data) {
        try {
            // A conversão de String para LocalDateTime é feita AQUI, no Controller.
            LocalDateTime dataConvertida = LocalDateTime.parse(data);

            // Agora chamamos o Service passando o tipo correto: LocalDateTime
            List<movimentacao> movimentacoes = movimentacaoService.buscarPorData(dataConvertida);

            return ResponseEntity.ok(movimentacoes);

        } catch (DateTimeParseException e) {
            // Trata o erro se o formato da data for inválido.
            return ResponseEntity.badRequest()
                                 .body("Formato de data inválido! Use o formato: YYYY-MM-DDTHH:MM:SS (Ex: 2025-10-27T16:49:47)");
        }
    }

    @GetMapping("/Instrutor/{idInstrutor}")
    public ResponseEntity<List<movimentacao>> buscarPorInstrutor(@PathVariable Long idInstrutor) {
        // Presume que o Service tem o método que recebe um 'Long'
        return ResponseEntity.ok(movimentacaoService.buscarPorInstrutor(idInstrutor));
    }
    
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        movimentacaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}