package edu.hjs.service;

import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.IService;

import edu.hjs.entity.Notice;

public interface NoticeService extends IService<Notice>{

	/**
	 * 根据noticeId查询信息
	 * @param noticeId
	 * @return
	 */
	Notice selectByNumber(Integer noticeId);
	
	/**
	 * 公告分页
	 * @param pageNo
	 * @return
	 */
	Page<Notice> selectListByPage(int pageNo);
	
}
