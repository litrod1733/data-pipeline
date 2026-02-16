package com.ezfillstack.data_pipeline.service;

import com.ezfillstack.data_pipeline.entity.Event;
import com.ezfillstack.data_pipeline.repository.EventRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;

@Service
public class DataService {
	private final EventRepository eventRepository;

	public DataService(EventRepository eventRepository) {
		this.eventRepository = eventRepository;
	}

	public void fetchAndSaveData() {
		RestTemplate restTemplate = new RestTemplate();
		String url = "https://jsonplaceholder.typicode.com/posts";

		// 1. 외부 API 데이터 가져오기 (수집)
		List<Map<String, Object>> response = restTemplate.getForObject(url, List.class);

		// 2. 데이터를 우리 Entity로 변환해서 저장하기 (적재)
		if (response != null) {
			for (Map<String, Object> data : response) {
				Event event = new Event();
				event.setTitle((String) data.get("title"));
				event.setBody((String) data.get("body"));
				eventRepository.save(event);	// DB에 한 줄씩 저장
			}
		}
	}
}
