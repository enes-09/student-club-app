package com.eneskulpu.backend.services.impl;

import com.eneskulpu.backend.dto.DtoSystemMessage;
import com.eneskulpu.backend.entities.SystemMessage;
import com.eneskulpu.backend.repository.SystemMessageRepository;
import com.eneskulpu.backend.services.ISystemMessageService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SystemMessageServiceImpl implements ISystemMessageService {

    @Autowired
    private SystemMessageRepository systemMessageRepository;

    @PostConstruct
    public void init() {
        // Eğer veritabanı boşsa, örnek veriyi biz ekleyelim.
        if (systemMessageRepository.count() == 0) {
            SystemMessage msg = new SystemMessage();
            msg.setMessageText("Çok yakında hizmetinizdeyiz");
            msg.setActive(true);
            systemMessageRepository.save(msg); // Depoya "Bunu kaydet" dedik.
            System.out.println("--- OTOMATİK VERİ EKLENDİ ---");
        }
    }


    @Override
    public DtoSystemMessage getActiveMessage(){
        DtoSystemMessage dtoSystemMessage = new DtoSystemMessage();

        List<SystemMessage> systemMessagesList = systemMessageRepository.findAll();

        if(systemMessagesList.isEmpty()){
            return null;
        }
            SystemMessage systemMessage = systemMessagesList.get(0);
            BeanUtils.copyProperties(systemMessage, dtoSystemMessage);
            return dtoSystemMessage;

    }

}
