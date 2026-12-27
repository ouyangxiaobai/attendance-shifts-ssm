package edu.hjs.entity;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.activerecord.Model;
import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;

@TableName("notice")
public class Notice extends Model<Notice> implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@TableId
	private Integer id;
	
	private String title;
	
	private String content;
	
	private String manager;
	
	private Date time;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
	
	

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getManager() {
		return manager;
	}

	public void setManager(String manager) {
		this.manager = manager;
	}

	public Date getTime() {
		return time;
	}

	public void setTime(Date time) {
		this.time = time;
	}

	@Override
	protected Serializable pkVal() {
		// TODO Auto-generated method stub
		return this.id;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Notice [id=" + id + ",id=" + id + ", content=" + content + ", manager=" + manager + "]";
	}
	
	
	

}
