package com.example.demo2.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo2.dto.UserDTO;
import com.example.demo2.service.UserService;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@Controller
@RequestMapping("/user")
public class UserController {

//	@Autowired
//	UserService userService;
// 밑의 방법을 이용한다	final(무조건 값을 준다 =생산자로)
	
	
	final private UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	//회원전체보기
	@GetMapping("/userList")
	public String userListGet(Model model
			//@RequestParam(name="message", defaultValue = "", required = false)String msg
			) {
		List<UserDTO> vos =userService.getUserList();
		model.addAttribute("vos",vos);
		
		return"user/userList";
	}
	//회원가입창보기
	@GetMapping("/userInput")
	public String userInputGet() {
		return"user/userInput";
	}
	// 회원 가입처리
	@PostMapping("/userInput")
	public String userInputPost(UserDTO dto,
			RedirectAttributes rttr 
			) {
		// 아이디 중복체크
		UserDTO userDTO = userService.getUserMidCheck(dto.getMid());
		
		if(userDTO != null) {
			rttr.addFlashAttribute("message", "중복된 아이디가 있습니다");
			return "redirect:/user/userInput";
		}
		
		// 중복된 아이디가 아니면 회원 가입처리한다.
		userService.setUserInput(dto);
		rttr.addFlashAttribute("message", "회원가입 성공");
		
		return "redirect:/user/userList";
	}
	
	// 회원 삭제처리
	@ResponseBody
	@PostMapping("/userDelete")
	public int userDeletePost(int idx) {
		return userService.setUserDelete(idx);
	}
	//회원수정창보기
	@GetMapping("/userUpdate")
	public String userUpdateGet(String mid, Model model) {
		UserDTO dto = userService.getUserMidCheck(mid);
		model.addAttribute("dto", dto);
		return"user/userUpdate";
	}	
	//회원수정처리
	@PostMapping("/userUpdate")
	public String userUpdatePost(RedirectAttributes rttr ,UserDTO dto) {
		UserDTO res = userService.getUserUpdate(dto);
		rttr.addFlashAttribute("message", "수정완료");
		
		return"redirect:/user/userUpdate";
	}	
	//회원개별조회
	@PostMapping("/userList")
	public String userListPost(RedirectAttributes rttr,
			@RequestParam(name="flagSw", defaultValue = "", required = false)String flag,
			@RequestParam(name="mid", defaultValue = "", required = false)String tempMid
		) {
		log.info("userList ===========>"+tempMid);
		UserDTO dto = userService.getUserMidCheck(tempMid);
		rttr.addFlashAttribute("flagSw",flag);
		rttr.addFlashAttribute("dto",dto);
		
		return "redirect:/user/userList";
	}
}
