package com.centanet.news.service.impl;

import com.centanet.news.entity.DedeArcType;
import com.centanet.news.entity.dto.ArcTypeDTO;
import com.centanet.news.entity.vo.ArcTypeVO;
import com.centanet.news.mapper.DedeArcTypeMapper;
import com.centanet.news.service.IDedeArcTypeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 邓天天
 * @since 2020-07-06
 */
@Service
public class DedeArcTypeServiceImpl extends ServiceImpl<DedeArcTypeMapper, DedeArcType> implements IDedeArcTypeService {

    @Override
    public List<ArcTypeDTO> listArcType(ArcTypeVO arcTypeVO) {
        System.out.println("serviceImpl也被正确调用");
        return this.baseMapper.listArcType(arcTypeVO);
    }
}
