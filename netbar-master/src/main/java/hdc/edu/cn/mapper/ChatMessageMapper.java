package hdc.edu.cn.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import hdc.edu.cn.domain.entity.ChatMessage;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ChatMessageMapper extends BaseMapper<ChatMessage> {

}

