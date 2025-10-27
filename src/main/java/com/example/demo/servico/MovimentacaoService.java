package com.example.demo.servico;
//Nao e tao dificil kakkkkk pq ele pega o modelo dos outros servico ai ele ja preenche automaticamente entendeu? kakkkakkaka agr vamos para o api :(

//nu KKKKKKKKKKKKK peguei peguei
import java.util.List;
import com.example.demo.entidade.movimentacao;
import com.example.demo.repository.MovimentacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;

    @Autowired
    public MovimentacaoService(MovimentacaoRepository movimentacaoRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
    }

    public List<movimentacao> listarTodas() {
        return movimentacaoRepository.findAll();
    }

    public Optional<movimentacao> buscarPorId(Integer id) {
        return movimentacaoRepository.findById(id);
    }

    public movimentacao salvar(movimentacao mov) {
        return movimentacaoRepository.save(mov);
    }

    public movimentacao atualizar(Integer id, movimentacao dadosAtualizados) {
        return movimentacaoRepository.findById(id)
                .map(mov -> {
                    mov.setTipo(dadosAtualizados.getTipo());
                    mov.setData_hora(dadosAtualizados.getData_hora()); //que isso gent
                    mov.setInsumo(dadosAtualizados.getInsumo()); //aaaaaaaaaaaaaaaaaa estranho vou alterar algumas coisas aqui
                    mov.setInstrutor(dadosAtualizados.getInstrutor());
                    return movimentacaoRepository.save(mov);
                })
                .orElseThrow(() -> new RuntimeException("Movimentação não encontrada"));
    }

    public void deletar(Integer id) {
        movimentacaoRepository.deleteById(id);
    }

    public List<movimentacao> buscarPorInstrutor(Long idInstrutor) {
        return movimentacaoRepository.findByInstrutores_Id_instrutores(idInstrutor);
    }

    public List<movimentacao> buscarPorInsumo(Long idInsumo) {
        return movimentacaoRepository.findByInsumo_Id_Insumo(idInsumo);
    }

    public List<movimentacao> buscarPorTipo(movimentacao.TipoMovimentacao tipo) {
        return movimentacaoRepository.findByTipo(tipo);
    }
}