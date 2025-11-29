package com.eneskulpu.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class DtoSystemMessage {

    private Long id;

    private String messageText;

    private boolean active;
}
