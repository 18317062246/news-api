package com.centanet.news.helpper;

import com.centanet.news.entity.dto.NewsContentDTO;
import com.centanet.news.entity.dto.ToViewNewsContentDTO;
import org.springframework.beans.BeanUtils;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/8 17:40
 */
public class TranslateNewsContentDTOHelper {
    public static void translate(NewsContentDTO newsContentDTO, ToViewNewsContentDTO toViewNewsContentDTO){
        BeanUtils.copyProperties(newsContentDTO,toViewNewsContentDTO);
        toViewNewsContentDTO.setId2(newsContentDTO.getId());
        toViewNewsContentDTO.setTypeId2(newsContentDTO.getTypeid());
        toViewNewsContentDTO.setTypename2(newsContentDTO.getTypename());
    }
}
