package edu.hjs.controller;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.baomidou.mybatisplus.plugins.Page;

import edu.hjs.entity.Employee;
import edu.hjs.entity.Notice;
import edu.hjs.service.NoticeService;
import edu.hjs.util.MTimeUtil;

@Controller
@RequestMapping("/notice")
public class NoticeController {

	@Autowired
	private NoticeService noticeService;
	
	@RequestMapping("/listPage.do")
	public String selectListByPgae(Model model, int pageNo){
		Page<Notice> page = noticeService.selectListByPage(pageNo);
		model.addAttribute("page",page);
		return "admin/notice_list";
	}
	
	@RequestMapping("/toAdd.do")
	public String toAdd(Model model){
//		List<Notice> dList = noticeService.selectList(new EntityWrapper<Notice>()
//				.orderBy("time", false));
//		model.addAttribute("departmentNumber", dList.get(0).getDepartmentNumber()+1);
		return "admin/notice_add";
	}
	
	@RequestMapping("/add.do")
	public String add(Notice notice,HttpSession session){
		
		Employee employee = (Employee) session.getAttribute("loged");
		notice.setManager(employee.getName());
		notice.setTime(new Date());
		noticeService.insert(notice);
		return "forward:/notice/listPage.do?pageNo=1";
	}
	
	@RequestMapping("/{id}/detial.do")
	public String selectNotice(@PathVariable Integer id, Model model){
		Notice notice = noticeService.selectByNumber(id);
		model.addAttribute("notice", notice);
		return "admin/notice_detail";
	}
	
	@RequestMapping("/{id}/toUpdate.do")
	public String toUpdate(@PathVariable Integer id, Model model){
		Notice notice = noticeService.selectById(id);
		model.addAttribute("notice", notice);
		return "admin/notice_update";
	}
	
	@RequestMapping("/{id}/update.do")
	public String updateById(@PathVariable Integer id, Notice notice){
		notice.setId(id);
		noticeService.updateById(notice);
		return "forward:/notice/listPage.do?pageNo=1";
	}
	
	@RequestMapping("/{id}/delete.do")
	public String deleteById(@PathVariable Integer id){
		noticeService.deleteById(id);
		return "forward:/notice/listPage.do?pageNo=1";
	}
	
}
