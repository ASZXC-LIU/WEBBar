package hdc.edu.cn.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import hdc.edu.cn.domain.entity.StockIoRecords;
import hdc.edu.cn.dto.StorageItemIoDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StockIoRecordsMapper extends BaseMapper<StockIoRecords> {
    IPage<StorageItemIoDTO> getStorageItemStock(Page<?> page, @Param("itemId") Long itemId);

}

