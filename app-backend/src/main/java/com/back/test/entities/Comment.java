package com.back.test.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Comment extends BaseAuditing {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Lob
	private String content;

	@ManyToOne
	private User user;

	@OneToMany(mappedBy = "comment", orphanRemoval = true)
	private List<Likes> likes;

	@OneToMany(mappedBy = "comment", orphanRemoval = true)
	private List<Dislikes> dislikes;

	@OneToMany(mappedBy = "comment", orphanRemoval = true)
	private List<Answer> answers;

	@ManyToOne
	private Product product;
}
