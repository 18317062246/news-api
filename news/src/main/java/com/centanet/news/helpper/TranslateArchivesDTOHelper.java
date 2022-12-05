package com.centanet.news.helpper;

import com.centanet.news.entity.dto.ArchivesDTO;
import com.centanet.news.entity.dto.LabelListDTO;
import com.centanet.news.entity.dto.ToViewArchivesDTO;
import com.centanet.news.entity.vo.ArchivesVO;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.BeanUtils;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/8 8:56
 * 作用是为了转化 ArchivesDTO为ToViewArchivesDTO
 */
public class TranslateArchivesDTOHelper {
    private TranslateArchivesDTOHelper() {
    }

    /**
     * label转换成labelList
     */
    public static List<LabelListDTO> translateLabel(String label) {
        String[] labels = label.split(";");
        List<LabelListDTO> labelListDTOList = new ArrayList();
        String[] var3 = labels;
        int var4 = labels.length;

        for(int var5 = 0; var5 < var4; ++var5) {
            String la = var3[var5];
            LabelListDTO labelListDTO = new LabelListDTO();
            String title = la.split(",")[0];
            labelListDTO.setTitle(title);
            if (la.split(",").length > 1) {
                String u = la.split(",")[1];
                labelListDTO.setUrl(u);
            } else {
                labelListDTO.setUrl("");
            }

            labelListDTOList.add(labelListDTO);
        }

        return labelListDTOList;
    }
    /**
     * filename 地址拼接
     */
    public static String translateFilename(String city, Integer aid) {
        return city + "/detail/" + aid + ".html";
    }
    public static String urlname;
    public static void translate(ArchivesDTO archivesDTO, ArchivesVO archivesVO, ToViewArchivesDTO toViewArchivesDTO) {
        BeanUtils.copyProperties(archivesDTO, toViewArchivesDTO);

        /*
         * filedname&filename这个属性需要手动转换
         * 2021-07-20  添加判断，当东三省+哈尔滨 时  把filename的dss转为当前城市
         */
        if (archivesVO.getPlatform() != null && "wechat".equals(archivesVO.getPlatform())){
            urlname = "https://news.centanet.com/m/";
        }

        if (archivesVO.getPlatform() != null && !"wechat".equals(archivesVO.getPlatform())){
            urlname = "https://news.centanet.com/";
        }

        toViewArchivesDTO.setFilename(translateFilename(archivesVO.getCityen(), archivesDTO.getId()));
        toViewArchivesDTO.setFieldname(urlname + translateFilename(archivesVO.getCityen(), archivesDTO.getId()));
//        if("dss".equals(archivesDTO.getCity())){
//            toViewArchivesDTO.setFilename(translateFilename(archivesVO.getCityen(), archivesDTO.getId()));
//            toViewArchivesDTO.setFieldname(urlname + translateFilename(archivesVO.getCityen(), archivesDTO.getId()));
//        }
//
//        if (!"dss".equals(archivesDTO.getCity())){
//            toViewArchivesDTO.setFilename(translateFilename(archivesDTO.getCity(),archivesDTO.getId()));
//            toViewArchivesDTO.setFieldname(urlname + translateFilename(archivesDTO.getCity(), archivesDTO.getId()));
//        }



        /*
         * labelList也需要手动转换
         */
        if (archivesDTO.getLabel() != null && !"".equals(archivesDTO.getLabel())) {
            toViewArchivesDTO.setLabelList(translateLabel(archivesDTO.getLabel()));
        }
        // 如果为空也要给个对象
        if (archivesDTO.getLabel() == null || "".equals(archivesDTO.getLabel())) {
            List<LabelListDTO> labelListDTOList = new ArrayList();
            toViewArchivesDTO.setLabelList(labelListDTOList);
        }

        /*
         * 数据库是非空属性，不需要空值校验
         */
        toViewArchivesDTO.setFullTitle(archivesDTO.getTitle());

        /*
         * litPic也要手动转
         */
        if (archivesDTO.getLitpic() != null) {
            toViewArchivesDTO.setLitPic(archivesDTO.getLitpic());
        }
        /*
         * typeId手动转
         */
        toViewArchivesDTO.setTypeId(archivesDTO.getTypeid());

        /*
         * typeDir手动转
         */
        toViewArchivesDTO.setTypeDir(archivesDTO.getTypedir());

        /*
         * PublishDate手动转
         */
        toViewArchivesDTO.setPubDate1(archivesDTO.getPubDate().toString());

        toViewArchivesDTO.setPublishDate2(archivesDTO.getPubDate().toString());
        /*
         * senddate手动转
         */
        toViewArchivesDTO.setSenddate(archivesDTO.getSenddate().toString());

    }
}
