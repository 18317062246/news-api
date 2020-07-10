package com.centanet.news.service;

import com.centanet.common.Result;
import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.DedeArcType;
import com.baomidou.mybatisplus.extension.service.IService;
import com.centanet.news.entity.dto.ArcTypeDTO;
import com.centanet.news.entity.vo.ArcTypeVO;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 邓天天
 * @since 2020-07-06
 */
public interface IDedeArcTypeService extends IService<DedeArcType> {
    /**
     * 返回资讯类型
     * @param arcTypeVO
     * @return
     */
    ListResult listArcType(ArcTypeVO arcTypeVO);

}
