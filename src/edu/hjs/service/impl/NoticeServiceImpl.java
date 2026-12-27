package edu.hjs.service.impl;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;

import edu.hjs.entity.Notice;
import edu.hjs.mapper.NoticeMapper;
import edu.hjs.service.NoticeService;

@Service("noticeService")
public class NoticeServiceImpl extends ServiceImpl<NoticeMapper, Notice> 
	implements NoticeService{

	@Override
	public Notice selectByNumber(Integer noticeId) {
		return baseMapper.selectByNumber(noticeId);
	}

	@Override
	public Page<Notice> selectListByPage(int pageNo) {
		Page<Notice> page = new Page<Notice>(pageNo, 5, "id");
		//是否为升序 ASC（ 默认： true ）
		page.setAsc(false);
		page.setRecords(baseMapper.selectPage(page, null));
		return page;
	}

}
