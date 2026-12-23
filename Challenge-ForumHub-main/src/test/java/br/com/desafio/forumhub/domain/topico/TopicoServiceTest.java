package br.com.desafio.forumhub.domain.topico;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TopicoServiceTest {

    @Mock TopicoRepository topicoRepository;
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
}