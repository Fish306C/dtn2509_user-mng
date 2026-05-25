package org.example.vtibackenddtn2509usermanagement.common;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.Page;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BaseResponse<T>
{
    private Integer code;
    private T data;
    private String message;
    private Metadata metadata;

    public BaseResponse(Integer code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    public BaseResponse(T data, String message, Metadata metadata) {
        this.data = data;
        this.message = message;
        this.metadata = metadata;
    }

    public static <T> BaseResponse<List<T>> toPage(Integer code, String message, Page<T> page)
    {
        BaseResponse<List<T>> response = new BaseResponse<List<T>>();
        response.setCode(code);
        response.setMessage(message);
        response.setData(page.getContent());

        Metadata metadata = new Metadata(page.getNumber(), page.getSize(), page.getTotalElements());
        response.setMetadata(metadata);

        return response;
    }
}
