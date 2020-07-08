package com.centanet.news.service;

import com.centanet.common.Result;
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
    /**
     * 业务逻辑都应该写在service里面。不要写在controller里面
     * @param archivesVO
     * @return
     */
    Result listArchivesByCondition(ArchivesVO archivesVO);

    /**
     * 根据id查询文章内容 对应接口https://news.centanet.com/api/getnewscontent
     * @param id
     * @return
     */
    Result getNewsContentById(Integer id);

    /**
     * 点击量+1
     * @param id 文章参数
     * @return 受影响的条数
     */
    Integer addClick(Integer id);

}
