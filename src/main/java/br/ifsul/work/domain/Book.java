package br.ifsul.work.domain;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Book {
	private Integer id;
	private String name;
	private String author;
	private String genre;
	private String description;
	private Integer year;
	private String coverURL;
}
