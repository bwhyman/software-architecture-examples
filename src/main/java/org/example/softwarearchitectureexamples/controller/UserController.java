package org.example.softwarearchitectureexamples.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.softwarearchitectureexamples.entity.User;
import org.example.softwarearchitectureexamples.service.UserService;
import org.example.softwarearchitectureexamples.vo.RequestAttributeConst;
import org.example.softwarearchitectureexamples.vo.ResultVO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user/")
@RequiredArgsConstructor
@Slf4j
public class UserController {
    private final UserService userService;

    @GetMapping("addresses")
    public ResultVO getAddresses(@RequestAttribute(RequestAttributeConst.UID) long uid) {var addresses = userService.listAddresses(uid);
        log.debug("{}", uid);
        return ResultVO.success(addresses);
    }

    @PatchMapping("password")
    public ResultVO pathPassword(@RequestBody User rawUser,
                                 @RequestAttribute(RequestAttributeConst.UID) long uid) {
        userService.updatePassword(uid, rawUser.getPassword());
        return ResultVO.ok();
    }
}
