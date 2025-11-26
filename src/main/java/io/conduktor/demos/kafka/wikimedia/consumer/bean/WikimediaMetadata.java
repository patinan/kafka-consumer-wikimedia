package io.conduktor.demos.kafka.wikimedia.consumer.bean;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class WikimediaMetadata {

	private String uri;

	@JsonProperty("request_id")
	private String requestId;

	private String id;

	private String domain;

	private String stream;

	private String dt;

	private String topic;

	private Integer partition;

	private Long offset;
}
