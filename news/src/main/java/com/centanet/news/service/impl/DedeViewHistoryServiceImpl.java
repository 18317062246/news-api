package com.centanet.news.service.impl;

import com.centanet.common.Result;
import com.centanet.news.entity.DedeViewHistory;
import com.centanet.news.entity.vo.ViewHistoryVO;
import com.centanet.news.mapper.DedeViewHistoryMapper;
import com.centanet.news.service.IDedeArchivesService;
import com.centanet.news.service.IDedeViewHistoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 邓天天
 * @since 2020-07-06
 */
@Service
public class DedeViewHistoryServiceImpl extends ServiceImpl<DedeViewHistoryMapper, DedeViewHistory> implements IDedeViewHistoryService {

    @Autowired
    IDedeArchivesService dedeArchivesService;
    @Override
    public Result addNewsVisit(ViewHistoryVO viewHistoryVO) {
        Long time = System.currentTimeMillis();
        /**
         * 访问详细表受影响的条数
         */
        if (viewHistoryVO.getNewsId() == null) {
            return Result.error().msg("参数错误：缺少newsid参数");
        }
        if (viewHistoryVO.getUrl() == null) {
            return Result.error().msg("参数错误：缺少URL参数");
        }
        int visit = this.baseMapper.addNewsVisit(viewHistoryVO);
        /**
         * 点击量表受影响的条数
         */
        int click = dedeArchivesService.addClick(viewHistoryVO.getNewsId());
        time = System.currentTimeMillis() - time;
        if (visit == 1 && click==1) {
            return Result.ok().msg("插入成功").machineName().elapsed(time).total(1);
        }
        return Result.error().msg("数据更新有问题，请联系相关人员").machineName().elapsed(time);
    }
}
