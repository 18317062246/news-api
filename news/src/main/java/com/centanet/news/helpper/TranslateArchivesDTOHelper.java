package com.centanet.news.helpper;

import com.centanet.news.entity.dto.ArchivesDTO;
import com.centanet.news.entity.dto.LabelListDTO;
import com.centanet.news.entity.dto.ToViewArchivesDTO;
import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/8 8:56
 * 作用是为了转化 ArchivesDTO为ToViewArchivesDTO
 */
public class TranslateArchivesDTOHelper {
    private TranslateArchivesDTOHelper() {}

    /**
     * label转换成labelList
     */
    public static List<LabelListDTO> translateLabel(String label) {
        String[] labels = label.split(";");
        List<LabelListDTO> labelListDTOList = new ArrayList<>();
        for (String la: labels) {
            LabelListDTO labelListDTO = new LabelListDTO();
            String title = la.split(",")[0];
            labelListDTO.setTitle(title);
            if (la.split(",").length>1) {
                String u = la.split(",")[1];
                labelListDTO.setUrl(u);
            }else {
                labelListDTO.setUrl("");
            }
            labelListDTOList.add(labelListDTO);
        }

        return labelListDTOList;
    }
    /**
     * filename 地址拼接
     */
    public static String translateFilename(String city,Integer aid) {
        return city + "/detail/" + aid + ".html";
    }

    public static void translate(ArchivesDTO archivesDTO, ToViewArchivesDTO toViewArchivesDTO) {
        BeanUtils.copyProperties(archivesDTO,toViewArchivesDTO);
        /*
         * filename这个属性需要手动转换
         */
        toViewArchivesDTO.setFilename(TranslateArchivesDTOHelper.translateFilename(archivesDTO.getCity(),archivesDTO.getId()));
        /*
         * labelList也需要手动转换
         */
        if (archivesDTO.getLabel() != null && !"".equals(archivesDTO.getLabel())) {

            toViewArchivesDTO.setLabelList(TranslateArchivesDTOHelper.translateLabel(archivesDTO.getLabel()));
        }
        // 如果为空也要给个对象
        if (archivesDTO.getLabel() == null || "".equals(archivesDTO.getLabel())) {
            List<LabelListDTO> labelListDTOList = new ArrayList<>();
            toViewArchivesDTO.setLabelList(labelListDTOList);
        }

        /*
         * 数据库是非空属性，不需要空值校验
         */
        toViewArchivesDTO.setFullTitle(archivesDTO.getTitle());

        /*
         * litPic也要手动转
         */
        if (archivesDTO.getLitpic()!=null) {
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
         *fieldname手动转
         */
        toViewArchivesDTO.setFieldname("https://news.centanet.com/"+TranslateArchivesDTOHelper.translateFilename(archivesDTO.getCity(),archivesDTO.getId()));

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
