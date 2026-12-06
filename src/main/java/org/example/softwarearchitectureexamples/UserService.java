package org.example.softwarearchitectureexamples;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.softwarearchitectureexamples.entity.Address;
import org.example.softwarearchitectureexamples.entity.User;
import org.example.softwarearchitectureexamples.mapper.AddressMapper;
import org.example.softwarearchitectureexamples.mapper.UserMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;
    private final AddressMapper addressMapper;

    @Transactional
    public User addUser(User user) {
        userMapper.insertSelective(user);
        return user;
    }

    public User getUser(long uid) {
        return userMapper.selectOneById(uid);
    }

    @Transactional
    public void addAddress(Address address) {
        addressMapper.insertSelective(address);
    }

    public List<Address> listAddresses(long uid) {
        return addressMapper.findByUserId(uid);
    }

}
