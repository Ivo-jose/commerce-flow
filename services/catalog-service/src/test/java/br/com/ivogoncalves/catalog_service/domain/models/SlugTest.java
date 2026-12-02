package br.com.ivogoncalves.catalog_service.domain.models;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * @author Ivo Gonçalves
 */
public class SlugTest {

    @Test
    @DisplayName("Should successfully create a slug.")
    void shouldSuccessfullyCreateSlug() {
        // Act
        var slug =  Slug.create("Notebook Gamer");

        // Assert
        assertThat(slug.value()).isEqualTo("notebook-gamer");
    }

    @Test
    @DisplayName("Should successfully create a Slug when provided with an existing slug value.")
    void shouldSuccessfullyCreateSlugWhenProvideWithExistingSlugValue() {
        // Act
        var slug = new Slug("iphone-18");

        // Assert
        assertThat(slug.value()).isEqualTo("iphone-18");
    }

    @Test
    @DisplayName("Should throw exception when creating Slug with null value.")
    void shouldThrowExceptionWhenCreatingSlugWithNullValue() {
        assertThatThrownBy(() -> new Slug(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Slug value cannot be empty.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "   ", "\t", "\n"})
    @DisplayName("Should throw exception when creating Slug with blank value.")
    void shouldThrowExceptionWhenCreatingSlugWithBlankValue(String value) {
        assertThatThrownBy(() -> new Slug(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Slug value cannot be empty.");
    }

    @Test
    @DisplayName("Should throw exception when creating slug from null text.")
    void shouldThrowExceptionWhenCreatingSlugFromNullText() {
        assertThatThrownBy(() -> Slug.create(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Text for slug generation is required.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "   ", "\t", "\n"})
    @DisplayName("Should throw exception when creating slug from blank text.")
    void shouldThrowExceptionWhenCreatingSlugFromBlankText(String text) {
        assertThatThrownBy(() -> Slug.create(text))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Text for slug generation is required.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"---", "___", "@#$", "!!!", "&*()"})
    @DisplayName("Should throw exception when text sanitizes to an empty slug.")
    void shouldThrowExceptionWhenTextSanitizesToEmptySlug(String text) {
        assertThatThrownBy(() -> Slug.create(text))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Slug value cannot be empty.");
    }

    @ParameterizedTest
    @CsvSource({
            "'Café', 'cafe'",
            "'Ação', 'acao'",
            "'Ação e Reação', 'acao-e-reacao'",
            "'Niño', 'nino'",
            "'Çedilha', 'cedilha'",
            "'HELLO', 'hello'",
            "'Hello World', 'hello-world'",
            "'Hello@World!', 'helloworld'",
            "'100% Pure', '100-pure'",
            "'Product 123', 'product-123'",
            "'  hello world  ', 'hello-world'",
            "'hello    world', 'hello-world'",
            "'hello---world', 'hello-world'",
            "'---hello---world---', 'hello-world'",
            "'Café & Leite 123!!', 'cafe-leite-123'",
            "'Notebook   Gamer   2024', 'notebook-gamer-2024'",
            "'Tabs\tand\nnewlines', 'tabs-and-newlines'"
    })
    @DisplayName("Should normalize input text into a valid slug.")
    void shouldNormalizeInputTextIntoValidSlug(String input, String expected) {
        assertThat(Slug.create(input).value()).isEqualTo(expected);
    }

    @Test
    @DisplayName("Should be idempotent when creating slug from an already valid slug.")
    void shouldBeIdempotentWhenCreatingSlugFromValidSlug() {
        var first = Slug.create("notebook-gamer-2024");
        var second = Slug.create(first.value());
        assertThat(second.value()).isEqualTo(first.value());
    }

    @Test
    @DisplayName("Should consider two Slugs equal when they hold the same value.")
    void shouldConsiderTwoSlugsEqualWhenSameValue() {
        var slug1 = new Slug("iphone-18");
        var slug2 = new Slug("iphone-18");
        assertThat(slug1).isEqualTo(slug2);
        assertThat(slug1.hashCode()).isEqualTo(slug2.hashCode());
    }

    @Test
    @DisplayName("Should consider two Slugs different when they hold different values.")
    void shouldConsiderTwoSlugsDifferentWhenDifferentValues() {
        var slug1 = new Slug("iphone-18");
        var slug2 = new Slug("iphone-19");
        assertThat(slug1).isNotEqualTo(slug2);
    }
}
