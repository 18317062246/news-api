package com.centanet.news.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.centanet.common.Result;
import com.centanet.news.commom.ListResult;
import com.centanet.news.constant.SpecialTopicEnum;
import com.centanet.news.entity.DedeAddonArticle;
import com.centanet.news.entity.DedeArcType;
import com.centanet.news.entity.DedeArchives;
import com.centanet.news.entity.dto.*;
import com.centanet.news.entity.vo.*;
import com.centanet.news.helpper.FillVoHelper;
import com.centanet.news.helpper.MachineHelper;
import com.centanet.news.helpper.TranslateArchivesDTOHelper;
import com.centanet.news.helpper.jsoup.JsoupHelper;
import com.centanet.news.mapper.DedeArchivesMapper;
import com.centanet.news.service.IDedeAddonArticleService;
import com.centanet.news.service.IDedeArcTypeService;
import com.centanet.news.service.IDedeArchivesService;
import com.centanet.news.service.IDedeNewsRelatedService;
import com.fasterxml.jackson.databind.util.JSONPObject;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jsoup.nodes.Document;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

import static com.centanet.news.constant.SpecialTopicEnum.*;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author 邓天天
 * @since 2020-07-06
 */
@Service
@Transactional(rollbackFor = Exception.class)
@Slf4j
public class DedeArchivesServiceImpl extends ServiceImpl<DedeArchivesMapper, DedeArchives> implements IDedeArchivesService {
    private static final String PAGE_TOTAL = "PageTotal";
    private static final String NEWS_LIST = "NewsList";
    @Autowired
    IDedeArcTypeService dedeArcTypeService;

    @Autowired
    IDedeAddonArticleService dedeAddonArticleService;

    @Autowired
    IDedeNewsRelatedService dedeNewsRelatedService;

