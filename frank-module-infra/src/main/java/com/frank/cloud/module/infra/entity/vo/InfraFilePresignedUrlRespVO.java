package com.frank.cloud.module.infra.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "管理后台 - 文件预签名地址 Response VO")
@Data
@Accessors(chain = true)
public class InfraFilePresignedUrlRespVO {

    @Schema(description = "配置 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long configId;

    @Schema(description = "文件上传 URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.frank.tech.cn/xxx.png")
    private String uploadUrl;

    /**
     * 为什么要返回 url 字段？
     * 前端上传完文件后，需要使用该 URL 进行访问
     */
    @Schema(description = "文件访问 URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.frank.tech.cn/xxx.png")
    private String url;

    /**
     * 为什么要返回 path 字段？
     * 前端上传完文件后，需要调用 createFile 记录下 path 路径
     */
    @Schema(description = "文件路径", requiredMode = Schema.RequiredMode.REQUIRED, example = "/path/xxx.png")
    private String path;
}
