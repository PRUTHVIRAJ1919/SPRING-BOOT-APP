package com.example.demo.Controller;

import java.lang.annotation.Target;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.DSA.services;
import com.example.demo.Entity.book3;
import com.example.demo.Repository.emp_repo;

@Controller
public class controller {

	@Autowired
	private services obj;
	
	@Autowired
	private emp_repo emp;

	/*
	 * @GetMapping("/") public String index(Model model) { model.addAttribute("emp",
	 * obj.findAll()); return "a"; }
	 * 
	 * @GetMapping("/emp") public String getEmployee(@RequestParam String id,
	 * RedirectAttributes model) {
	 * 
	 * book3 b = obj.findById(id).get(); model.addFlashAttribute("data", b);
	 * System.out.println(b); return "redirect:/"; }
	 * 
	 * @GetMapping("/product") public String get(@RequestParam String id,
	 * RedirectAttributes model) { model.addFlashAttribute("g", id);
	 * System.out.println(id); return "redirect:/"; }
	 * 
	 * 
	 * @RequestMapping("/") public List<book3> getdata(@RequestParam int number) {
	 * return obj.getAll(number); }
	 */ 
	
	/*
	 * @GetMapping("/") public String index(Model model) { model.addAttribute("get",
	 * obj.findAll()); return "home"; }
	 * 
	 * 
	 * @GetMapping("/dash") public String dash() { return "dash"; }
	 * 
	 * @GetMapping("/search") public String getSesrchproduct(@RequestParam String
	 * name,RedirectAttributes model) {
	 * 
	 * List<book3> getList=obj.getAll(name);
	 * 
	 * getList.forEach(e->System.out.println(e)); model.addFlashAttribute("data",
	 * getList); model.addFlashAttribute("total", obj.getTotal(name));
	 * 
	 * return "redirect:/"; }
	 * 
	 * @GetMapping("/info") public String getInfoe(@RequestParam String value,Model
	 * model) { model.addAttribute("f", value); System.out.println(value); return
	 * "redirect:/"; }
	 */
	
	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("l", obj.getList());
		return "home";
	}
	
	@GetMapping("/cat_page")
	public String category_page(){
		
		return "category-page";
	}
	
	
	@GetMapping("/product")
	public String   reloade_product_pafe() {
		return "product-page";
	}
	
	@GetMapping("/view")
	public String product_details() {
		return "product_details_page";
	}
	
	@GetMapping("/search")
	public String search(@RequestParam Integer name) {
		obj.insertNode(name);
		return "redirect:/";
	}
	
	@GetMapping("/list")
	public String getList() {
		obj.getList().forEach(e->System.out.println(e));
		return "redirect:/";
	}
	
	@GetMapping("/index")
	public String delete(@RequestParam Integer i) {
		obj.delete(i);
		return "redirect:/";
	}
	
	@GetMapping("/text")
	public String fetetz(@RequestParam String str,RedirectAttributes model) {
		model.addFlashAttribute("d", emp.getAll(str));
		System.out.println(str);
		return "redirect:/";
	}
}