    @Override
    public Result listArchivesByCondition(ArchivesVO archivesVO) {
        // 计算耗时
        long timeMillis = System.currentTimeMillis();

        try {
            FillVoHelper.changeVoSpaceToNull(archivesVO);
        } catch (IllegalAccessException e) {
            log.error("DedeArchivesServiceImpl里listArchivesByCondition()方法将archivesVO空格转化为null出错", e);
        }

        /*
         * 获取文章列表 接口二
         * 设置分页参数
         * 默认page=1，pagesize=15，order=0,isdesc=0 upper默认值是1
         */
        if (archivesVO.getPage() == null) {
            archivesVO.setPage(1);
        }
        if (archivesVO.getPagesize() == null) {
            archivesVO.setPagesize(15);
        }
        if (archivesVO.getOrder() == null) {
            archivesVO.setOrder(0);
        }
        if (archivesVO.getIsdesc() == null) {
            archivesVO.setIsdesc(0);
        }
        if (archivesVO.getUpper() == null) {
            archivesVO.setUpper(1);
        }
        // 如果查询的是专题则返回专题
        if (Objects.nonNull(archivesVO.getOtype())&&archivesVO.getOtype().equals(SpecialTopicEnum.CGJZT.getValue())) {

            Wrapper<DedeArcType> queryArcTypeWrapper = new QueryWrapper<DedeArcType>().eq("city", archivesVO.getCityen())
                    .eq("houseagent", "cgjzt").eq("typename", "C管家专题");

            DedeArcType dedeArcTypeTemp = dedeArcTypeService.getBaseMapper().selectOne(queryArcTypeWrapper);
            if (dedeArcTypeTemp == null) {
                return Result.ok()
                        .msg("无数据")
                        .data(TOPICLIST.getValue(), null)
                        .data(PAGE_TOTAL, 0)
                        .machineName(MachineHelper.getMachineName())
                        .elapsed(System.currentTimeMillis() - timeMillis);
            }

            String writer = archivesVO.getWriter();
            if (StringUtils.isEmpty(writer)) {
                return Result.error().msg("工号不可为空!!");
            }
            // 查询总记录数
            int totalCount = this.count(new QueryWrapper<DedeArchives>().eq("writer", writer)
                    .eq("Upper", 1)
                    .eq("typeid", dedeArcTypeTemp.getId())
                    .orderByDesc("id"));
            List<DedeArchives> dedeArchives = this.list(new QueryWrapper<DedeArchives>()
                    .eq("writer", writer)
                    .eq("Upper", 1)
                    .eq("typeid", dedeArcTypeTemp.getId())
                    .orderByDesc("id")
                    .last("limit " + (archivesVO.getPage() - 1) * archivesVO.getPagesize() + "," + archivesVO.getPagesize()));
            if (CollectionUtils.isEmpty(dedeArchives)) {
                return Result.ok()
                        .msg("无数据")
                        .data(TOPICLIST.getValue(), null)
                        .data(PAGE_TOTAL, 0)
                        .machineName(MachineHelper.getMachineName())
                        .elapsed(System.currentTimeMillis() - timeMillis);
            } else {
                List<Integer> archivesIds = dedeArchives.stream()
                        .map(DedeArchives::getId)
                        .filter(Objects::nonNull)
                        .collect(Collectors.toList());
                List<DedeAddonArticle> addonArticles = dedeAddonArticleService.list(new QueryWrapper<DedeAddonArticle>()
                        .in("aid", archivesIds)
                        .orderByDesc("aid"));
                if (!CollectionUtils.isEmpty(addonArticles)) {
                    ArrayList<String> list = new ArrayList<>();
                    addonArticles.forEach(e -> {
                        String body = e.getBody();
                        StringBuilder sb = new StringBuilder(body);
                        // 前面已过滤 所有的专题都是上架(Upper=1)的 直接设置uppper:1
                        sb.insert(sb.indexOf("{") + 1, "\"upper\":1,");
                        list.add(sb.toString());
                    });
                    return Result.ok().msg("成功").data(TOPICLIST.getValue(), list)
                            .total(totalCount)
                            .data(PAGE_TOTAL, (int) Math.ceil((double) totalCount / archivesVO.getPagesize()))
                            .machineName(MachineHelper.getMachineName())
                            .elapsed(System.currentTimeMillis() - timeMillis);
                } else {
                    return Result.ok().msg("无数据");
                }
            }

        }
        // 如果查询的是合集则返回合集
        if (Objects.nonNull(archivesVO.getOtype())&&archivesVO.getOtype().equals(SpecialTopicEnum.CGJZTHJ.getValue())){
            DedeArcType dedeArcTypeTemp = dedeArcTypeService.query()
                    .eq("city", archivesVO.getCityen())
                    .eq("houseagent", "cgjzthj")
                    .eq("typename", "C管家专题合集")
                    .one();
            if (dedeArcTypeTemp == null) {
                return Result.ok()
                        .msg("无数据")
                        .data(TOPICCOLLECTIONLIST.getValue(), null)
                        .data(PAGE_TOTAL, 0)
                        .machineName(MachineHelper.getMachineName())
                        .elapsed(System.currentTimeMillis() - timeMillis);
            }

            String writer = archivesVO.getWriter();
            if (StringUtils.isEmpty(writer)) {
                return Result.error().msg("工号不可为空!!");
            }
            // 查询总记录数
            int totalCount = this.count(new QueryWrapper<DedeArchives>().eq("writer", writer)
                    .eq("Upper", 1)
                    .eq("typeid", dedeArcTypeTemp.getId())
                    .orderByDesc("id"));
            List<DedeArchives> dedeArchives = this.list(new QueryWrapper<DedeArchives>()
                    .eq("writer", writer)
                    .eq("Upper", 1)
                    .eq("typeid", dedeArcTypeTemp.getId())
                    .orderByDesc("id")
                    .last("limit " + (archivesVO.getPage() - 1) * archivesVO.getPagesize() + "," + archivesVO.getPagesize()));
            if (CollectionUtils.isEmpty(dedeArchives)) {
                return Result.ok()
                        .msg("无数据")
                        .data(TOPICLIST.getValue(), null)
                        .data(PAGE_TOTAL, 0)
                        .machineName(MachineHelper.getMachineName())
                        .elapsed(System.currentTimeMillis() - timeMillis);
            } else {
                List<Integer> archivesIds = dedeArchives.stream()
                        .map(DedeArchives::getId)
                        .filter(Objects::nonNull)
                        .collect(Collectors.toList());
                List<DedeAddonArticle> addonArticles = dedeAddonArticleService.list(new QueryWrapper<DedeAddonArticle>()
                        .in("aid", archivesIds)
                        .orderByDesc("aid"));
                if (!CollectionUtils.isEmpty(addonArticles)) {
                    ArrayList<String> list = new ArrayList<>();
                    addonArticles.forEach(e -> {
                        String body = e.getBody();
                        StringBuilder sb = new StringBuilder(body);
                        // 前面已过滤 所有的专题都是上架(Upper=1)的 直接设置uppper:1
                        sb.insert(sb.indexOf("{") + 1, "\"upper\":1,");
                        list.add(sb.toString());
                    });
                    return Result.ok().msg("成功").data(TOPICCOLLECTIONLIST.getValue(), list)
                            .total(totalCount)
                            .data(PAGE_TOTAL, (int) Math.ceil((double) totalCount / archivesVO.getPagesize()))
                            .machineName(MachineHelper.getMachineName())
                            .elapsed(System.currentTimeMillis() - timeMillis);
                } else {
                    return Result.ok().msg("无数据");
                }
            }
        }
        // 如果查询的是资讯 则返回资讯
        List<ToViewArchivesDTO> toViewArchivesDTOList = new ArrayList<>();
        // 先查询数量再分页
        // 总条数
        int total = this.baseMapper.countArchivesByCondition(archivesVO);
        if (total == 0) {
            return Result.ok().msg("无数据").data(NEWS_LIST, null)
                    .data(PAGE_TOTAL, 0).machineName(MachineHelper.getMachineName()).elapsed(System.currentTimeMillis() - timeMillis);
        }
        int pageSize = archivesVO.getPagesize();
        // 总页数
        int pageTotal = 0;
        if (total % pageSize != 0) {
            pageTotal = (total / pageSize) + 1;
        }
        if (total % pageSize == 0) {
            pageTotal = (total / pageSize);
        }
        /*
         * 查询的page从0开始  limit a,b
         * a= (page-1)*size
         * b= size
         */
        if (archivesVO.getPage() < 1) {
            archivesVO.setPage(1);
        }
        // 当要查询的页数大于总页数的时候。返回无数据 (其实唔觉得我之前的做法可能更好。因为确实是有数据的，只是页数操过了)
        if (archivesVO.getPage() > pageTotal) {
            return Result.ok().msg("无数据").machineName(MachineHelper.getMachineName()).data(NEWS_LIST, null)
                    .total(0).data(PAGE_TOTAL, 0).elapsed(System.currentTimeMillis() - timeMillis);
        }

        /*
         * 按道理不应该这么操作。但是我不想在sql语句里面计算。就把计算挪到这里
         */
        archivesVO.setPage((archivesVO.getPage() - 1) * pageSize);

        // limit参与查询
        List<ArchivesDTO> list = this.baseMapper.listArchivesByCondition(archivesVO);

        /*
         * 漫天过海，进行转换
         */

        for (ArchivesDTO archivesDTO : list) {
            ToViewArchivesDTO toViewArchivesDTO = new ToViewArchivesDTO();
            TranslateArchivesDTOHelper.translate(archivesDTO, archivesVO, toViewArchivesDTO);
            // 这个typedir不取数据库的字段，也是拼接的
            toViewArchivesDTO.setTypeDir(toViewArchivesDTO.getFilename());
            toViewArchivesDTOList.add(toViewArchivesDTO);
        }
        timeMillis = System.currentTimeMillis() - timeMillis;
        return Result.ok().data(NEWS_LIST, toViewArchivesDTOList)
                .total(total).data(PAGE_TOTAL, pageTotal).elapsed(timeMillis).machineName(MachineHelper.getMachineName());
    }

