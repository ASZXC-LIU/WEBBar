package hdc.edu.cn.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import hdc.edu.cn.domain.entity.Items;
import hdc.edu.cn.dto.ItemsDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ItemsMapper extends BaseMapper<Items> {
    IPage<ItemsDto> getItemGroup(@Param("page") Page<?> page,
                                    @Param("nameKeyword") String nameKeyword);


}

