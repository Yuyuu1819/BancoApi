package com.example.BancoApi.model;

import lombok.AllArgsConstructor;
import lombok.Data;

/** Record no puede settear atributos
 * No puede tener setters, solo trae información
 * Ya está creada con su constructor, setters y getters
 * Lo bueno que tenemos una clase normal JAJA
 */
@Data //hace todos los metodos getters, setters y to string
@AllArgsConstructor //hace el constructor con todos los parametros
public class Cliente{
    Long id;
    String nombre;
    String apellido;
    String email;
}
