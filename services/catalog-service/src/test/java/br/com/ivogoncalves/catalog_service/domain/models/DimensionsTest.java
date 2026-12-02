package br.com.ivogoncalves.catalog_service.domain.models;

import br.com.ivogoncalves.catalog_service.domain.enums.DimensionUnit;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * @author Ivo Gonçalves
 */
public class DimensionsTest {

    @Test
    @DisplayName("Should successfully create the dimensions.")
    void shouldSuccessfullyCreateDimensions() {
        // Act
        var dimensions = new Dimensions(
                new BigDecimal("43.00"),
                new BigDecimal("14.00"),
                new BigDecimal("2.50"),
                DimensionUnit.CM
        );

        // Asserts
        assertThat(dimensions.length()).isEqualTo(new BigDecimal("43.00"));
        assertThat(dimensions.width()).isEqualTo(new BigDecimal("14.00"));
        assertThat(dimensions.height()).isEqualTo(new BigDecimal("2.50"));
        assertThat(dimensions.unit()).isEqualTo(DimensionUnit.CM);
        assertThat(dimensions.calculateVolume()).hasScaleOf(3).isEqualTo(new BigDecimal("1505.000"));
    }

    @Test
    @DisplayName("Should throw an IllegalArgumentException when creating Dimensions with a null length.")
    void shouldThrowIllegalArgumentExceptionWhenCreatingDimensionsWithNullLength() {
        // Act / Assert
        assertThatThrownBy(() ->
                    new Dimensions(
                            null,
                            new BigDecimal("14.00"),
                            new BigDecimal("2.50"),
                            DimensionUnit.CM
                    )
                ).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Length must be greater than zero or non-null.");
    }

    @Test
    @DisplayName("Should throw an IllegalArgumentException when creating Dimensions with a length equal to zero.")
    void shouldThrowIllegalArgumentExceptionWhenCreatingDimensionsWithLengthEqualZero() {
        // Act / Assert
        assertThatThrownBy(() ->
                new Dimensions(
                        new BigDecimal("0"),
                        new BigDecimal("14.00"),
                        new BigDecimal("2.50"),
                        DimensionUnit.CM
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Length must be greater than zero or non-null.");
    }

    @Test
    @DisplayName("Should throw an IllegalArgumentException when creating Dimensions with a length less than zero.")
    void shouldThrowIllegalArgumentExceptionWhenCreatingDimensionsWithLengthLessThanZero() {
        // Act / Assert
        assertThatThrownBy(() ->
                new Dimensions(
                        new BigDecimal("-43.00"),
                        new BigDecimal("14.00"),
                        new BigDecimal("2.50"),
                        DimensionUnit.CM
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Length must be greater than zero or non-null.");
    }

    @Test
    @DisplayName("Should throw an IllegalArgumentException when creating Dimensions with a null width.")
    void shouldThrowIllegalArgumentExceptionWhenCreatingDimensionsWithNullWidth() {
        // Act / Assert
        assertThatThrownBy(() ->
                new Dimensions(
                        new BigDecimal("43.00"),
                        null,
                        new BigDecimal("2.50"),
                        DimensionUnit.CM
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Width must be greater than zero or non-null.");
    }

    @Test
    @DisplayName("Should throw an IllegalArgumentException when creating Dimensions with a width equal to zero.")
    void shouldThrowIllegalArgumentExceptionWhenCreatingDimensionsWithWidthEqualZero() {
        // Act / Assert
        assertThatThrownBy(() ->
                new Dimensions(
                        new BigDecimal("43.00"),
                        new BigDecimal("0"),
                        new BigDecimal("2.50"),
                        DimensionUnit.CM
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Width must be greater than zero or non-null.");
    }

    @Test
    @DisplayName("Should throw an IllegalArgumentException when creating Dimensions with a width less than zero.")
    void shouldThrowIllegalArgumentExceptionWhenCreatingDimensionsWithWidthLessThanZero() {
        // Act / Assert
        assertThatThrownBy(() ->
                new Dimensions(
                        new BigDecimal("43.00"),
                        new BigDecimal("-14.00"),
                        new BigDecimal("2.50"),
                        DimensionUnit.CM
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Width must be greater than zero or non-null.");
    }

    @Test
    @DisplayName("Should throw an IllegalArgumentException when creating Dimensions with a null height.")
    void shouldThrowIllegalArgumentExceptionWhenCreatingDimensionsWithNullHeight() {
        // Act / Assert
        assertThatThrownBy(() ->
                new Dimensions(
                        new BigDecimal("43.00"),
                        new BigDecimal("14.00"),
                        null,
                        DimensionUnit.CM
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Height must be greater than zero or non-null.");
    }

    @Test
    @DisplayName("Should throw an IllegalArgumentException when creating Dimensions with a height equal to zero.")
    void shouldThrowIllegalArgumentExceptionWhenCreatingDimensionsWithHeightEqualZero() {
        // Act / Assert
        assertThatThrownBy(() ->
                new Dimensions(
                        new BigDecimal("43.00"),
                        new BigDecimal("14.00"),
                        new BigDecimal("0"),
                        DimensionUnit.CM
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Height must be greater than zero or non-null.");
    }

    @Test
    @DisplayName("Should throw an IllegalArgumentException when creating Dimensions with a height less than zero.")
    void shouldThrowIllegalArgumentExceptionWhenCreatingDimensionsWithHeightLessThanZero() {
        // Act / Assert
        assertThatThrownBy(() ->
                new Dimensions(
                        new BigDecimal("43.00"),
                        new BigDecimal("14.00"),
                        new BigDecimal("-2.50"),
                        DimensionUnit.CM
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Height must be greater than zero or non-null.");
    }

    @Test
    @DisplayName("Should throw an IllegalArgumentException when creating Dimensions with a null dimension unit.")
    void shouldThrowIllegalArgumentExceptionWhenCreatingDimensionsWithNullDimensionUnit() {
        // Act / Assert
        assertThatThrownBy(() ->
                new Dimensions(
                        new BigDecimal("43.00"),
                        new BigDecimal("14.00"),
                        new BigDecimal("2.50"),
                        null
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Unit cannot be null or empty.");
    }

    @Test
    @DisplayName("Should round volume using HALF_UP rounding mode.")
    void shouldRoundVolumeUsingHalfUp() {
        // Act
        var dimensionsDown = new Dimensions(
                new BigDecimal("1.111"),
                new BigDecimal("1.111"),
                new BigDecimal("1.111"),
                DimensionUnit.CM
        );

        var dimensionsUp = new Dimensions(
                new BigDecimal("1.151"),
                new BigDecimal("1.151"),
                new BigDecimal("1.151"),
                DimensionUnit.CM
        );

        // Assert
        assertThat(dimensionsDown.calculateVolume()).hasScaleOf(3).isEqualTo(new BigDecimal("1.371"));
    }
}
