package com.centanet.news.mapper;

import com.centanet.news.entity.DedeViewHistory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.centanet.news.entity.vo.ViewHistoryVO;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 邓天天
 * @since 2020-07-06
 */
public interface DedeViewHistoryMapper extends BaseMapper<DedeViewHistory> {

    /**
     * tian
     * @param viewHistoryVO
     * @return
     */
    Integer addNewsVisit(ViewHistoryVO viewHistoryVO);

}
