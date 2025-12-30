package hdc.edu.cn.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import hdc.edu.cn.common.AjaxResult;
import hdc.edu.cn.domain.entity.Storages;
import hdc.edu.cn.dto.StorageDto;
import hdc.edu.cn.service.StoragesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/storages")
public class StoragesController {
    @Autowired
    private StoragesService storagesService;
    @RequestMapping("/getStorages")
    public AjaxResult getStoragesList(){

        return AjaxResult.success(storagesService.list()
        );
    }

    @RequestMapping("/page")
    public AjaxResult page(@RequestBody StorageDto storageDto){
        Page<Storages> page = new Page<>(storageDto.getPage(), storageDto.getPageSize());
        LambdaQueryWrapper<Storages> wrapper = new LambdaQueryWrapper<>();

        // 如果 name 非空则模糊查询
        if (storageDto.getName() != null && !storageDto.getName().isEmpty()) {
            wrapper.like(Storages::getName, storageDto.getName());
        }

        // 分页查询
        storagesService.page(page, wrapper);

        return AjaxResult.success(page);
    }

    @RequestMapping("/addStorages")
    public AjaxResult addStorages(@RequestBody Storages storages){
        return storagesService.save(storages)?AjaxResult.success("添加成功"):AjaxResult.error("添加失败");
    }

    @RequestMapping("/update")
    public AjaxResult update(@RequestBody Storages storages){
        return storagesService.updateById(storages)?AjaxResult.success("修改成功"):AjaxResult.error("修改失败");
    }

    @RequestMapping("/deleteOne")
    public AjaxResult deleteOne(@RequestBody Storages storages){
        return storagesService.removeById(storages)?AjaxResult.success("删除成功") : AjaxResult.error("删除失败");
    }

    @RequestMapping("/deleteMany")
    public AjaxResult deleteMany(@RequestBody Map<String, List<Long>> params){

        List<Long> ids = params.get("ids");
        if (ids == null || ids.isEmpty()) {
            return AjaxResult.error("请选择要删除的商品");
        }
        boolean result = storagesService.removeByIds(ids);


        return result ? AjaxResult.success("删除成功") : AjaxResult.error("删除失败");

    }



    }
