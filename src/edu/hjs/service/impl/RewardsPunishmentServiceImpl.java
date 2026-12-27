package edu.hjs.service.impl;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.service.impl.ServiceImpl;

import edu.hjs.entity.RewardsPunishment;
import edu.hjs.mapper.RewardsPunishmentMapper;
import edu.hjs.service.RewardsPunishmentService;

@Service
public class RewardsPunishmentServiceImpl extends ServiceImpl<RewardsPunishmentMapper, RewardsPunishment>
	implements RewardsPunishmentService{

}
