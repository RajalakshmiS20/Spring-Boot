package com.example.GetData;

import lombok.Data;

@Data
public class UserData 
{
public String userName;
public String data;
public String getUserName()
{
	return userName;
}
public void setUserName(String userName)
{
	this.userName=userName;
}
	
public String getData()
{
	return data;
}
public void setData(String data)
{
	this.data=data;
}
}
