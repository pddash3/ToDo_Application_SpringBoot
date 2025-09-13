package com.spring.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.spring.TodospringbootApplication;
import com.spring.binding.LoginUser;
import com.spring.binding.Task;
import com.spring.binding.User;
import com.spring.entity.TaskEntity;
import com.spring.entity.UserEntity;
import com.spring.repository.TaskDao;
import com.spring.repository.UserDao;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/todo")
public class UserController {

	private final TodospringbootApplication todospringbootApplication;

	@Autowired
	private UserDao dao;

	@Autowired
	private TaskDao taskDao;

	UserController(TodospringbootApplication todospringbootApplication) {
		this.todospringbootApplication = todospringbootApplication;
	}

	@GetMapping("/showform")
	public String showregisterform(Model model) {
		model.addAttribute("user", new User());
		return "register";
	}

	@PostMapping("/saveuser")
	public String registerUser(Model model, User user) {

		System.out.println(user);

		UserEntity entity = new UserEntity();
		BeanUtils.copyProperties(user, entity);
		UserEntity save = dao.save(entity);

		if (save != null) {
			model.addAttribute("user", new LoginUser());
			return "login";
		} else {
			model.addAttribute("msg", "User Registation Failed");
			return "register";
		}
	}

	@PostMapping("/login")
	public String login(LoginUser loginUser, Model model, HttpSession session) {
		String username = loginUser.getUsername();
		String password = loginUser.getPassword();

		UserEntity userEntity = dao.findById(username).get();

		if (password.equals(userEntity.getPswd())) {
			session.setAttribute("username", username);
			session.setAttribute("password", password);
			return "home";
		} else {
			System.out.println(password.equals(userEntity.getPswd()));
			System.out.println();
			model.addAttribute("user", new LoginUser());
			model.addAttribute("msg", "Login Failed");
			return "login";
		}
	}

	@GetMapping("/newtask")
	public String showTask(Model model) {
		model.addAttribute("task", new Task());
		return "task";
	}

	@PostMapping("/tasks")
	public String saveTask(Model model, Task task, HttpSession session) {

		String user = (String) session.getAttribute("username");


		UserEntity userEntity = dao.findById(user).orElseThrow(() -> new RuntimeException("User not found"));
		TaskEntity entity = new TaskEntity();
		entity.setUserEntity(userEntity);
		entity.setTaskname(task.getTaskname());
		entity.setTimetocompletetask(task.getTimetocompletetask());
		TaskEntity save = taskDao.save(entity);
		if (save != null) {
			model.addAttribute("msg", "Task Saved");
			return "home";
		} else {
			return "task";
		}
	}

	@PostMapping("/view")
	public String viewTask(HttpSession session, Model model) {
		String username = (String) session.getAttribute("username");
		UserEntity entity = dao.findById(username).get();
		List<TaskEntity> list = taskDao.findByUserEntity(entity);
		model.addAttribute("tasks", list);
		return "viewtask";
	}

	@PostMapping("/signout")
	public String logOut(Model model, HttpSession session) {
		session.invalidate();
		model.addAttribute("msg", "LogOut Done Sucessfully ....");
		model.addAttribute("username", new LoginUser());
		return "login	";
	}
}
