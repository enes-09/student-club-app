package com.eneskulpu.backend.controller.impl;

import com.eneskulpu.backend.controller.ISystemMessageController;
import com.eneskulpu.backend.dto.DtoSystemMessage;
import com.eneskulpu.backend.entities.SystemMessage;
import com.eneskulpu.backend.services.ISystemMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "rest/api")
public class SystemMessageControllerImpl implements ISystemMessageController{

    @Autowired
    private ISystemMessageService systemMessageService;

    @GetMapping(path = "/system_message")
    @Override
    public DtoSystemMessage getActiveMessage(){

        return systemMessageService.getActiveMessage();
    }

}
