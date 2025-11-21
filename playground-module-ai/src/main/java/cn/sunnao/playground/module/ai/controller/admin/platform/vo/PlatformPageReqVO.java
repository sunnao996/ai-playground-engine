package cn.sunnao.playground.module.ai.controller.admin.platform.vo;

import cn.sunnao.playground.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 平台配置分页 Request VO")
@Data
public class PlatformPageReqVO extends PageParam {

    @Schema(description = "平台名称", example = "通义千问")
    private String name;

    @Schema(description = "平台编号", example = "Qwen")
    private String code;

    @Schema(description = "是否启用")
    private Boolean enabled;

}