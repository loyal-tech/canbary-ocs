package com.adopt.OCS.kafka.message;

import com.adopt.OCS.entity.RoleScreens;
import com.adopt.OCS.entity.Staff;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class StaffMessage {
	private Staff staff;
	private List<RoleScreens> roleScreenList;
	private boolean isUpdate;
	private boolean isDelete;
	private String actualName;

	public StaffMessage(Staff staff, List<RoleScreens> roleScreenList,boolean isUpdate,boolean isDelete,String actualName) {
		this.staff = staff;
		this.roleScreenList = roleScreenList;
		this.isUpdate = isUpdate;
		this.isDelete = isDelete;
		this.actualName = actualName;
	}
}