    /************************************************ 测试接口，过会需要删除 BEGIN ************************************************/
    @Override
    public Result listArchivesByConditionTest(ArchivesVO archivesVO) {
        // 计算耗时
        long timeMillis = System.currentTimeMillis();

        try {
            FillVoHelper.changeVoSpaceToNull(archivesVO);
        } catch (IllegalAccessException e) {
            log.error("DedeArchivesServiceImpl里listArchivesByCondition()方法将archivesVO空格转化为null出错", e);
        }

        /*
         * 获取文章列表 接口二
         * 设置分页参数
         * 默认page=1，pagesize=15，order=0,isdesc=0 upper默认值是1
         */
        if (archivesVO.getPage() == null) {
            archivesVO.setPage(1);
        }
        if (archivesVO.getPagesize() == null) {
            archivesVO.setPagesize(15);
        }
        if (archivesVO.getOrder() == null) {
            archivesVO.setOrder(0);
        }
        if (archivesVO.getIsdesc() == null) {
            archivesVO.setIsdesc(0);
        }
        if (archivesVO.getUpper() == null) {
            archivesVO.setUpper(1);
        }

        List<ToViewArchivesDTO> toViewArchivesDTOList = new ArrayList<>();
        // 先查询数量再分页
        // 总条数
        int total = this.baseMapper.countArchivesByCondition(archivesVO);
        if (total == 0) {
            return Result.ok().msg("无数据").data(NEWS_LIST, null)
                    .data(PAGE_TOTAL, 0).machineName(MachineHelper.getMachineName()).elapsed(System.currentTimeMillis() - timeMillis);
        }
        int pageSize = archivesVO.getPagesize();
        // 总页数
        int pageTotal = 0;
        if (total % pageSize != 0) {
            pageTotal = (total / pageSize) + 1;
        }
        if (total % pageSize == 0) {
            pageTotal = (total / pageSize);
        }
        /*
         * 查询的page从0开始  limit a,b
         * a= (page-1)*size
         * b= size
         */
        if (archivesVO.getPage() < 1) {
            archivesVO.setPage(1);
        }
        // 当要查询的页数大于总页数的时候。返回无数据 (其实唔觉得我之前的做法可能更好。因为确实是有数据的，只是页数操过了)
        if (archivesVO.getPage() > pageTotal) {
            return Result.ok().msg("无数据").machineName(MachineHelper.getMachineName()).data(NEWS_LIST, null)
                    .total(0).data(PAGE_TOTAL, 0).elapsed(System.currentTimeMillis() - timeMillis);
        }

        /*
         * 按道理不应该这么操作。但是我不想在sql语句里面计算。就把计算挪到这里
         */
        archivesVO.setPage((archivesVO.getPage() - 1) * pageSize);

        // limit参与查询
        List<ArchivesDTO> list = this.baseMapper.listArchivesByCondition(archivesVO);

        /*
         * 漫天过海，进行转换
         */

        for (ArchivesDTO archivesDTO : list) {
            ToViewArchivesDTO toViewArchivesDTO = new ToViewArchivesDTO();
            TranslateArchivesDTOHelper.translate(archivesDTO, archivesVO, toViewArchivesDTO);
            // 这个typedir不取数据库的字段，也是拼接的
            toViewArchivesDTO.setTypeDir(toViewArchivesDTO.getFilename());
            toViewArchivesDTOList.add(toViewArchivesDTO);
        }
        timeMillis = System.currentTimeMillis() - timeMillis;
        return Result.ok().data(NEWS_LIST, toViewArchivesDTOList)
                .total(total).data(PAGE_TOTAL, pageTotal).elapsed(timeMillis).machineName(MachineHelper.getMachineName());
    }

