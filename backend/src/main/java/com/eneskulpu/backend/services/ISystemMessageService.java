package com.eneskulpu.backend.services;

import com.eneskulpu.backend.dto.DtoSystemMessage;
import com.eneskulpu.backend.entities.SystemMessage;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ISystemMessageService {

    public DtoSystemMessage getActiveMessage();

}
