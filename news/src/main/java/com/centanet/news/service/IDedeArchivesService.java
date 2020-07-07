package com.centanet.news.service;

import com.centanet.news.entity.DedeArchives;
import com.baomidou.mybatisplus.extension.service.IService;
import com.centanet.news.entity.dto.ArchivesDTO;
import com.centanet.news.entity.vo.ArchivesVO;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 邓天天
 * @since 2020-07-06
 */
public interface IDedeArchivesService extends IService<DedeArchives> {
    List<ArchivesDTO> listArchivesByCondition(ArchivesVO archivesVO);

}
