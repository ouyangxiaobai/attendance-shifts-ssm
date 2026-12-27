package edu.hjs.mapper;

import com.baomidou.mybatisplus.mapper.BaseMapper;

import edu.hjs.entity.Notice;

public interface NoticeMapper extends BaseMapper<Notice>{

	/**
	 * 根据noticeId查询信息
	 * @param noticeId
	 * @return
	 */
	Notice selectByNumber(Integer noticeId);
}
