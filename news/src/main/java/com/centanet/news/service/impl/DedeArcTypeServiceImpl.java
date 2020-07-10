package com.centanet.news.service.impl;

import com.centanet.common.Result;
import com.centanet.news.commom.ListResult;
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
    public ListResult listArcType(ArcTypeVO arcTypeVO) {


        /**
         * 那个节点结构最多只有三级 一级和二级，和三级
         * 而且0是顶级节点。那就是说我从0开始。应该是能够捕获全部的
         * 如果给我的id为空。我就从0开始。不为空正常
         */
        if (arcTypeVO.getId() == null){
            arcTypeVO.setId(0);
        }
        Long start = System.currentTimeMillis();
        List<ArcTypeDTO> list = this.baseMapper.listArcType(arcTypeVO);
        Long usedTime = System.currentTimeMillis() - start;
       // return Result.ok().data("items",list).msg("操作成功").machineName().total(list.size()).elapsed(usedTime);
        return ListResult.ok().result(list).total(list.size()).elapsed(usedTime);

    }
}
