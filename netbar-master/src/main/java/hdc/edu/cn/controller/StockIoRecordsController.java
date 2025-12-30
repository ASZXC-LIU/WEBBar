package hdc.edu.cn.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import hdc.edu.cn.common.AjaxResult;
import hdc.edu.cn.domain.entity.StockIoRecords;
import hdc.edu.cn.dto.IoDto;

import hdc.edu.cn.dto.StorageItemIoDTO;
import hdc.edu.cn.service.StockIoRecordsService;
import hdc.edu.cn.service.VendorsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/io")
public class StockIoRecordsController {
    @Autowired
    private StockIoRecordsService stockIoRecordsService;
    @RequestMapping("/getIo")
    public AjaxResult getIoList(){

        return AjaxResult.success(stockIoRecordsService.list()
        );
    }

    @RequestMapping("/page")
    public AjaxResult page(@RequestBody IoDto IoDto){
        Page<StockIoRecords> page = new Page<>(IoDto.getPage(), IoDto.getPageSize());
        LambdaQueryWrapper<StockIoRecords> wrapper = new LambdaQueryWrapper<>();



        // 分页查询
        stockIoRecordsService.page(page, wrapper);

        return AjaxResult.success(page);
    }

    @RequestMapping("/addStockIoRecords")
    public AjaxResult addStockIoRecords(@RequestBody StockIoRecords io){

        return stockIoRecordsService.save(io)?AjaxResult.success("添加成功"):AjaxResult.error("添加失败");
    }

    @RequestMapping("/update")
    public AjaxResult update(@RequestBody StockIoRecords io){
        return stockIoRecordsService.updateById(io)?AjaxResult.success("修改成功"):AjaxResult.error("修改失败");
    }

    @RequestMapping("/deleteOne")
    public AjaxResult deleteOne(@RequestBody StockIoRecords io){
        return stockIoRecordsService.removeById(io)?AjaxResult.success("删除成功") : AjaxResult.error("删除失败");
    }

    @RequestMapping("/deleteMany")
    public AjaxResult deleteMany(@RequestBody Map<String, List<Long>> params){

        List<Long> ids = params.get("ids");
        if (ids == null || ids.isEmpty()) {
            return AjaxResult.error("请选择要删除的商品");
        }
        boolean result = stockIoRecordsService.removeByIds(ids);


        return result ? AjaxResult.success("删除成功") : AjaxResult.error("删除失败");

    }


    @GetMapping("/{itemId}")
    public AjaxResult getStockByItem(
            @PathVariable Long itemId,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        IPage<StorageItemIoDTO> dto = stockIoRecordsService.getStockByItemIdPaged(itemId, pageNum, pageSize);
        if(itemId == null ){
            return AjaxResult.error("请选择要查询的产品");
        }
        if (dto == null || dto.getRecords().isEmpty()) {
            return AjaxResult.error("未找到该产品");
        }
        return AjaxResult.success(dto);
    }


}
