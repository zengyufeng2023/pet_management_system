package com.niit.productmanagement.pojo;

import java.sql.Date;
/****实体映射*********/
public class ProductPojo {
//封装属性
	private int product_id;
	private String product_name;
	private int product_number;
	private int product_price;
	private String 	product_brand;
	private Date Create_time;
	
	//访问方法的生成
	public int getProduct_id() {
		return product_id;
	}
	public void setProduct_id(int product_id) {
		this.product_id = product_id;
	}
	public String getProduct_name() {
		return product_name;
	}
	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	}
	public int getProduct_number() {
		return product_number;
	}
	public void setProduct_number(int product_number) {
		this.product_number = product_number;
	}
	public int getProduct_price() {
		return product_price;
	}
	public void setProduct_price(int product_price) {
		this.product_price = product_price;
	}
	public String getProduct_brand() {
		return product_brand;
	}
	public void setProduct_brand(String product_brand) {
		this.product_brand = product_brand;
	}
	public Date getCreate_time() {
		return Create_time;
	}
	public void setCreate_time(Date create_time) {
		Create_time = create_time;
	}


}
