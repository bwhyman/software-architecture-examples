package org.example.softwarearchitectureexamples.controller;

import lombok.RequiredArgsConstructor;
import org.example.softwarearchitectureexamples.service.UserService;
import org.example.softwarearchitectureexamples.vo.ResultVO;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/")
@RequiredArgsConstructor
public class AdminController {
    private final UserService userService;

    @PutMapping("users/{uid}/resetpassword")
    public ResultVO putPassword(@PathVariable long uid) {
        userService.updatePassword(uid);
        return ResultVO.ok();
    }
}
