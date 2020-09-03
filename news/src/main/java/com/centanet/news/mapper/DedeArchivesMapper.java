package com.centanet.news.mapper;

import com.centanet.news.entity.DedeArchives;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.centanet.news.entity.dto.ArchivesDTO;
import com.centanet.news.entity.dto.NewsContentDTO;
import com.centanet.news.entity.dto.NewsRelatedDTO;
import com.centanet.news.entity.vo.ArchivesVO;
import com.centanet.news.entity.vo.NewsRelatedVO;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 邓天天
 * @since 2020-07-06
 */
public interface DedeArchivesMapper extends BaseMapper<DedeArchives> {
    /**
     * 多条件查询。没有分页操作。等查出来程序处理
     * 查询条件包括： typeId，title（模糊匹配） source（模糊匹配）
     * Writer（模糊匹配） description（模糊匹配）
     * @param archivesVO
     * @return
     */
    List<ArchivesDTO> listArchivesByCondition(ArchivesVO archivesVO);
    /**
     * 对应接口https://news.centanet.com/api/getnewscontent
     * 根据id获取 资讯详情
     * @param id
     * @return
     */
    List<NewsContentDTO> getNewsContentById(Integer id);

    /**
     * 添加点击量+1
     * @param id 输入文章的id
     * @return 受影响的条数
     */
    Integer addClick(Integer id);

    /**
     * 对应列表接口 https://news.centanet.com /api /getnewslist 查询符合条件的总条数
     * @param archivesVO
     * @return
     */
    Integer countArchivesByCondition(ArchivesVO archivesVO);

    /**
     * 楼盘对应文章资讯 https://news.centanet.com /api /getnewsrelater
     * @param newsRelatedVO
     * @return
     */
    Integer NewsContentID(NewsRelatedVO newsRelatedVO);
}
