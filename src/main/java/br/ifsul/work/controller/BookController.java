package br.ifsul.work.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.ifsul.work.domain.Book;

@Controller
@RequestMapping("/books")
public class BookController {
	
	static ArrayList<Book> books = new ArrayList<>();
	
	static {
		Book b1 = new Book();
		b1.setId(1);
		b1.setName("Os sete maridos de Evelyn Hugo");
		b1.setAuthor("Taylor Jenkins Reid");
		b1.setGenre("Romance");
		b1.setDescription("\"Os Sete Maridos de Evelyn Hugo\", de Taylor Jenkins Reid, é um romance de ficção que narra a vida glamorosa e escandalosa da lendária atriz hollywoodiana Evelyn Hugo. Aos 79 anos, Evelyn escolhe uma jornalista iniciante, Monique Grant, para escrever sua biografia, revelando a verdade por trás de sua ascensão, segredos obscuros e seus sete casamentos."); 
		b1.setYear(2017);
		b1.setCoverURL("https://m.media-amazon.com/images/I/91yEPgRcELL.jpg");
		books.add(b1);
	}
	
	@GetMapping()
	public String getMethodName(Model model) {

		model.addAttribute("book", new Book());

		return "book_add";
	}
	
	@PostMapping()
	public String insert(@ModelAttribute Book book) {

		book.setId(books.size() + 1);
		books.add(book);
		
		return "redirect:/books/list";
	}
	
	@GetMapping("/list")
	public String list(@RequestParam(required = false) String name, Model model) {

	    List<Book> result;

	    if (name == null || name.isBlank()) {
	        result = books;
	    } else {
	        result = books.stream()
	                .filter(b -> b.getName() != null &&
	                             b.getName().toLowerCase().contains(name.toLowerCase()))
	                .toList();
	    }

	    model.addAttribute("books", result);
	    model.addAttribute("search", name);

	    return "book_list";
	}
	
	@PostMapping("/delete/{id}")
	public String delete(@PathVariable Integer id) {
		books.removeIf(book -> book.getId() == id);
		return "redirect:/books/list";
	}
	
	@GetMapping("/list/{id}")
	public String details(@PathVariable Integer id, Model model) {
		Book book = books.stream()
				.filter(b -> b.getId() == id)
				.findFirst()
				.orElse(null);
		
		model.addAttribute("book", book);
		return "book_status";
	}
	
}
