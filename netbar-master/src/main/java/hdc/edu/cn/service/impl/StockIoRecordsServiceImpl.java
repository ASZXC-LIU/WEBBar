package hdc.edu.cn.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hdc.edu.cn.domain.entity.StockIoRecords;
import hdc.edu.cn.dto.StorageItemIoDTO;
import hdc.edu.cn.mapper.StockIoRecordsMapper;
import hdc.edu.cn.service.StockIoRecordsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StockIoRecordsServiceImpl extends ServiceImpl<StockIoRecordsMapper, StockIoRecords> implements StockIoRecordsService {
    @Autowired
    private StockIoRecordsMapper stockIORecordMapper;
    @Override
    public Page<StorageItemIoDTO> getStockByItemIdPaged(Long itemId, int pageNum, int pageSize) {
        // 开始分页
        Page<StorageItemIoDTO> page = new Page<>(pageNum, pageSize);
        IPage<StorageItemIoDTO> resultPage = stockIORecordMapper.getStorageItemStock(page, itemId);
        return (Page<StorageItemIoDTO>) resultPage;
    }
}
