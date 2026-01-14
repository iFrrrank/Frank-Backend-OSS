package com.frank.cloud.module.trade.framework.delivery.core.client;

import com.frank.cloud.module.trade.framework.delivery.core.client.dto.ExpressTrackQueryReqDTO;
import com.frank.cloud.module.trade.framework.delivery.core.client.dto.ExpressTrackRespDTO;

import java.util.List;

/**
 * 快递客户端接口
 */
public interface ExpressClient {

    /**
     * 快递实时查询
     * 返回字段可以参考 <a href="https://doc.youzanyun.com/detail/API/0/5">物流轨迹信息</a> 响应的 data
     *
     * @param reqDTO 查询请求参数
     */
    List<ExpressTrackRespDTO> getExpressTrackList(ExpressTrackQueryReqDTO reqDTO);
}
