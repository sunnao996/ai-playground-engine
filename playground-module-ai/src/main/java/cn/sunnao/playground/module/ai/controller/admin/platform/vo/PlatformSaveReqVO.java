package cn.sunnao.playground.module.ai.controller.admin.platform.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 平台配置新增/修改 Request VO")
@Data
public class PlatformSaveReqVO {

    @Schema(description = "编号")
    private Long id;

    @Schema(description = "图标")
    @NotEmpty(message = "图标不能为空")
    private String icon;

    @Schema(description = "平台名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "通义千问")
    @NotEmpty(message = "平台名称不能为空")
    private String name;

    @Schema(description = "平台编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "Qwen")
    @NotEmpty(message = "平台编号不能为空")
    private String code;

    @Schema(description = "基础URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://dashscope.aliyuncs.com/compatible-mode/v1")
    @NotEmpty(message = "基础URL不能为空")
    private String baseUrl;

    @Schema(description = "兜底配置")
    private String systemKeys;

    @Schema(description = "兜底模型")
    private String systemModels;

    @Schema(description = "是否启用", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否启用不能为空")
    private Boolean enabled;

    @Schema(description = "排序", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "排序不能为空")
    private Integer sortOrder;

}