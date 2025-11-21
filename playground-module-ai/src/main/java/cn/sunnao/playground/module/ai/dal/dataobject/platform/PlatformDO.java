package cn.sunnao.playground.module.ai.dal.dataobject.platform;

import cn.sunnao.playground.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 平台配置 DO
 *
 * @author sunnao
 */
@TableName("ai_platform")
@KeySequence("ai_platform_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlatformDO extends BaseDO {

    /**
     * 平台主键
     */
    @TableId
    private Long id;
    /**
     * 图标
     */
    private String icon;
    /**
     * 平台名称
     */
    private String name;
    /**
     * 平台编号
     */
    private String code;
    /**
     * 基础URL
     */
    private String baseUrl;
    /**
     * 兜底配置
     */
    private String systemKeys;
    /**
     * 兜底模型
     */
    private String systemModels;
    /**
     * 是否启用
     */
    private Boolean enabled;
    /**
     * 排序
     */
    private Integer sortOrder;

}