package io.github.jpotestad.demo.dto;

public class ApiResponseDTO<T> {
    
    private Meta meta;
    private T data;

    public ApiResponseDTO(Meta meta, T data) {
        this.meta = meta;
        this.data = data;
    }

    public void setMeta(Meta meta) {
        this.meta = meta;
    }


    public void setData(T data) {
        this.data = data;
    }

    public Meta getMeta() {
        return meta;
    }

    public T getData() {
        return data;
    }
}
