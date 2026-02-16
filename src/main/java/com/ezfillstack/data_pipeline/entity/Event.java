package com.ezfillstack.data_pipeline.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Event {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String title;	// 외부 데이터의 'title'을 담을 곳

	@Column(columnDefinition = "TEXT")
	private String body;	// 외부 데이터의 'body'를 담을 곳
}