    /************************************************ 测试接口，过会需要删除 END ************************************************/

    @Override
    public ListResult getNewsContentById(Integer id) {
        long time = System.currentTimeMillis();
        /*
         * id 精准查询其实应该是只有一个值
         */
        List<NewsContentDTO> newsContentDTO = this.baseMapper.getNewsContentById(id);
        ToViewNewsContentDTO toViewNewsContentDTO = new ToViewNewsContentDTO();
        if (newsContentDTO.isEmpty()) {
            return ListResult.ok().msg("无数据").result(toViewNewsContentDTO).total(0).elapsed(0L);
        }

        /*
         * 漫天过海，偷梁换柱
         * 本来可以不需要的，但是因为弄错了文档。多写点冗余的东西
         */

        BeanUtils.copyProperties(newsContentDTO.get(0), toViewNewsContentDTO);
        toViewNewsContentDTO.setTypeid2(Integer.valueOf(newsContentDTO.get(0).getTypeid()));
        toViewNewsContentDTO.setPubDate(newsContentDTO.get(0).getPubdate().toString());
        toViewNewsContentDTO.setSenddate(newsContentDTO.get(0).getSenddate().toString());


        time = System.currentTimeMillis() - time;
        return ListResult.ok().result(toViewNewsContentDTO).msg("成功").elapsed(time).total(1);
    }

    @Override
    public Integer addClick(Integer id) {
        return this.baseMapper.addClick(id);
    }

