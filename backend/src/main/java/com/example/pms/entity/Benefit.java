package com.example.pms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("benefit")
public class Benefit {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long employeeId;
    private Long cityId;
    private BigDecimal pension;
    private BigDecimal medical;
    private BigDecimal unemployment;
    private BigDecimal injury;
    private BigDecimal maternity;
    private BigDecimal housingFund;
}
