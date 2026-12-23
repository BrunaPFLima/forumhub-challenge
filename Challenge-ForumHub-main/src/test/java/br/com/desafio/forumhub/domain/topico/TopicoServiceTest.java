package br.com.desafio.forumhub.domain.topico;

import br.com.desafio.forumhub.domain.curso.Curso;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import br.com.desafio.forumhub.domain.curso.CursoRepository;
import br.com.desafio.forumhub.domain.usuario.UsuarioRepository;
import java.util.Optional;
import br.com.desafio.forumhub.domain.usuario.Usuario;

@ExtendWith(MockitoExtension.class)
class TopicoServiceTest {

    @Mock TopicoRepository topicoRepository;
    @Mock UsuarioRepository usuarioRepository;
    @Mock CursoRepository cursoRepository;
    @InjectMocks TopicoService service;
    
    @Test
    void naoDeletaTopicoInexistente() {
        when(topicoRepository.existsById(1L)).thenReturn(false);

        assertThrows(RuntimeException.class,
                () -> service.deletarTopico(1L));
        verify(topicoRepository, never()).deleteById(1L);
    }


    @Test
    void deletaTopicoExistente() {
        // 1. o banco diz que o tópico 1 existe
        when (topicoRepository.existsById(1L)).thenReturn(true);

        // 2. mande deletar o tópico 1
             service.deletarTopico(1L);


        // 3. confira que o deleteById foi chamado uma vez
        verify(topicoRepository, times(1)).deleteById(1L);
    }

    @Test
    void naoCriaTopicoSemUsuario() {
        var dados = new DadosCadastroTopico("Titulo", "Mensagem", null, null, 1L, 1L);

        // 1. o usuário 1 não existe
        when(usuarioRepository.findById(1L)).thenReturn(Optional.empty());

        // 2. criar o tópico tem que dar IllegalArgumentException
        assertThrows(IllegalArgumentException.class,
        () -> service.criarTopico(dados));

        // 3. o tópico nunca é salvo
        verify(topicoRepository, never()).save(any());
    }

    @Test
    void naoCriaTopicoSemCurso() {
        var dados = new DadosCadastroTopico("Titulo", "Mensagem", null, null, 1L, 1L);

        // 1. o usuário existe
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(mock(Usuario.class)));

        // 2. o curso não existe
        when(cursoRepository.findById(1L)).thenReturn(Optional.empty());

        // 3. criar tem que dar erro
        assertThrows(IllegalArgumentException.class,
                () -> service.criarTopico(dados));

        // 4. nunca salva
        verify(topicoRepository, never()).save(any());
    }
    @Test
    void criaTopicoComSucesso() {
        var dados = new DadosCadastroTopico("Titulo", "Mensagem", null, null, 1L, 1L);

        // faz de conta: usuário e curso existem
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(mock(Usuario.class)));
        when(cursoRepository.findById(1L)).thenReturn(Optional.of(mock(Curso.class)));

        // tenta: criar o tópico
        service.criarTopico(dados);

        // confere: salvou uma vez
        verify(topicoRepository, times(1)).save(any());
    }

}