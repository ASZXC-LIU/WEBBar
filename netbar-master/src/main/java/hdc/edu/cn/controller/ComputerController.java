package hdc.edu.cn.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import hdc.edu.cn.common.AjaxResult;
import hdc.edu.cn.domain.entity.Computer;
import hdc.edu.cn.dto.ComputerDto;
import hdc.edu.cn.service.ComputerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/computer")
public class ComputerController {

    @Autowired
    private ComputerService computerService;
    @RequestMapping("/getComputer")
    public AjaxResult getComputer(){
        return AjaxResult.success(computerService.list());
    }


    @RequestMapping("/page")

    public AjaxResult page(@RequestBody ComputerDto computerDto) {
        Page<Computer> page = new Page<>(computerDto.getPage(), computerDto.getPageSize());
        LambdaQueryWrapper<Computer> wrapper = new LambdaQueryWrapper<>();

        // 如果 name 非空则模糊查询
        if (computerDto.getComputerId() != null && computerDto.getComputerId() >0) {
            wrapper.like(Computer::getComputerId, computerDto.getComputerId());
        }

        // 分页查询
        computerService.page(page, wrapper);

        return AjaxResult.success(page);
    }


    @RequestMapping("/addComputer")
    public AjaxResult addComputer(@RequestBody Computer computer){
        if (computer.getUsageFlag() == 0) {
            computer.setUsageFlag(1);  // 保证默认是空闲,不管前端传入什么数据
        }
        return computerService.save(computer)
                ? AjaxResult.success("添加成功")
                : AjaxResult.error("添加失败");
    }

    @RequestMapping("/update")
    public AjaxResult update(@RequestBody Computer computer){
        return computerService.updateById(computer)?AjaxResult.success("修改成功"):AjaxResult.error("修改失败");
    }

    @RequestMapping("/deleteOne")
    public AjaxResult deleteOne(@RequestBody Computer computer ){
        return computerService.removeById(computer)?AjaxResult.success("删除成功") : AjaxResult.error("删除失败");
    }

    @RequestMapping("/deleteMany")
    public AjaxResult deleteMany(@RequestBody Map<String, List<Long>> params){

        List<Long> ids = params.get("ids");
        if (ids == null || ids.isEmpty()) {
            return AjaxResult.error("请选择要删除的电脑");
        }
        boolean result = computerService.removeByIds(ids);


        return result ? AjaxResult.success("删除成功") : AjaxResult.error("删除失败");

    }
}
