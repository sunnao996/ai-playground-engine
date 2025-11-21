package cn.sunnao.playground.module.ai.controller.admin.platform.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.sunnao.playground.framework.excel.core.annotations.DictFormat;
import cn.sunnao.playground.framework.excel.core.convert.DictConvert;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 平台配置 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PlatformRespVO {

    @Schema(description = "编号")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "图标")
    @ExcelProperty("图标")
    private String icon;

    @Schema(description = "平台名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "通义千问")
    @ExcelProperty("平台名称")
    private String name;

    @Schema(description = "平台编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "Qwen")
    @ExcelProperty("平台编号")
    private String code;

    @Schema(description = "基础URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://dashscope.aliyuncs.com/compatible-mode/v1")
    @ExcelProperty("基础URL")
    private String baseUrl;

    @Schema(description = "兜底配置")
    @ExcelProperty("兜底配置")
    private String systemKeys;

    @Schema(description = "兜底模型")
    @ExcelProperty("兜底模型")
    private String systemModels;

    @Schema(description = "是否启用", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "是否启用", converter = DictConvert.class)
    @DictFormat("infra_boolean_string") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Boolean enabled;

    @Schema(description = "排序", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("排序")
    private Integer sortOrder;

}