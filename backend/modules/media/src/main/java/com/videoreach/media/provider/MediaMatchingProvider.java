package com.videoreach.media.provider;

import com.videoreach.media.dto.MediaMatchResultVO;

/**
 * 跨模块素材匹配服务契约接口
 * 供分镜脚本模块 (04. content/script) 与视频合成渲染引擎 (06. video) 直接语义检索召回视频切片
 */
public interface MediaMatchingProvider {

    /**
     * 根据镜头视觉描述与景别要求，智能召回匹配度最高的视频素材与智能抽帧切片
     */
    MediaMatchResultVO matchMediaForVisual(String tenantId, String visualDescription, String shotType, int topK);
}
