package com.centanet.news.service;

import com.centanet.common.Result;
import com.centanet.news.entity.DedeViewHistory;
import com.baomidou.mybatisplus.extension.service.IService;
import com.centanet.news.entity.vo.ViewHistoryVO;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 邓天天
 * @since 2020-07-06
 */
public interface IDedeViewHistoryService extends IService<DedeViewHistory> {

    /**
     * 对应接口：https://news.centanet.com/api/NewsAddToVisit
     * 目的是添加文章点击量 增加访问详情以及文章表click+1
     * @param viewHistoryVO
     * @return
     */
    Result addNewsVisit(ViewHistoryVO viewHistoryVO);

}
