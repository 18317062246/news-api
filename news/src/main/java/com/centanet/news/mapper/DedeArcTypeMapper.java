package com.centanet.news.mapper;

import com.centanet.news.entity.DedeArcType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.centanet.news.entity.dto.ArcTypeDTO;
import com.centanet.news.entity.vo.ArcTypeVO;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 邓天天
 * @since 2020-07-06
 */
public interface DedeArcTypeMapper extends BaseMapper<DedeArcType> {

    /**
     * 返回资讯类型
     * @param arcTypeVO
     * @return
     */
    List<ArcTypeDTO> listArcType(ArcTypeVO arcTypeVO);

}
