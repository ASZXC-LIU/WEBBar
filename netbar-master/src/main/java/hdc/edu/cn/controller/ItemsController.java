package hdc.edu.cn.controller;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import hdc.edu.cn.common.AjaxResult;
import hdc.edu.cn.domain.entity.Items;
import hdc.edu.cn.domain.entity.StockIoRecords;
import hdc.edu.cn.dto.ItemsDto;
import hdc.edu.cn.service.ItemsService;
import hdc.edu.cn.service.StockIoRecordsService;
import hdc.edu.cn.utils.ThreadLocalUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/item")
public class ItemsController {
    @Autowired
    private ItemsService itemsService;
    @Autowired
    private StockIoRecordsService stockIoRecordsService;

    @RequestMapping("/getItems")
    public AjaxResult getItems(){
        LambdaQueryWrapper<Items> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Items::getIsDelete, 0); // 只查 isDelete 为 1 的数据

        return AjaxResult.success(itemsService.list(queryWrapper));
    }

    @PostMapping("/page")
    public AjaxResult getItemList(@RequestBody ItemsDto items){
        Page<ItemsDto> result = itemsService.pageItemsAndItemsDetail(items);
        if (result != null && result.getRecords() != null && !result.getRecords().isEmpty()) {
            return AjaxResult.success(result);
        } else {
            return AjaxResult.error("未查询到任何数据");
        }
    }

    @PostMapping("/add")
    public AjaxResult addItem(@RequestBody Items items){
        System.out.println(items);
        boolean isSuccess = itemsService.save(items);
        if (!isSuccess){
            return AjaxResult.error();
        }
        StockIoRecords stockIoRecords = new StockIoRecords();
        stockIoRecords.setItemId(items.getId());
        stockIoRecords.setStorageId(items.getStorageId());
        stockIoRecords.setIoType(1);
        stockIoRecords.setRecordTime(items.getAddedTime());
        stockIoRecords.setOperatorId(ThreadLocalUtils.getCurrentId());
        stockIoRecords.setNote(items.getDescription());
        boolean isSave = stockIoRecordsService.save(stockIoRecords);
        if (isSave){
            return AjaxResult.success();
        }
        return AjaxResult.error();
    }

    @PostMapping("/deleteItems")
    public AjaxResult deleteItems(@RequestBody Map<String, List<Long>> params) {
        List<Long> ids = params.get("ids");
        if (ids == null || ids.isEmpty()) {
            return AjaxResult.error("请选择要删除的商品");
        }

        // 构建更新条件，将 is_delete = 1
        Items update = new Items();
        update.setIsDelete(1);

        boolean result = itemsService.update(update,
                new LambdaUpdateWrapper<Items>()
                        .in(Items::getId, ids));

        return result ? AjaxResult.success("删除成功") : AjaxResult.error("删除失败");
    }

    @PostMapping("/deleteItem")
    public AjaxResult deleteItem(@RequestBody Items Item) {
        if (Item.getId() == null) return AjaxResult.error("缺少商品ID");
        Items update = itemsService.getById(Item.getId());
        update.setIsDelete(1);
        boolean success = itemsService.updateById(update);
        return success ? AjaxResult.success("删除成功") : AjaxResult.error("删除失败");
    }

    @PostMapping("/update")
    public AjaxResult update(@RequestBody Items Item) {
        UpdateWrapper<Items> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", Item.getId());
        updateWrapper.set("name", Item.getName());
        updateWrapper.set("storage_id", Item.getStorageId());
        updateWrapper.set("type_id", Item.getTypeId());
        updateWrapper.set("description", Item.getDescription());
        updateWrapper.set("last_updated", LocalDateTime.now());

        boolean success = itemsService.update(null, updateWrapper);
        return success ? AjaxResult.success("修改成功") : AjaxResult.error("修改失败");
    }

    @PostMapping("/getItemById")
    public AjaxResult getItemById(@RequestBody Map<String, Object> data) {
        Object idObj = data.get("id");
        if (idObj == null) {
            return AjaxResult.error("缺少参数ID");
        }

        Long id = Long.valueOf(idObj.toString());

        ItemsDto dto = itemsService.getItemDetailById(id);
        return dto != null ? AjaxResult.success(dto) : AjaxResult.error("未找到该产品");
        }

    @PostMapping("/getItemByName")
    public AjaxResult getItemByName(@RequestBody Map<String, String> params) {
        String name = params.get("name");
        List<ItemsDto> result = itemsService.getItemByName(name);
        return AjaxResult.success(result);
    }










    }


