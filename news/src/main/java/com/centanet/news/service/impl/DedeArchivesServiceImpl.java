package com.centanet.news.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.centanet.common.Result;
import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.DedeAddonArticle;
import com.centanet.news.entity.DedeArcType;
import com.centanet.news.entity.DedeArchives;
import com.centanet.news.entity.dto.ArchivesDTO;
import com.centanet.news.entity.dto.NewsContentDTO;
import com.centanet.news.entity.dto.ToViewArchivesDTO;
import com.centanet.news.entity.dto.ToViewNewsContentDTO;
import com.centanet.news.entity.vo.ArchivesVO;
import com.centanet.news.entity.vo.SendRequestVO;
import com.centanet.news.entity.vo.WechatUpdateVO;
import com.centanet.news.helpper.FillVoHelper;
import com.centanet.news.helpper.RequestHelper;
import com.centanet.news.helpper.TranslateArchivesDTOHelper;
import com.centanet.news.helpper.jsoup.JsoupHelper;
import com.centanet.news.mapper.DedeArchivesMapper;
import com.centanet.news.service.IDedeAddonArticleService;
import com.centanet.news.service.IDedeArcTypeService;
import com.centanet.news.service.IDedeArchivesService;
import org.jsoup.nodes.Document;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 邓天天
 * @since 2020-07-06
 */
@Service
@Transactional(rollbackFor=Exception.class)
public class DedeArchivesServiceImpl extends ServiceImpl<DedeArchivesMapper, DedeArchives> implements IDedeArchivesService {

    @Autowired
    IDedeArcTypeService dedeArcTypeService;

    @Autowired
    IDedeAddonArticleService dedeAddonArticleService;

    @Override
    public Result listArchivesByCondition(HttpServletRequest request,ArchivesVO archivesVO) {
        // 计算耗时
        Long timeMillis = System.currentTimeMillis();

        // 老规矩 平台和参数这两个参数必须有
        // 不区分大小写。获取参数
        Map<String, String> allParameterMap = RequestHelper.getAllParameterMap(request);
        // 验证平台和城市参数是否上传.以及验证平台是否支持
        String result = RequestHelper.verifyCityOrPlatform(allParameterMap.get("cityen"),allParameterMap.get("platform"));
        // 如果不为空，说明已经出错了。直接返回掉
        if (!"".equals(result)) {
            return Result.error().msg(result);
        }

        /**
         * 获取文章列表 接口二
         * 设置分页参数
         * 默认page=1，pagesize=15，order=0,isdesc=1 upper默认值是1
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
            archivesVO.setIsdesc(1);
        }
        if (archivesVO.getUpper() == null) {
            archivesVO.setUpper(1);
        }

        //对Vo进行填充
        try {
            FillVoHelper.fillVo(allParameterMap,archivesVO);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }

        //先查询数量在分页
        // 总条数
        int total = this.baseMapper.countArchivesByCondition(archivesVO);
        if (total ==0) {
            return Result.ok().msg("该条件下没有数据");
        }
        int pageSize = archivesVO.getPagesize();
        // 总页数
        int pageTotal = 0;
        if (total%pageSize !=0) {
            pageTotal = (total/pageSize) + 1;
        }
        if (total%pageSize ==0) {
            pageTotal = (total/pageSize);
        }
        /**
         * 查询的page从0开始  limit a,b
         * a= (page-1)*size
         * b= size
         */
        if (archivesVO.getPage()<1) {
            archivesVO.setPage(1);
        }
        if (archivesVO.getPage() > pageTotal) {
            archivesVO.setPage(pageTotal);
        }

        /**
         * 按道理不应该这么操作。但是我不想在sql语句里面计算。就把计算挪到这里
         */
        archivesVO.setPage((archivesVO.getPage()-1)*pageSize);

        // limit参与查询
        List<ArchivesDTO> list = this.baseMapper.listArchivesByCondition(archivesVO);


        /**
         * 漫天过海，进行转换
         */
        List<ToViewArchivesDTO> toViewArchivesDTOList = new ArrayList<>();
        for (ArchivesDTO archivesDTO : list) {
            ToViewArchivesDTO toViewArchivesDTO = new ToViewArchivesDTO();
            TranslateArchivesDTOHelper.translate(archivesDTO, toViewArchivesDTO);
            // 这个typedir不取数据库的字段，也是拼接的
            toViewArchivesDTO.setTypeDir(toViewArchivesDTO.getFilename());
            toViewArchivesDTOList.add(toViewArchivesDTO);
        }
        timeMillis = System.currentTimeMillis() - timeMillis;
        return Result.ok().machineName().data("NewsList:",toViewArchivesDTOList)
                .total(total).data("pageTotal",pageTotal).elapsed(timeMillis);
    }

