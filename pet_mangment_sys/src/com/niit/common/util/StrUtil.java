package com.niit.common.util;

import com.mysql.cj.util.StringUtils;

public class StrUtil {
	//判断字符是否是空
public static boolean isEmpty(String str) {
	if(str == null || "".equals(str.trim())) {
		return true;
	}else {
	return false;
	}
}

//判断字符是否非空
public static boolean isNotEmpty(String str) {
	if(str != null && !"".equals(str.trim())) {
		return true;
	}else {
	return false;
	}
}
}
