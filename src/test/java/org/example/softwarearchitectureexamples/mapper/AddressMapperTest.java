package org.example.softwarearchitectureexamples.mapper;

import lombok.extern.slf4j.Slf4j;
import org.example.softwarearchitectureexamples.entity.Address;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@Slf4j
class AddressMapperTest {
    @Autowired
    private AddressMapper addressMapper;

    @Test
    public void save() {
        var address = Address.builder()
                .detail("1104")
                .userId(60042316193856L)
                .build();

        addressMapper.insertSelective(address);
    }

}