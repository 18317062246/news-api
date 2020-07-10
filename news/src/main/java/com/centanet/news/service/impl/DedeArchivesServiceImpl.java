package com.centanet.news.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.centanet.common.Result;
import com.centanet.news.commom.ListResult;
import com.centanet.news.entity.DedeArcType;
import com.centanet.news.entity.DedeArchives;
import com.centanet.news.entity.dto.ArchivesDTO;
import com.centanet.news.entity.dto.NewsContentDTO;
import com.centanet.news.entity.dto.ToViewArchivesDTO;
import com.centanet.news.entity.dto.ToViewNewsContentDTO;
import com.centanet.news.entity.vo.ArchivesVO;
import com.centanet.news.entity.vo.WechatUpdateVO;
import com.centanet.news.helpper.*;
import com.centanet.news.mapper.DedeArchivesMapper;
import com.centanet.news.service.IDedeArcTypeService;
import com.centanet.news.service.IDedeArchivesService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
public class DedeArchivesServiceImpl extends ServiceImpl<DedeArchivesMapper, DedeArchives> implements IDedeArchivesService {

    @Autowired
    IDedeArcTypeService dedeArcTypeService;

    @Override
    public Result listArchivesByCondition(HttpServletRequest request,ArchivesVO archivesVO) {
        // 计算耗时
        Long timeMillis = System.currentTimeMillis();

        // 老规矩 平台和参数这两个参数必须有
        // 不区分大小写。获取参数
        Map<String, String> allParameterMap = RequestHelper.getAllParameterMap(request);
        // 验证平台和城市参数是否上传.以及验证平台是否支持
        Result result = RequestHelper.verifyCityOrPlatform(allParameterMap.get("cityen"),allParameterMap.get("platform"));
        // 如果不为空，说明已经出错了。直接返回掉
        if (result != null) {
            return result;
        }

        /**
         * 获取文章列表 接口二
         * 设置分页参数
         * 默认page=1，pagesize=15，order=0,isdesc=1 upper默认值是1
         */
        if (archivesVO.getPage() == null) {
            archivesVO.setPage(1);
        }
        if (archivesVO.getPageSize() == null) {
            archivesVO.setPageSize(15);
        }
        if (archivesVO.getOrder() == null) {
            archivesVO.setOrder(0);
        }
        if (archivesVO.getIsDesc() == null) {
            archivesVO.setIsDesc(1);
        }
        if (archivesVO.getUpper() == null) {
            archivesVO.setUpper(1);
        }

        //对Vo进行填充
        FillVoHelper.FillArchivesVo(allParameterMap,archivesVO);

        //先查询数量在分页
        // 总条数
        int total = this.baseMapper.countArchivesByCondition(archivesVO);

        int pageSize = archivesVO.getPageSize();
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
        for (int i= 0; i<list.size();i++) {
            ToViewArchivesDTO toViewArchivesDTO = new ToViewArchivesDTO();
            TranslateArchivesDTOHelper.translate(list.get(i),toViewArchivesDTO);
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
        Map<String,String> paramMap = RequestHelper.getParameterMap(request);
        Map<String,String> headMap = RequestHelper.getHeaderMap(request);

        /**
         * 验证平台和城市参数是否上传
         */
        String city = RequestHelper.getCity(paramMap,headMap);
        String platform = RequestHelper.getPlatform(paramMap,headMap);

        Result result = RequestHelper.verifyCityOrPlatform(city,platform);
        // 如果不为空，说明已经出错了。直接返回掉
        if (result != null) {
            return result;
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
        dedeArcType.setCity(city);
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
        Result result = RequestHelper.verifyCityOrPlatform(allParameterMap.get("cityen"),allParameterMap.get("platform"));
        // 如果不为空，说明已经出错了。直接返回掉
        if (result != null) {
            return result;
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
}
