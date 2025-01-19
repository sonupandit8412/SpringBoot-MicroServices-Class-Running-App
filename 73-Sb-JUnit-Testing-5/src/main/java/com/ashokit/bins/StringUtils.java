package com.ashokit.bins;

public class StringUtils {
	
	public static Integer convertToInt(String str) {
			
		if(str==null || str.trim().length()==0) {
			throw new IllegalArgumentException("String must be null or Empty");
		}
		return Integer.valueOf(str);
	}

}
