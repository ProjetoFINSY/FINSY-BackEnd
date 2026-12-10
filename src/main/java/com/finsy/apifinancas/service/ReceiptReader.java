package com.finsy.apifinancas.service;

import com.finsy.apifinancas.dto.ReceiptSuggestionDTO;

public interface ReceiptReader {
    ReceiptSuggestionDTO read(byte[] content, String mimeType);
}
