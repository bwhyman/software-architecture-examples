package org.example.softwarearchitectureexamples.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.softwarearchitectureexamples.entity.Address;
import org.example.softwarearchitectureexamples.entity.User;
import org.example.softwarearchitectureexamples.exception.XException;
import org.example.softwarearchitectureexamples.mapper.AddressMapper;
import org.example.softwarearchitectureexamples.mapper.UserMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;
    private final AddressMapper addressMapper;
    private final PasswordEncoder encoder;

    public User login(String account, String password) {
        var user = userMapper.findByAccount(account);
        if (user == null || !encoder.matches(password, user.getPassword())) {
            return null;
        }
        return user;
    }

    @Transactional
    public User addUser(User user) {
        user.setPassword(encoder.encode(user.getAccount()));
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

    public void updatePassword(long uid, String password) {
        var user = User.builder()
                .id(uid)
                .password(encoder.encode(password))
                .build();
        userMapper.update(user);
    }

    /**
     * 管理员，重置密码
     * @param uid
     */
    public void updatePassword(long uid) {
        var user = userMapper.selectOneById(uid);
        if (user == null) {
            throw XException.builder()
                    .codeN(400).message("用户不存在")
                    .build();
        }
        var u = User.builder()
                .id(uid)
                .password(encoder.encode(user.getAccount()))
                .build();
        userMapper.update(u);
    }
}
