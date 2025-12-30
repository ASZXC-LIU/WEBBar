package hdc.edu.cn.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import hdc.edu.cn.common.AjaxResult;
import hdc.edu.cn.domain.entity.ItemTypes;
import hdc.edu.cn.dto.ItemTypeDto;
import hdc.edu.cn.service.ItemTypesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/itemType")
public class ItemTypesController {
    @Autowired
    private ItemTypesService itemTypesService;

    @RequestMapping("/getItemTypes")
    public AjaxResult getItemTypes(){
        return AjaxResult.success(itemTypesService.list());
    }

    @RequestMapping("/page")
    public AjaxResult page(@RequestBody ItemTypeDto itemTypeDto){
        Page<ItemTypes> page = new Page<>(itemTypeDto.getPage(), itemTypeDto.getPageSize());
        LambdaQueryWrapper<ItemTypes> wrapper = new LambdaQueryWrapper<>();

        // 如果 name 非空则模糊查询
        if (itemTypeDto.getName() != null && !itemTypeDto.getName().isEmpty()) {
            wrapper.like(ItemTypes::getName, itemTypeDto.getName());
        }

        // 分页查询
        itemTypesService.page(page, wrapper);

        return AjaxResult.success(page);
    }

    @RequestMapping("/addItemType")
    public AjaxResult addItemType(@RequestBody ItemTypes ItemTypes){
        return itemTypesService.save(ItemTypes)?AjaxResult.success("添加成功"):AjaxResult.error("添加失败");
    }

    @RequestMapping("/update")
    public AjaxResult update(@RequestBody ItemTypes ItemTypes){
        return itemTypesService.updateById(ItemTypes)?AjaxResult.success("修改成功"):AjaxResult.error("修改失败");
    }

    @RequestMapping("/deleteOne")
    public AjaxResult deleteOne(@RequestBody ItemTypes ItemTypes){
        return itemTypesService.removeById(ItemTypes)?AjaxResult.success("删除成功") : AjaxResult.error("删除失败");
    }

    @RequestMapping("/deleteMany")
    public AjaxResult deleteMany(@RequestBody Map<String, List<Long>> params){

        List<Long> ids = params.get("ids");
        if (ids == null || ids.isEmpty()) {
            return AjaxResult.error("请选择要删除的商品");
        }
        boolean result = itemTypesService.removeByIds(ids);


        return result ? AjaxResult.success("删除成功") : AjaxResult.error("删除失败");

    }
}