    /**
     * 将文章状态改为上架状态 对接接口https://news.centanet.com/api/WechatUpdate
     *
     * @param wechatUpdateVO 封装页面参数
     * @return 返回统一返回格式
     */
    @Override
    public Result weChatUpdate(WechatUpdateVO wechatUpdateVO) {
        long time = System.currentTimeMillis();

        DedeArchives dedeArchives = new DedeArchives();
        dedeArchives.setId(wechatUpdateVO.getNewsid());
        // 标题
        if (wechatUpdateVO.getTitle() != null) {
            dedeArchives.setTitle(wechatUpdateVO.getTitle());
        }
        // 资讯摘要
        if (wechatUpdateVO.getDescription() != null) {
            dedeArchives.setDescription(wechatUpdateVO.getDescription());
        }
        // 经纪人对应writer字段
        if (wechatUpdateVO.getHouseagent() != null) {
            dedeArchives.setWriter(wechatUpdateVO.getHouseagent());
        }

        // 上架状态
        dedeArchives.setUpper(1);
        //取当前时间的前10位
        Integer tempTime = Integer.valueOf(String.valueOf(System.currentTimeMillis()).substring(0, 10));
        dedeArchives.setPubDate(tempTime);
        dedeArchives.setSendDate(tempTime);
        boolean arch = this.updateById(dedeArchives);
        if (!arch) {
            return Result.error().msg("该资讯id不存在");
        }
        time = System.currentTimeMillis() - time;
        return Result.ok().msg("更新成功").data("Status", 1).machineName(MachineHelper.getMachineName()).elapsed(time).total(1);
    }

    /**
     * 删除文章（文章下架）
     * 对应接口：https://news.centanet.com/api/WechatDelete
     *
     * @param id 文章id
     * @return 返回统一返回格式的结果
     */
    @Override
    public Result weChatDelete(Integer id) {
        long time = System.currentTimeMillis();

        DedeArchives dedeArchives = new DedeArchives();
        dedeArchives.setId(id);
        dedeArchives.setUpper(0);
        boolean deleted = this.updateById(dedeArchives);

        time = System.currentTimeMillis() - time;
        if (deleted) {
            return Result.ok().msg("删除成功").data("Status", 0).machineName(MachineHelper.getMachineName()).elapsed(time).total(1);
        }
        return Result.error().msg("该文章id不存在，请检查参数").machineName(MachineHelper.getMachineName()).elapsed(time);
    }