    @Override
    public ListResult getNewsContentById(Integer id) {
        Long time = System.currentTimeMillis();
        /**
         * id 精准查询其实应该是只有一个值
         */
        List<NewsContentDTO> newsContentDTO = this.baseMapper.getNewsContentById(id);
        if (newsContentDTO.isEmpty()) {
            return ListResult.ok().msg("这个id没有对应的数据");
        }
        /**
         * 漫天过海，偷梁换柱
         */

        /**
         * 本来可以不需要的，但是因为弄错了文档。多写点冗余的东西
         */
        ToViewNewsContentDTO toViewNewsContentDTO = new ToViewNewsContentDTO();
        BeanUtils.copyProperties(newsContentDTO.get(0),toViewNewsContentDTO);
        toViewNewsContentDTO.setTypeid2(Integer.valueOf(newsContentDTO.get(0).getTypeid()));
        toViewNewsContentDTO.setPubDate(newsContentDTO.get(0).getPubdate().toString());


        time = System.currentTimeMillis() - time;
        return ListResult.ok().result(toViewNewsContentDTO).elapsed(time).total(1);
    }

    @Override
    public Integer addClick(Integer id) {
        return this.baseMapper.addClick(id);
    }

    @Override
    public Result weChatUpdate(HttpServletRequest request, WechatUpdateVO wechatUpdateVO) {
        Long time = System.currentTimeMillis();
        /**
         * 逻辑思路：参数全部从request获取，通过将K转成小写的形式
         * 这里有很多冗余代码。优化空间很大
         */
        Map<String,String> paramMap = RequestHelper.getAllParameterMap(request);

        /**
         * 验证平台和城市参数是否上传
         */


        String result = RequestHelper.verifyCityOrPlatform(paramMap.get("cityen"),paramMap.get("platform"));
        // 如果不为空，说明已经出错了。直接返回掉
        if (!"".equals(result)) {
            return Result.error().msg(result);
        }
        /**
         * 终于验证完了可以写业务逻辑了
         * 更新资讯
         */
        DedeArchives dedeArchives = new DedeArchives();
        // 资讯id
        if (paramMap.get("newsid") ==null) {
            return Result.error().msg("资讯id为空无法进行操作");
        }
        dedeArchives.setId(Integer.valueOf(paramMap.get("newsid")));
        // 标题
        if (paramMap.get("title") !=null) {
            dedeArchives.setTitle(paramMap.get("title"));
        }
        // 资讯摘要
        if (paramMap.get("description") != null){
            dedeArchives.setDescription(paramMap.get("description"));
        }

        // 上架状态
        dedeArchives.setUpper(1);
        boolean arch = this.updateById(dedeArchives);
        if (!arch) {
            return Result.error().msg("该资讯id可能不存在");
        }

        /**
         * 更新资讯类型表
         */
        // 先获取资讯类型的id
        dedeArchives = this.baseMapper.selectById(paramMap.get("newsid"));
        Integer typeId = dedeArchives.getTypeId();
        DedeArcType dedeArcType = new DedeArcType();
        dedeArcType.setId(typeId);
        // 经纪人编号
        if (paramMap.get("houseagent") !=null) {
            dedeArcType.setHouseAgent(paramMap.get("houseagent"));
        }
        //城市
        dedeArcType.setCity(paramMap.get("cityen"));
        boolean arcType = dedeArcTypeService.updateById(dedeArcType);
        if (!arcType) {
            return Result.ok().msg("该资讯资讯已经上架成功，但需要提醒该资讯与的栏目id（typeId） 无效");
        }

        time = System.currentTimeMillis() - time;
        return Result.ok().msg("资讯更新成功").machineName().elapsed(time).total(1);

    }

    /**
     * 删除文章（文章下架）
     * 对应接口：https://news.centanet.com/api/WechatDelete
     * @param request
     * @return
     */
    @Override
    public Result weChatDelete(HttpServletRequest request) {
        Long time = System.currentTimeMillis();

        Map<String, String> allParameterMap = RequestHelper.getAllParameterMap(request);

        // 验证平台和城市参数是否上传
        String result = RequestHelper.verifyCityOrPlatform(allParameterMap.get("cityen"),allParameterMap.get("platform"));
        // 如果不为空，说明已经出错了。直接返回掉
        if (!"".equals(result)) {
            return Result.error().msg(result);
        }

        /**
         * 真正的业务逻辑
         */
        String id = "newsid";
        if (allParameterMap.get(id) == null) {
            return Result.error().msg("参数错误：newsid为空");
        }
        DedeArchives dedeArchives = new DedeArchives();
        dedeArchives.setId(Integer.valueOf(allParameterMap.get(id)));
        dedeArchives.setUpper(0);
        boolean deleted = this.updateById(dedeArchives);

        time = System.currentTimeMillis() - time;
        if (deleted) {
            return Result.ok().msg("文章下架成功").machineName().elapsed(time).total(1);
        }
        return Result.error().msg("该文章id不存在，请检查参数").machineName().elapsed(time);
    }

