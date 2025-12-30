package hdc.edu.cn.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import hdc.edu.cn.domain.entity.StockIoRecords;
import hdc.edu.cn.dto.StorageItemIoDTO;

public interface StockIoRecordsService extends IService<StockIoRecords> {
    public Page<StorageItemIoDTO> getStockByItemIdPaged(Long itemId, int pageNum, int pageSize);

    }

