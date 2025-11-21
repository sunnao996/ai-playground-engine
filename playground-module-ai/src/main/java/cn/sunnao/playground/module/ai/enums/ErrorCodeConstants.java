package cn.sunnao.playground.module.ai.enums;

import cn.sunnao.playground.framework.common.exception.ErrorCode;

/**
 * AI 模块错误码常亮
 * ai 模块，使用 1-003-000-000 段
 *
 * @author sunnao
 * @since 2025/11/21 14:21
 */
public interface ErrorCodeConstants {

    ErrorCode PLATFORM_NOT_EXISTS = new ErrorCode(1_003_000_000, "平台配置不存在");

}
