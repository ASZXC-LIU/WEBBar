package hdc.edu.cn.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import hdc.edu.cn.common.AjaxResult;
import hdc.edu.cn.domain.entity.Vendors;
import hdc.edu.cn.dto.VendorDto;
import hdc.edu.cn.service.VendorsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/vendors")
public class VendorsController {
    @Autowired
    private VendorsService vendorsService;

    @RequestMapping("/getVendors")
    public AjaxResult getVendorsList(){

        return AjaxResult.success(vendorsService.list()
        );
    }

    @RequestMapping("/page")
    public AjaxResult page(@RequestBody VendorDto vendorDto){
        Page<Vendors> page = new Page<>(vendorDto.getPage(), vendorDto.getPageSize());
        LambdaQueryWrapper<Vendors> wrapper = new LambdaQueryWrapper<>();

        // 如果 name 非空则模糊查询
        if (vendorDto.getName() != null && !vendorDto.getName().isEmpty()) {
            wrapper.like(Vendors::getName, vendorDto.getName());
        }

        // 分页查询
        vendorsService.page(page, wrapper);

        return AjaxResult.success(page);
    }

    @RequestMapping("/addVendors")
    public AjaxResult addVendors(@RequestBody Vendors Vendors){
        return vendorsService.save(Vendors)?AjaxResult.success("添加成功"):AjaxResult.error("添加失败");
    }

    @RequestMapping("/update")
    public AjaxResult update(@RequestBody Vendors Vendors){
        return vendorsService.updateById(Vendors)?AjaxResult.success("修改成功"):AjaxResult.error("修改失败");
    }

    @RequestMapping("/deleteOne")
    public AjaxResult deleteOne(@RequestBody Vendors Vendors){
        return vendorsService.removeById(Vendors)?AjaxResult.success("删除成功") : AjaxResult.error("删除失败");
    }

    @RequestMapping("/deleteMany")
    public AjaxResult deleteMany(@RequestBody Map<String, List<Long>> params){

        List<Long> ids = params.get("ids");
        if (ids == null || ids.isEmpty()) {
            return AjaxResult.error("请选择要删除的商品");
        }
        boolean result = vendorsService.removeByIds(ids);


        return result ? AjaxResult.success("删除成功") : AjaxResult.error("删除失败");

    }


}
