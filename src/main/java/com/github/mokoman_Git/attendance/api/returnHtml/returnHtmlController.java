package com.github.mokoman_Git.attendance.api.returnHtml;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/html")
public class returnHtmlController {

  @GetMapping("/admin")
  public String accessAdminPage(){
    return "admin";
  }

  @GetMapping("/public")
  public String accessPublicPage(){
    return "public";
  }

  @GetMapping("/user")
  public String accessUserPage(){
    return "user";
  }
}
