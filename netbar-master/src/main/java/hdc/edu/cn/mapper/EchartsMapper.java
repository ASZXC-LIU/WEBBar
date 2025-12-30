package hdc.edu.cn.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import hdc.edu.cn.dto.EchartsDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface EchartsMapper extends BaseMapper<EchartsDto> {
    List<EchartsDto> getMonthlyQuantity(@Param("year") Integer year);
    List<Map<String, Object>> getItemTypePie();

    @Select("SELECT " +
            "p.id, p.name, pt.name AS category, " +
            "COALESCE(SUM(CASE WHEN s.io_type = 1 THEN s.quantity ELSE 0 END), 0) - " +
            "COALESCE(SUM(CASE WHEN s.io_type = 0 THEN s.quantity ELSE 0 END), 0) AS stock " +
            "FROM items p " +
            "LEFT JOIN item_types pt ON p.type_id = pt.id " +
            "LEFT JOIN io_records s ON p.id = s.item_id " +
            "WHERE p.isDelete = 0 " +
            "GROUP BY p.id, p.name, pt.name " +
            "HAVING stock < 5 " +
            "ORDER BY stock ASC")
    List<EchartsDto> getStockAlerts();



    @Select("SELECT COUNT(*) FROM record " +
            "WHERE DATE(start_time) = CURDATE()")
    Integer getTotalToday();


    @Select("SELECT COUNT(*) FROM computer WHERE usage_flag = 1")
    Integer getAvailableComputerCount();

    @Select("""
        SELECT 
          COALESCE(SUM(CASE WHEN io_type = 1 THEN quantity ELSE 0 END), 0) AS monthIn,
          COALESCE(SUM(CASE WHEN io_type = 0 THEN quantity ELSE 0 END), 0) AS monthOut
        FROM io_records
        WHERE record_time >= DATE_FORMAT(CURDATE(), '%Y-%m-01')
          AND record_time < DATE_ADD(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH)
        """)
    Map<String, Integer> getMonthInOut();

    @Select("""
        SELECT 
          COALESCE(SUM(CASE WHEN io_type = 1 THEN quantity ELSE 0 END), 0) AS dayIn,
          COALESCE(SUM(CASE WHEN io_type = 0 THEN quantity ELSE 0 END), 0) AS dayOut
        FROM io_records
        WHERE DATE(record_time) = CURDATE()
        """)
    Map<String, Integer> getDayInOut();
}
