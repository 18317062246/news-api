package com.centanet.news.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.SHMapping;

public interface ISHMappingService extends IService<SHMapping> {

    ListResult listSHMappingByCondition(Integer id);

}
