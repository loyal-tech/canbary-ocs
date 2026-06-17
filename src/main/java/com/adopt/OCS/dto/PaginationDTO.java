package com.adopt.OCS.dto;

import lombok.Data;

@Data
public class PaginationDTO {
	
	private String fromDate;
	
	private String toDate;

	private int size;
	
	private int page;
}
