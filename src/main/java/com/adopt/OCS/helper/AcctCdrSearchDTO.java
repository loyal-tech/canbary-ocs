package com.adopt.OCS.helper;

import lombok.Data;

@Data
public class AcctCdrSearchDTO {

    private Integer custId ;

    private String startDate;

    private String endDate;

    private String timeFrame;

    private String searchDate;

    private  Integer page;

    private Integer pageSize;


}
