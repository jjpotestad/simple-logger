package com.github.jjpotestad.demo.dto;


@lombok.NoArgsConstructor
@lombok.AllArgsConstructor
@lombok.Getter
@lombok.Setter
public class ApiResponseDTO<T> {
    
    private Meta meta;
    private T data;
}
