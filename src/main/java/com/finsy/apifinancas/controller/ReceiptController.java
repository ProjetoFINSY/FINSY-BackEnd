package com.finsy.apifinancas.controller;

import com.finsy.apifinancas.dto.ReceiptSuggestionDTO;
import com.finsy.apifinancas.service.ReceiptReader;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.Set;

@RestController
@RequestMapping("/receipts")
@RequiredArgsConstructor
public class ReceiptController {

    private static final Set<String> ALLOWED =
            Set.of("image/jpeg", "image/png", "image/webp", "application/pdf");

    private final ReceiptReader reader;

    @PostMapping(value = "/scan", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ReceiptSuggestionDTO scan(@RequestParam("file") MultipartFile file) throws IOException {
        String type = file.getContentType();
        if (file.isEmpty() || type == null || !ALLOWED.contains(type)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Envie JPG, PNG, WEBP ou PDF");
        }
        var suggestion = reader.read(file.getBytes(), type);
        if (!suggestion.receipt()) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "Comprovante não reconhecido");
        }
        return suggestion;
    }
}