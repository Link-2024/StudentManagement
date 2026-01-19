package com.studentmanagement.controller;

import com.studentmanagement.entity.User;
import com.studentmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;

/**
 * 用户控制器
 * 处理登录、注册、退出登录等请求
 */
@Controller
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 首页 - 重定向到登录页
     */
    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    /**
     * 显示登录页面
     */
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    /**
     * 处理登录请求
     *
     * @param username 用户名
     * @param password 密码
     * @param session  HttpSession用于存储登录信息
     * @param model    视图模型
     * @return 登录成功跳转学生列表，失败返回登录页
     */
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        // 调用登录服务
        User user = userService.login(username, password);
        if (user != null) {
            // 登录成功，将用户信息存入Session
            session.setAttribute("currentUser", user);
            return "redirect:/student/list";
        } else {
            // 登录失败，返回错误信息
            model.addAttribute("error", "用户名或密码错误");
            return "login";
        }
    }

    /**
     * 显示注册页面
     */
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    /**
     * 处理注册请求
     *
     * @param user  用户对象（表单自动绑定）
     * @param model 视图模型
     * @return 注册成功跳转登录页，失败返回注册页
     */
    @PostMapping("/register")
    public String register(User user, Model model) {
        // 调用注册服务
        boolean success = userService.register(user);
        if (success) {
            // 注册成功，跳转到登录页
            model.addAttribute("success", "注册成功，请登录");
            return "login";
        } else {
            // 注册失败（用户名已存在）
            model.addAttribute("error", "用户名已存在");
            model.addAttribute("user", user);
            return "register";
        }
    }

    /**
     * 退出登录
     *
     * @param session HttpSession
     * @return 重定向到登录页
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        // 清除Session中的用户信息
        session.invalidate();
        return "redirect:/login";
    }
}
