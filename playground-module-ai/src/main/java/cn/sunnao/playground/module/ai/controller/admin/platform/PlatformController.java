package cn.sunnao.playground.module.ai.controller.admin.platform;

import cn.sunnao.playground.framework.apilog.core.annotation.ApiAccessLog;
import cn.sunnao.playground.framework.common.pojo.CommonResult;
import cn.sunnao.playground.framework.common.pojo.PageParam;
import cn.sunnao.playground.framework.common.pojo.PageResult;
import cn.sunnao.playground.framework.common.util.object.BeanUtils;
import cn.sunnao.playground.framework.excel.core.util.ExcelUtils;
import cn.sunnao.playground.module.ai.controller.admin.platform.vo.PlatformPageReqVO;
import cn.sunnao.playground.module.ai.controller.admin.platform.vo.PlatformRespVO;
import cn.sunnao.playground.module.ai.controller.admin.platform.vo.PlatformSaveReqVO;
import cn.sunnao.playground.module.ai.dal.dataobject.platform.PlatformDO;
import cn.sunnao.playground.module.ai.service.platform.PlatformService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static cn.sunnao.playground.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.sunnao.playground.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 平台配置")
@RestController
@RequestMapping("/ai/platform")
@Validated
public class PlatformController {

    @Resource
    private PlatformService platformService;

    @PostMapping("/create")
    @Operation(summary = "创建平台配置")
    @PreAuthorize("@ss.hasPermission('ai:platform:create')")
    public CommonResult<Long> createPlatform(@Valid @RequestBody PlatformSaveReqVO createReqVO) {
        return success(platformService.createPlatform(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新平台配置")
    @PreAuthorize("@ss.hasPermission('ai:platform:update')")
    public CommonResult<Boolean> updatePlatform(@Valid @RequestBody PlatformSaveReqVO updateReqVO) {
        platformService.updatePlatform(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除平台配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('ai:platform:delete')")
    public CommonResult<Boolean> deletePlatform(@RequestParam("id") Long id) {
        platformService.deletePlatform(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除平台配置")
    @PreAuthorize("@ss.hasPermission('ai:platform:delete')")
    public CommonResult<Boolean> deletePlatformList(@RequestParam("ids") List<Long> ids) {
        platformService.deletePlatformListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得平台配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('ai:platform:query')")
    public CommonResult<PlatformRespVO> getPlatform(@RequestParam("id") Long id) {
        PlatformDO platform = platformService.getPlatform(id);
        return success(BeanUtils.toBean(platform, PlatformRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得平台配置分页")
    @PreAuthorize("@ss.hasPermission('ai:platform:query')")
    public CommonResult<PageResult<PlatformRespVO>> getPlatformPage(@Valid PlatformPageReqVO pageReqVO) {
        PageResult<PlatformDO> pageResult = platformService.getPlatformPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PlatformRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出平台配置 Excel")
    @PreAuthorize("@ss.hasPermission('ai:platform:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPlatformExcel(@Valid PlatformPageReqVO pageReqVO, HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PlatformDO> list = platformService.getPlatformPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "平台配置.xls", "数据", PlatformRespVO.class, BeanUtils.toBean(list, PlatformRespVO.class));
    }

}