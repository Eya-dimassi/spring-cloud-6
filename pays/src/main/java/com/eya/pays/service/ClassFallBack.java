package com.eya.pays.service;
import com.eya.pays.dto.ClassificationDto;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;

@Component
public class ClassFallBack implements APIClient{
    @Override
    public ClassificationDto getClassificationByCode(String classCode) {
        return null;
    }

}
