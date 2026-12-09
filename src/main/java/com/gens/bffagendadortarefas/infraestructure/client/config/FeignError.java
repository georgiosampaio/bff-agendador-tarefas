package com.gens.bffagendadortarefas.infraestructure.client.config;

import com.gens.bffagendadortarefas.infraestructure.excpetion.BusinessException;
import com.gens.bffagendadortarefas.infraestructure.excpetion.ConflictException;
import com.gens.bffagendadortarefas.infraestructure.excpetion.IllegalArgumentException;
import com.gens.bffagendadortarefas.infraestructure.excpetion.ResourceNotFoundException;
import com.gens.bffagendadortarefas.infraestructure.excpetion.UnauthorizedException;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.apache.coyote.BadRequestException;

import javax.imageio.ImageIO;
import javax.imageio.stream.ImageInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class FeignError implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {

        String messageError = mensageError(response);

        switch (response.status()) {
            case 409:
                return new ConflictException("Erro: " + messageError);
            case 401:
                return new UnauthorizedException("Erro: " + messageError);
            case 404:
                return new ResourceNotFoundException("Erro: " + messageError);
            case 400:
                return new IllegalArgumentException("Erro: " + messageError);
            default:
                return new BusinessException("Erro: " + messageError);
        }
    }

    private String mensageError(Response response) {

            if (response.body() == null) {
                return "";
            }
        try (InputStream inputStream = response.body().asInputStream()) {
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}



