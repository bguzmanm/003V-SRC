package cl.duocuc.gestionProductos.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    @NotNull(message = "El ID del producto no puede ser nulo")
    private int id;
    @NotBlank(message = "El nombre del producto no puede estar vacío")
    private String name;
    @NotNull(message = "El precio del producto no puede ser nulo")
    private double price;
    private int stock;
}