    /**
     * 对应接口https://news.centanet.com/api/SendRequest
     *
     * @param sendRequestVO 参数列表
     * @return 直接返回结果。不用二次处理
     *
     * 这里要更新或插入三张表（有先后顺序）：arctype表，archives表，addonarticle表
     */
    @Override
    public Result sendRequest(SendRequestVO sendRequestVO) {
        Long time = System.currentTimeMillis();
        Document document = JsoupHelper.getDocumentByUrl(sendRequestVO.getUrl());

        if (sendRequestVO.getUrl() ==null){
            return Result.error().msg("请输入url参数");
        }
        // 默认的封面图片
        String myLitPic = "https://pic.centanet.com/other/news/uploads/170217/211f21f95201442.jpg";
        // 如果文章有封面图片，就设置一个封面图片
        if (JsoupHelper.getFirstImage(document) != null){
            myLitPic = JsoupHelper.getFirstImage(document);
        }
        // 获取有效的DOC
        Document documentWithoutScriptAndMeta = JsoupHelper.getDocumentWithoutScriptAndMeta(document);


        // 手写先更新或插入type表,获取type的id

        // 查询数量，如果存在，则更新。否则插入
        Wrapper<DedeArcType> queryArcTypeWrapper = new QueryWrapper<DedeArcType>().eq("city",sendRequestVO.getCityen())
                .eq("houseagent","cgj").eq("typename","C管家");

        DedeArcType dedeArcTypeTemp = dedeArcTypeService.getBaseMapper().selectOne(queryArcTypeWrapper);
        // 如果为空说明没有数据。我需要手动插入
        if (dedeArcTypeTemp == null) {
            DedeArcType dedeArcType = new DedeArcType();
            dedeArcType.setSortRank(50);
            dedeArcType.setTypename("C管家");
            dedeArcType.setCity(sendRequestVO.getCityen());
            dedeArcType.setHouseAgent("cgj");
            dedeArcType.setTopId(0);
            dedeArcTypeService.save(dedeArcType);
            dedeArcTypeTemp = dedeArcType;
        }
        // type表搞定。最后获取typeid
        Integer typeId = dedeArcTypeTemp.getId();

        // 下面处理archives表：这个表是新增操作，没有那么多花里胡哨了
        DedeArchives dedeArchives = new DedeArchives();
        dedeArchives.setTypeId(typeId);
        dedeArchives.setFlag("content");
        String text = document.text();
        dedeArchives.setTitle(text.substring(0,Math.min(29, text.indexOf(' '))));
        // 这个HouseAgent才是作者。接口设计的不是很合理 下次这种东西如果开开始就规定好。也不用现在去校验了
        if (sendRequestVO.getHouseagent()!=null && (!"".equals(sendRequestVO.getHouseagent()))){
            dedeArchives.setWriter(sendRequestVO.getHouseagent());
        }
        // 进行非空判断
        if (sendRequestVO.getSource()!=null && (!"".equals(sendRequestVO.getSource()))) {
            dedeArchives.setSource(sendRequestVO.getSource());
        }

        // 这个我还没想好怎么爬取。先将就用一张默认的图片
        dedeArchives.setLitPic(myLitPic);
        dedeArchives.setUpper(0);

        boolean b = this.save(dedeArchives);
        if (!b){
            Result.error().msg("插入DedeArchives表失败");
        }
        // 这个就是那个要返回的文章id
        Integer archiveId = dedeArchives.getId();

        // 现在轮到文章主体了的更新了 表dede_addonarticle
        DedeAddonArticle dedeAddonArticle = new DedeAddonArticle();
        dedeAddonArticle.setAid(archiveId);
        dedeAddonArticle.setTypeId(typeId);
        dedeAddonArticle.setBody(document.toString());
        boolean b2 = dedeAddonArticleService.save(dedeAddonArticle);
        if (!b2) {
            return Result.error().msg("插入表dede_addonarticle失败");
        }
        time = System.currentTimeMillis() - time;
        // 接口定义有点奇怪，明明返回的是文章id，但是返回参数叫Typeid
        return Result.ok().data("Typeid",archiveId).machineName().elapsed(time);
    }
}
