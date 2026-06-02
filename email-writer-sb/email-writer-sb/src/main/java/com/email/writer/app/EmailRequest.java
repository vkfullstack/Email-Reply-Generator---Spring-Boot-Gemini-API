package com.email.writer.app;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmailRequest {
    private final String emailContent;
    private final String tone;
}
