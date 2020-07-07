package com.centanet.news.service.impl;

import com.centanet.news.entity.DedeArchives;
import com.centanet.news.entity.dto.ArchivesDTO;
import com.centanet.news.entity.vo.ArchivesVO;
import com.centanet.news.mapper.DedeArchivesMapper;
import com.centanet.news.service.IDedeArchivesService;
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
public class DedeArchivesServiceImpl extends ServiceImpl<DedeArchivesMapper, DedeArchives> implements IDedeArchivesService {

    @Override
    public List<ArchivesDTO> listArchivesByCondition(ArchivesVO archivesVO) {
        return this.baseMapper.listArchivesByCondition(archivesVO);
    }
}
