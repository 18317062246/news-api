package com.centanet.news.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.centanet.common.Result;
import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.DedeArchives;
import com.centanet.news.entity.vo.*;

import java.util.Map;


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
     * @param archivesVO 封装页面传递的参数
     * @return 返回统一格式的结果
     */
    Result listArchivesByCondition(ArchivesVO archivesVO);

    Result listArchivesByConditionTest(ArchivesVO archivesVO);

    /**
     * 根据id查询文章内容 对应接口https://news.centanet.com/api/getnewscontent
     * @param id 文章id
     * @return 返回list统一格式的结果
     */
    ListResult getNewsContentById(Integer id);

    /**
     * 点击量+1
     * @param id 文章参数
     * @return 受影响的条数
     */
    Integer addClick(Integer id);


    /**
     * 保存文章
     * 对应接口 https://news.centanet.com/api/WechatUpdate
     * @param wechatUpdateVO 封装页面参数
     * @return 返回统一格式的结果
     */
    Result weChatUpdate(WechatUpdateVO wechatUpdateVO);

    /**
     * 删除文章（文章下架）
     * 对应接口：https://news.centanet.com/api/WechatDelete
     * @param id 资讯id，就是文章表的主键
     * @return 返回统一结果
     */
    Result weChatDelete(Integer id);

    /**
     * 对应接口https://news.centanet.com/api/SendRequest
     * @param sendRequestVO 参数列表
     * @return 直接返回结果。不用二次处理
     */
    Result sendRequest(SendRequestVO sendRequestVO);

    Result getnewsrelaterID (NewsRelatedVO newsRelatedVO);

    Result createOrUpdateSpecialTopic(SpecialTopicVo vo);

    ListResult getSpecialTopicById( String writer, String id,String cityen);

    Result deleteTopic(String writer, String id, String cityen);

    Result createOrUpdateSpecialTopic(Map<String, Object> map);
}
