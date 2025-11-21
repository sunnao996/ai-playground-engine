package cn.sunnao.playground.module.infra.dal.mysql.db;

import cn.sunnao.playground.framework.mybatis.core.mapper.BaseMapperX;
import cn.sunnao.playground.module.infra.dal.dataobject.db.DataSourceConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 数据源配置 Mapper
 *
 * @author sunnao
 */
@Mapper
public interface DataSourceConfigMapper extends BaseMapperX<DataSourceConfigDO> {
}
