package com.centanet.news.mapper;

import com.centanet.news.entity.SHMapping;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.centanet.news.entity.dto.SHMappingDTO;
import com.centanet.news.entity.vo.SHMappingVO;

import java.util.List;

public interface SHMappingMapper extends BaseMapper<SHMapping> {

    List<SHMappingDTO> listSHMappingByCondition(Integer newsid);

}
