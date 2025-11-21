package cn.sunnao.playground.module.ai.dal.mysql.platform;

import cn.sunnao.playground.framework.common.pojo.PageResult;
import cn.sunnao.playground.framework.mybatis.core.mapper.BaseMapperX;
import cn.sunnao.playground.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.sunnao.playground.module.ai.controller.admin.platform.vo.PlatformPageReqVO;
import cn.sunnao.playground.module.ai.dal.dataobject.platform.PlatformDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 平台配置 Mapper
 *
 * @author sunnao
 */
@Mapper
public interface PlatformMapper extends BaseMapperX<PlatformDO> {

    default PageResult<PlatformDO> selectPage(PlatformPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PlatformDO>()
                .likeIfPresent(PlatformDO::getName, reqVO.getName())
                .eqIfPresent(PlatformDO::getCode, reqVO.getCode())
                .eqIfPresent(PlatformDO::getEnabled, reqVO.getEnabled())
                .orderByDesc(PlatformDO::getId));
    }

}