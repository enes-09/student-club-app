package com.eneskulpu.backend.controller;

import com.eneskulpu.backend.dto.DtoSystemMessage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public interface ISystemMessageController {

    public DtoSystemMessage getActiveMessage();

}
