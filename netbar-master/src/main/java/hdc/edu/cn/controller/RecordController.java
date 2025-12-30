package hdc.edu.cn.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import hdc.edu.cn.common.AjaxResult;
import hdc.edu.cn.domain.entity.ItemTypes;
import hdc.edu.cn.domain.entity.Record;
import hdc.edu.cn.dto.RecordDto;
import hdc.edu.cn.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/record")
public class RecordController {
    @Autowired
    private RecordService recordService;
    @RequestMapping("/getRecord")
    public AjaxResult getIoList(){

        return AjaxResult.success(recordService.list()
        );
    }

    @RequestMapping("/page")
    public AjaxResult page(@RequestBody RecordDto RecordDto){
        Page<Record> page = new Page<>(RecordDto.getPage(), RecordDto.getPageSize());
        LambdaQueryWrapper<Record> wrapper = new LambdaQueryWrapper<>();
        // 如果 name 非空则模糊查询
        if (RecordDto.getUserId() != null && RecordDto.getUserId()!=0) {
            wrapper.like(Record::getUserId, RecordDto.getUserId());
        }

        // 分页查询
        recordService.page(page, wrapper);

        return AjaxResult.success(page);
    }

    @RequestMapping("/addRecord")
    public AjaxResult addRecord(@RequestBody Record record){

        return recordService.save(record)?AjaxResult.success("添加成功"):AjaxResult.error("添加失败");
    }

    @RequestMapping("/update")
    public AjaxResult update(@RequestBody Record record){
        return recordService.updateById(record)?AjaxResult.success("修改成功"):AjaxResult.error("修改失败");
    }

    @RequestMapping("/deleteOne")
    public AjaxResult deleteOne(@RequestBody Record record){
        return recordService.removeById(record)?AjaxResult.success("删除成功") : AjaxResult.error("删除失败");
    }

    @RequestMapping("/deleteMany")
    public AjaxResult deleteMany(@RequestBody Map<String, List<Long>> params){

        List<Long> ids = params.get("ids");
        if (ids == null || ids.isEmpty()) {
            return AjaxResult.error("请选择要删除的商品");
        }
        boolean result = recordService.removeByIds(ids);


        return result ? AjaxResult.success("删除成功") : AjaxResult.error("删除失败");

    }


//    @GetMapping("/{itemId}")
//    public AjaxResult getStockByItem(
//            @PathVariable Long itemId,
//            @RequestParam(defaultValue = "1") int pageNum,
//            @RequestParam(defaultValue = "10") int pageSize) {
//        IPage<StorageItemIoDTO> dto = recordService.getStockByItemIdPaged(itemId, pageNum, pageSize);
//        if(itemId == null ){
//            return AjaxResult.error("请选择要查询的产品");
//        }
//        if (dto == null || dto.getRecords().isEmpty()) {
//            return AjaxResult.error("未找到该产品");
//        }
//        return AjaxResult.success(dto);
//    }


}


