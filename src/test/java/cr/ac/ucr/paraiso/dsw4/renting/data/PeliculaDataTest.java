package cr.ac.ucr.paraiso.dsw4.renting.data;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest; // <-- Importante
//import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.Sql.ExecutionPhase;
import org.springframework.transaction.annotation.Transactional;

import cr.ac.ucr.paraiso.dsw4.renting.domain.Pelicula;

@SpringBootTest // Carga el contexto de Spring Boot para inyectar @Autowired
public class PeliculaDataTest {
    
    @Autowired
    private PeliculaData peliculaData;
    //@Autowired
    //private JdbcTemplate jdbcTemplate;


    @Test
    @DisplayName("Debe retornar la(s) película(s) cuando el título y el género existen en la base de datos")
    @Transactional // Para que los datos se borren automáticamente al terminar el test
    @Sql(scripts = "/insert_peliculas_con_actores.sql", executionPhase = ExecutionPhase.BEFORE_TEST_METHOD)
     //para insertar datos de prueba antes de ejecutar el test    
    //cargar datos de prueba antes de ejecutar la prueba

    void giveExistingMovies_withExistingTitleAndExistingGenre_thenReturnMovies() {
        //Arrange
        String title = "Story";
        String genre = "Drama";

        //Act
        List<Pelicula> peliculas = peliculaData.findMoviesByTitleOrGenre(title, genre);

        //Assert
        assertNotNull(peliculas,"No se encontraron películas con el título y género especificados");
        assertTrue(!peliculas.isEmpty());
        
        String expectedTitle = "Story";
        String expectedGenre = "Drama";
        assertTrue(peliculas.stream().anyMatch(p -> p.getTitulo().contains(expectedTitle) 
                     && p.getGenero().getNombreGenero().contains(expectedGenre)));
    
    }

    /*@Test
    void giveExistingMovies_withExistingTitleAndExistingGenre_thenReturnAndPrintMovies() {
        // Arrange
        String title = "Story";
        String genre = "Drama";

        // Act
        List<Pelicula> peliculas = peliculaData.findMoviesByTitleOrGenre(title, genre);

        // Assert
        assertNotNull(peliculas, "No se encontraron películas con el título y género especificados");
        assertFalse(peliculas.isEmpty());
        
        String expectedTitle = "Story";
        String expectedGenre = "Drama";
        
        // Imprimir las películas encontradas en consola
        System.out.println("=== Películas encontradas ===");
        peliculas.forEach(p -> {
            System.out.println("ID: " + p.getPeliculaId());
            System.out.println("Título: " + p.getTitulo());
            System.out.println("Género: " + p.getGenero().getNombreGenero());
            System.out.println("Subtitulada: " + p.isSubtitulada());
            System.out.println("Estreno: " + p.isEstreno());
            System.out.println("-----------------------------------");
        });

        assertTrue(peliculas.stream().anyMatch(p -> p.getTitulo().contains(expectedTitle) 
                    || p.getGenero().getNombreGenero().contains(expectedGenre)));
    }*/
}
