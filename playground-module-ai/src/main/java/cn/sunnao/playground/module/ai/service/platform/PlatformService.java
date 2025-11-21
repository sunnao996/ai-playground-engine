package cn.sunnao.playground.module.ai.service.platform;

import cn.sunnao.playground.framework.common.pojo.PageResult;
import cn.sunnao.playground.module.ai.controller.admin.platform.vo.PlatformPageReqVO;
import cn.sunnao.playground.module.ai.controller.admin.platform.vo.PlatformSaveReqVO;
import cn.sunnao.playground.module.ai.dal.dataobject.platform.PlatformDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 平台配置 Service 接口
 *
 * @author sunnao
 */
public interface PlatformService {

    /**
     * 创建平台配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPlatform(@Valid PlatformSaveReqVO createReqVO);

    /**
     * 更新平台配置
     *
     * @param updateReqVO 更新信息
     */
    void updatePlatform(@Valid PlatformSaveReqVO updateReqVO);

    /**
     * 删除平台配置
     *
     * @param id 编号
     */
    void deletePlatform(Long id);

    /**
     * 批量删除平台配置
     *
     * @param ids 编号
     */
    void deletePlatformListByIds(List<Long> ids);

    /**
     * 获得平台配置
     *
     * @param id 编号
     * @return 平台配置
     */
    PlatformDO getPlatform(Long id);

    /**
     * 获得平台配置分页
     *
     * @param pageReqVO 分页查询
     * @return 平台配置分页
     */
    PageResult<PlatformDO> getPlatformPage(PlatformPageReqVO pageReqVO);

}