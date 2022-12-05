package com.centanet.news.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.SHMapping;
import com.centanet.news.entity.dto.*;
import com.centanet.news.mapper.SHMappingMapper;
import com.centanet.news.service.ISHMappingService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(rollbackFor=Exception.class)
public class SHMappingServiceImpl extends ServiceImpl<SHMappingMapper,SHMapping> implements ISHMappingService {

    @Override
    public ListResult listSHMappingByCondition(Integer id){
        long time = System.currentTimeMillis();
        List<SHMappingDTO> shMappingDTO = this.baseMapper.listSHMappingByCondition(id);
        ToViewSHMappingDTO toViewSHMappingDTO = new ToViewSHMappingDTO();
        if (shMappingDTO.isEmpty()) {
            return ListResult.ok().msg("无数据").result(toViewSHMappingDTO).total(0).elapsed(0L);
        }

        BeanUtils.copyProperties(shMappingDTO.get(0),toViewSHMappingDTO);
        toViewSHMappingDTO.setArchivesid(Integer.valueOf(shMappingDTO.get(0).getArchivesid()));
        toViewSHMappingDTO.setUrl(shMappingDTO.get(0).getUrl().toString());

        time = System.currentTimeMillis() - time;
        return ListResult.ok().result(toViewSHMappingDTO).msg("成功").elapsed(time).total(1);
    }

}
