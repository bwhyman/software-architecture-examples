package org.example.softwarearchitectureexamples.controller;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.softwarearchitectureexamples.component.JWTComponent;
import org.example.softwarearchitectureexamples.entity.User;
import org.example.softwarearchitectureexamples.exception.Code;
import org.example.softwarearchitectureexamples.service.UserService;
import org.example.softwarearchitectureexamples.vo.RequestAttributeConst;
import org.example.softwarearchitectureexamples.vo.ResultVO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/open/")
@Slf4j
@RequiredArgsConstructor
public class OpenController {
    private final UserService userService;
    private final JWTComponent jwtComponent;

    @PostMapping("login")
    public ResultVO login(@RequestBody User rawUser, HttpServletResponse response) {
        var user = userService.login(rawUser.getAccount(), rawUser.getPassword());
        if (user == null) {
            return ResultVO.error(Code.LOGIN_ERROR);
        }
        Map<String, Object> map = Map.of(RequestAttributeConst.UID, user.getId(), RequestAttributeConst.ROLE, user.getRole());
        var token = jwtComponent.encode(map);
        log.debug(token);
        response.setHeader("token", token);
        return ResultVO.success(user);
    }
}
