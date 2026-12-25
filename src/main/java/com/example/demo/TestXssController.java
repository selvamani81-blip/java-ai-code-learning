/*
 * package com.example.demo;
 * 
 * import java.util.concurrent.TimeUnit;
 * 
 * import org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.http.ResponseEntity; import
 * org.springframework.web.bind.annotation.GetMapping; import
 * org.springframework.web.bind.annotation.PathVariable; import
 * org.springframework.web.bind.annotation.PostMapping; import
 * org.springframework.web.bind.annotation.RequestBody; import
 * org.springframework.web.bind.annotation.RequestMapping; import
 * org.springframework.web.bind.annotation.RequestMethod; import
 * org.springframework.web.bind.annotation.RestController; import
 * org.springframework.web.servlet.ModelAndView;
 * 
 * @RestController
 * 
 * @RequestMapping("/v1") public class TestXssController {
 * 
 * @Autowired private PaymentService pymtSvc;
 * 
 * @PostMapping("/users") public ResponseEntity<User> addEmployee(@RequestBody
 * User user) { pymtSvc.processPayment(user); return ResponseEntity.ok(user); }
 * 
 * @GetMapping("/users/{userName}") public String
 * helloUser(@PathVariable("userName") String userName) throws
 * InterruptedException {
 * System.out.println("TestXssController--"+Thread.currentThread().getName());
 * TimeUnit.SECONDS.sleep(6); return String.format("Hello %s", userName); }
 * 
 * @RequestMapping(value="/", method = RequestMethod.GET) public ModelAndView
 * home() { ModelAndView modelAndView = new ModelAndView();
 * modelAndView.setViewName("index"); return modelAndView;
 * 
 * }
 * 
 * }
 */