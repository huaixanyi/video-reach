package com.videoreach.video.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.video.application.VideoApplicationService;
import com.videoreach.video.dto.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/video")
public class VideoProjectController {

    private final VideoApplicationService videoApplicationService;

    public VideoProjectController(VideoApplicationService videoApplicationService) {
        this.videoApplicationService = videoApplicationService;
    }

    /**
     * 获取视频生产数据看板 KPI
     */
    @GetMapping("/stats")
    public Result<VideoStatsVO> getStats(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId) {
        return Result.success(videoApplicationService.getVideoStats(tenantId, merchantId));
    }

    /**
     * 视频工程列表检索过滤
     */
    @GetMapping("/projects")
    public Result<List<VideoProjectVO>> listProjects(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId,
            @RequestParam(name = "status", required = false) String status,
            @RequestParam(name = "keyword", required = false) String keyword) {
        return Result.success(videoApplicationService.listProjects(tenantId, merchantId, status, keyword));
    }

    /**
     * 获取单个视频工程详情
     */
    @GetMapping("/projects/{id}")
    public Result<VideoProjectVO> getProjectById(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") String id) {
        return Result.success(videoApplicationService.getProjectById(tenantId, id));
    }

    /**
     * 创建视频工程
     */
    @PostMapping("/projects")
    public Result<VideoProjectVO> createProject(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @Valid @RequestBody CreateProjectDTO dto) {
        return Result.success(videoApplicationService.createProject(tenantId, dto));
    }

    /**
     * 删除视频工程
     */
    @DeleteMapping("/projects/{id}")
    public Result<Void> deleteProject(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") String id) {
        videoApplicationService.deleteProject(tenantId, id);
        return Result.success();
    }

    /**
     * 提交异步视频渲染任务
     */
    @PostMapping("/render")
    public Result<RenderTaskVO> submitRender(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @Valid @RequestBody SubmitRenderTaskDTO dto) {
        return Result.success(videoApplicationService.submitRenderTask(tenantId, dto));
    }

    /**
     * 轮询视频渲染任务进度与实时流水线状态
     */
    @GetMapping("/tasks/{taskId}")
    public Result<RenderTaskVO> getRenderTask(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "taskId") String taskId) {
        return Result.success(videoApplicationService.getRenderTask(tenantId, taskId));
    }

    /**
     * 获取渲染任务队列列表
     */
    @GetMapping("/tasks")
    public Result<List<RenderTaskVO>> listRenderTasks(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId) {
        return Result.success(videoApplicationService.listRenderTasks(tenantId, merchantId));
    }

    /**
     * 获取平台 TTS 音色库预设
     */
    @GetMapping("/voices")
    public Result<List<VoicePresetVO>> listVoices() {
        return Result.success(videoApplicationService.listVoicePresets());
    }

    /**
     * 获取商用全版权 BGM 库
     */
    @GetMapping("/bgms")
    public Result<List<BgmTrackVO>> listBgms() {
        return Result.success(videoApplicationService.listBgmTracks());
    }
}
