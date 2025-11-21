package cn.sunnao.playground.module.ai.service.platform;

import cn.sunnao.playground.framework.common.pojo.PageResult;
import cn.sunnao.playground.framework.common.util.object.BeanUtils;
import cn.sunnao.playground.module.ai.controller.admin.platform.vo.PlatformPageReqVO;
import cn.sunnao.playground.module.ai.controller.admin.platform.vo.PlatformSaveReqVO;
import cn.sunnao.playground.module.ai.dal.dataobject.platform.PlatformDO;
import cn.sunnao.playground.module.ai.dal.mysql.platform.PlatformMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.sunnao.playground.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.sunnao.playground.module.ai.enums.ErrorCodeConstants.PLATFORM_NOT_EXISTS;

/**
 * 平台配置 Service 实现类
 *
 * @author sunnao
 */
@Service
@Validated
public class PlatformServiceImpl implements PlatformService {

    @Resource
    private PlatformMapper platformMapper;

    @Override
    public Long createPlatform(PlatformSaveReqVO createReqVO) {
        // 插入
        PlatformDO platform = BeanUtils.toBean(createReqVO, PlatformDO.class);
        platformMapper.insert(platform);

        // 返回
        return platform.getId();
    }

    @Override
    public void updatePlatform(PlatformSaveReqVO updateReqVO) {
        // 校验存在
        validatePlatformExists(updateReqVO.getId());
        // 更新
        PlatformDO updateObj = BeanUtils.toBean(updateReqVO, PlatformDO.class);
        platformMapper.updateById(updateObj);
    }

    @Override
    public void deletePlatform(Long id) {
        // 校验存在
        validatePlatformExists(id);
        // 删除
        platformMapper.deleteById(id);
    }

    @Override
    public void deletePlatformListByIds(List<Long> ids) {
        // 删除
        platformMapper.deleteByIds(ids);
    }


    private void validatePlatformExists(Long id) {
        if (platformMapper.selectById(id) == null) {
            throw exception(PLATFORM_NOT_EXISTS);
        }
    }

    @Override
    public PlatformDO getPlatform(Long id) {
        return platformMapper.selectById(id);
    }

    @Override
    public PageResult<PlatformDO> getPlatformPage(PlatformPageReqVO pageReqVO) {
        return platformMapper.selectPage(pageReqVO);
    }

}