    @Override
    public Result deleteTopic(String writer, String id, String cityen,String otype) {
        DedeArcType arcType = getDedeArcType(cityen,otype);
        /*DedeArcType arcType = dedeArcTypeService.query()
                .eq("city", cityen)
                .eq("houseAgent", "cgjzt")
                .eq("typename", "C管家专题")
                .one();*/
        if (Objects.isNull(arcType)) {
            return Result.error().msg("该城市没有开通专题");
        }
        List<DedeArchives> list = this.list(new QueryWrapper<DedeArchives>()
                .eq("writer", writer)
                .eq("typeid", arcType.getId()));
        // 每个经纪人只能修改自己创建的专题
        if (!CollectionUtils.isEmpty(list)) {
            Set<Integer> set = list.stream().map(DedeArchives::getId).collect(Collectors.toSet());
            if (!set.contains(Integer.valueOf(id))) {
                log.error("工号：{} 试图删除别人创建的专题", writer);
                return Result.error().msg("此专题不存在或者不是您创建的");
            }
            List<DedeArchives> list2 = list.stream().filter(e -> e.getId().equals(Integer.valueOf(id)) && e.getUpper().equals(0)).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(list2)) {
                return Result.error().msg("此专题已下架!!");
            }
            boolean update = this.update().eq("id", id).set("Upper", 0).update();
            if (update) {
                log.info("删除(下架)专题成功");
                return Result.ok().data("id", id);
            }
        }
        log.error("删除(下架)专题失败");
        return Result.error();
    }


    @Override
    public ListResult getSpecialTopicById(String writer, String id, String cityen,String type) {
        long l = System.currentTimeMillis();
        DedeArcType dedeArcType = getDedeArcType(cityen,type);
        /*DedeArcType dedeArcType = dedeArcTypeService.query()
                .eq("city", cityen)
                .eq("typename", "C管家专题")
                .eq("houseAgent", "cgjzt")
                .select("id")
                .one();*/
        if (dedeArcType == null) {
            return ListResult.error()
                    .msg("该城市没有开通专题合集")
                    .elapsed(System.currentTimeMillis() - l);
        }
        Integer typeId = dedeArcType.getId();
        List<DedeArchives> list = this.query()
                .eq("writer", writer)
                .eq("typeid", typeId)
                .eq("id", id)
                .eq("Upper",1)
                .select("id", "Upper")
                .list();
        if (CollectionUtils.isEmpty(list)) {
            // 小程序同事要求返回这样的
            Gson gson = new GsonBuilder().serializeNulls().create();
            String s = gson.toJson(new SpecialTopicVo().setTopicTemplate(new TopicTemplate()));
            StringBuilder sb = new StringBuilder(s);
            sb.insert(sb.indexOf("{") + 1, "\"upper\":" + 0 + ",");
            return ListResult.ok()
                    .result(sb.toString())
                    .elapsed(System.currentTimeMillis() - l);
        }
        Set<Integer> set = list.stream().map(DedeArchives::getId).filter(Objects::nonNull).collect(Collectors.toSet());
        if (!set.contains(Integer.valueOf(id))) {
            return ListResult.error()
                    .msg("您没有查询权限")
                    .elapsed(System.currentTimeMillis() - l);
        }
        DedeAddonArticle dedeAddonArticle = dedeAddonArticleService.query().select("body").eq("aid", id).one();

        if (dedeAddonArticle == null) {
            log.error("出现脏数据 专题详情aid：{}", id);
            return ListResult.error()
                    .msg("该专题不存在: id:{}" + id)
                    .elapsed(System.currentTimeMillis() - l);

        }
        StringBuilder sb = new StringBuilder(dedeAddonArticle.getBody());
        sb.insert(sb.indexOf("{") + 1, "\"upper\":" + list.get(0).getUpper() + ",");
        String detail = sb.toString();
        return ListResult.ok()
                .result(detail);
    }

    /**
     * 对应接口https://news.centanet.com/api/SendRequest
     *
     * @param sendRequestVO 参数列表
     * @return 直接返回结果。不用二次处理
     * <p>
     * 这里要更新或插入三张表（有先后顺序）：arctype表，archives表，addonarticle表
     */
    @Override
    public Result sendRequest(SendRequestVO sendRequestVO) {
        long time = System.currentTimeMillis();
        Document document = JsoupHelper.getDocumentByUrl(sendRequestVO.getUrl());
        // 默认的封面图片
        String myLitPic = "https://pic.centanet.com/other/news/uploads/170217/211f21f95201442.jpg";
        // 如果文章有封面图片，就设置一个封面图片
        if (JsoupHelper.getFirstImage(document) != null) {
            myLitPic = JsoupHelper.getFirstImage(document);
        }
        String text = document.text();

        // 获取有效的DOC
        Document documentWithoutScriptAndMeta = JsoupHelper.getDocumentWithoutScriptAndMeta(document);


        // 手写 先更新或插入type表,获取type的id
        // 查询是否存在，如果存在，则更新。否则插入
        // 之前typename是c管家 现在改成中原找房助手
        Wrapper<DedeArcType> queryArcTypeWrapper;
        if (sendRequestVO.getSource().equals("cmanager_bjfx")) {
            queryArcTypeWrapper = new QueryWrapper<DedeArcType>().eq("city", sendRequestVO.getCityen())
                    .eq("houseagent", "cgj").eq("typename", "京找房");
        } else {
            queryArcTypeWrapper = new QueryWrapper<DedeArcType>().eq("city", sendRequestVO.getCityen())
                    .eq("houseagent", "cgj").eq("typename", "中原找房助手");
        }


        DedeArcType dedeArcTypeTemp = dedeArcTypeService.getBaseMapper().selectOne(queryArcTypeWrapper);
        // 如果为空说明没有数据。我需要手动插入
        if (dedeArcTypeTemp == null) {
            DedeArcType dedeArcType = new DedeArcType();
            dedeArcType.setSortRank(50);
            // 之前typename是c管家 现在改成中原找房助手 另外根据source判断是京找房还是中原找房助手
            if (sendRequestVO.getSource().equals("cmanager_bjfx")) {
                dedeArcType.setTypename("京找房");
            } else {
                dedeArcType.setTypename("中原找房助手");
            }
            dedeArcType.setCity(sendRequestVO.getCityen());
            dedeArcType.setHouseAgent("cgj");
            dedeArcType.setTopId(0);
            dedeArcTypeService.save(dedeArcType);
            dedeArcTypeTemp = dedeArcType;
        }
        // type表搞定.最后获取typeid
        Integer typeId = dedeArcTypeTemp.getId();

        // 下面处理archives表：这个表是新增操作，没有那么多花里胡哨了
        DedeArchives dedeArchives = new DedeArchives();
        dedeArchives.setTypeId(typeId);
        dedeArchives.setFlag("content");
        //dedeArchives.setTitle(text);   //完整标题
        dedeArchives.setTitle(text.substring(0, Math.min(29, text.indexOf(' '))));
        // 这个HouseAgent才是作者。接口设计的不是很合理 下次这种东西如果开开始就规定好。也不用现在去校验了
        if (sendRequestVO.getHouseagent() != null && (!"".equals(sendRequestVO.getHouseagent()))) {
            dedeArchives.setWriter(sendRequestVO.getHouseagent());
        }
        // 进行非空判断
        if (sendRequestVO.getSource() != null && (!"".equals(sendRequestVO.getSource()))) {
            dedeArchives.setSource(sendRequestVO.getSource());
        }

        // 设置图片
        dedeArchives.setLitPic(myLitPic);
        dedeArchives.setUpper(0);
        //设置创建时间
        Integer tempTime = Integer.valueOf(String.valueOf(System.currentTimeMillis()).substring(0, 10));
        dedeArchives.setPubDate(tempTime);
        dedeArchives.setSendDate(tempTime);

        boolean b = this.save(dedeArchives);
        if (!b) {
            Result.error().msg("插入DedeArchives表失败");
        }
        // 这个就是那个要返回的文章id
        Integer archiveId = dedeArchives.getId();

        // 现在轮到文章主体了的更新了 表dede_addonarticle
        DedeAddonArticle dedeAddonArticle = new DedeAddonArticle();
        dedeAddonArticle.setAid(archiveId);
        dedeAddonArticle.setTypeId(typeId);

        //文章主体部分(2026.2.27日注释 因为其会导入一些不是文章主体的内容在页头以及页尾部分 需做正文提取)
        //dedeAddonArticle.setBody(documentWithoutScriptAndMeta.toString());

        //入库前做一次正文提取:优先微信js_content 避免将页头以及页尾部分存进去
        dedeAddonArticle.setBody(JsoupHelper.getArticleBodyHtml(documentWithoutScriptAndMeta, sendRequestVO.getUrl()));

        boolean b2 = dedeAddonArticleService.save(dedeAddonArticle);
        if (!b2) {
            return Result.error().msg("插入表dede_addonarticle失败");
        }
        time = System.currentTimeMillis() - time;
        // 接口定义有点奇怪，明明返回的是文章id，但是返回参数叫typeid
        return Result.ok().data("typeid", archiveId).machineName(MachineHelper.getMachineName()).elapsed(time);
    }

    @Override
    @Transactional
    public Result createOrUpdateSpecialTopic(SpecialTopicVo vo) {
        if (vo.getId() == null) {
            return this.createSpecialTopic(vo);
        } else {
            return this.updateSpecialTopic(vo);
        }
    }

    private Result updateSpecialTopic(SpecialTopicVo vo) {
        Integer aid = vo.getId();
        String writer = vo.getWriter();
        String cityen = vo.getCityen();
        DedeArcType arcType = getDedeArcType(cityen,vo.getOtype());
        if (Objects.isNull(arcType)) {
            return Result.error().msg("该城市未开通专题!!");
        }
        List<DedeArchives> list = this.list(new QueryWrapper<DedeArchives>().eq("writer", writer).eq("typeid", arcType.getId()));
        // 每个经纪人只能修改自己创建的专题
        if (!CollectionUtils.isEmpty(list)) {
            Set<Integer> set = list.stream().map(DedeArchives::getId).collect(Collectors.toSet());
            if (!set.contains(aid)) {
                log.error("工号：{}试图修改别人创建的专题");
                return Result.error().msg("此专题或合集不存在或者不是您创建的!!");
            }
            List<DedeArchives> collect = list.stream().filter(
                    e -> e.getId().equals(aid) && e.getUpper().equals(1)).collect(Collectors.toList());
            DedeArchives dedeArchives = collect.get(0);
            if (Objects.isNull(dedeArchives)) {
                return Result.error().msg("此专题或合集已下架!!");
            }
            Gson gson = new Gson();
            String s = gson.toJson(vo);
            boolean b = dedeAddonArticleService.update(new UpdateWrapper<DedeAddonArticle>().eq("aid", aid).set("body", s));
            return b ? Result.ok().data("topicId", aid) : Result.error();
        }
        return Result.error().msg("你没有可更新的专题");

    }

    /**
     * @param
     * @return 根据otype获取对应的类型（C管家专题或C管家专题合集）
     */
    private DedeArcType getDedeArcType(String cityen, String otype) {
        DedeArcType arcType = new DedeArcType();
        if (otype != null && otype.equals(CGJZT.getValue())) {
            arcType = dedeArcTypeService.query()
                    .eq("city", cityen)
                    .eq("houseAgent", "cgjzt")
                    .eq("typename", "C管家专题")
                    .one();
        }
        if (otype != null && otype.equals(CGJZTHJ.getValue())) {
            arcType = dedeArcTypeService.query()
                    .eq("city", cityen)
                    .eq("houseAgent", "cgjzthj")
                    .eq("typename", "C管家专题合集")
                    .one();
        }
        return arcType;
    }

    /**
     * 创建专题
     *
     * @param vo
     * @return
     */
    private Result createSpecialTopic(SpecialTopicVo vo) {
        // c管家保存的专题类型
        // 先更新或插入type表,获取type的id
        // 查询是否存在，如果存在，则更新。否则插入
        Wrapper<DedeArcType> queryArcTypeWrapper = new QueryWrapper<DedeArcType>();
        // 根据otype决定是专题还是合集的类型
        if (vo.getOtype().equals(SpecialTopicEnum.CGJZT.getValue())) {
            queryArcTypeWrapper = new QueryWrapper<DedeArcType>().eq("city", vo.getCityen())
                    .eq("houseAgent", "cgjzt").eq("typename", "C管家专题");
        }
        if (vo.getOtype().equals(SpecialTopicEnum.CGJZTHJ.getValue())) {
            queryArcTypeWrapper = new QueryWrapper<DedeArcType>().eq("city", vo.getCityen())
                    .eq("houseAgent", "cgjzthj").eq("typename", "C管家专题合集");
        }
        DedeArcType dedeArcTypeTemp = dedeArcTypeService.getBaseMapper().selectOne(queryArcTypeWrapper);
        // 如果为空说明没有数据。我需要手动插入
        if (dedeArcTypeTemp == null) {
            DedeArcType dedeArcType = new DedeArcType();
            dedeArcType.setSortRank(51);
            if (vo.getOtype().equals(SpecialTopicEnum.CGJZT.getValue())) {
                dedeArcType.setTypename("C管家专题");
                dedeArcType.setHouseAgent("cgjzt");
            }
            if (vo.getOtype().equals(SpecialTopicEnum.CGJZTHJ.getValue())) {
                dedeArcType.setTypename("C管家专题合集");
                dedeArcType.setHouseAgent("cgjzthj");
            }
            dedeArcType.setCity(vo.getCityen());

            dedeArcType.setTopId(0);
            dedeArcTypeService.save(dedeArcType);
            dedeArcTypeTemp = dedeArcType;
        }
        // type表搞定.最后获取typeid
        Integer arcTypeId = dedeArcTypeTemp.getId();
        //此处是对archives表做处理
        DedeArchives dedeArchives = new DedeArchives();
        Integer tempTime = Integer.valueOf(String.valueOf(System.currentTimeMillis()).substring(0, 10));
        dedeArchives.setTypeId(arcTypeId)
                .setWriter(vo.getWriter())
                .setSortRank(0)
                .setFlag("content")
                .setClick(0)
                .setTitle("中原找房助手业务专家专题")
                .setSource("cmanager")
                .setLitPic("")
                .setPubDate(tempTime)
                .setSendDate(tempTime)
                .setKeywords("")
                .setDescription("")
                .setLabel("")
                .setUpper(1)
                .setShareTitle("");
        boolean save = this.save(dedeArchives);
        if (save) {
            Integer topicId = dedeArchives.getId();
            DedeAddonArticle addonArticle = new DedeAddonArticle();
            Gson gson = new Gson();
            vo.setId(topicId);
            String s = gson.toJson(vo);
            addonArticle.setBody(s);
            addonArticle.setAid(topicId);
            boolean b = dedeAddonArticleService.save(addonArticle);
            return b ? Result.ok().data("topicId", topicId) : Result.error();
        } else {
            return Result.error();
        }
    }

    @Override
    public Result getnewsrelaterID(NewsRelatedVO newsRelatedVO) {
        long timeMill = System.currentTimeMillis();
        Integer ListNewsID = this.baseMapper.NewsContentID(newsRelatedVO);
        if (ListNewsID == null) {
            return Result.ok().msg("无数据").data("newsid", ListNewsID).total(0).elapsed(0L);
        }
        timeMill = System.currentTimeMillis() - timeMill;
        return Result.ok().data("newsid", ListNewsID).msg("成功").machineName(MachineHelper.getMachineName()).elapsed(timeMill);
    }
}
