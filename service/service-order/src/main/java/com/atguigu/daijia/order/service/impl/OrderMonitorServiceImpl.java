package com.atguigu.daijia.order.service.impl;

import com.atguigu.daijia.model.entity.order.OrderMonitor;
import com.atguigu.daijia.model.entity.order.OrderMonitorRecord;
import com.atguigu.daijia.order.mapper.OrderMonitorMapper;
import com.atguigu.daijia.order.repository.OrderMonitorRecordRepository;
import com.atguigu.daijia.order.service.OrderMonitorService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@SuppressWarnings({"unchecked", "rawtypes"})
public class OrderMonitorServiceImpl extends ServiceImpl<OrderMonitorMapper, OrderMonitor> implements OrderMonitorService {

    @Autowired
    private OrderMonitorRecordRepository orderMonitorRecordRepository;
    @Autowired
    private OrderMonitorMapper orderMonitorMapper;


    /**
     * 保存订单监控记录数据
     * @param orderMonitorRecord 订单监控对象
     * @return
     */
    @Override
    public Boolean saveOrderMonitorRecord(OrderMonitorRecord orderMonitorRecord) {
        orderMonitorRecordRepository.save(orderMonitorRecord);
        return true;
    }

    /**
     * 保存订单监控信息
     * @param orderMonitor 订单监控
     * @return
     */
    @Override
    public Long saveOrderMonitor(OrderMonitor orderMonitor) {
        orderMonitorMapper.insert(orderMonitor);
        return orderMonitor.getId();
    }

    /**
     * 根据订单id获取订单监控信息
     * @param orderId 订单id
     * @return
     */
    @Override
    public OrderMonitor getOrderMonitor(Long orderId) {
        return orderMonitorMapper.selectOne(new LambdaQueryWrapper<OrderMonitor>().eq(OrderMonitor::getOrderId,orderId));
    }

    /**
     * 更新订单监控信息
     * @param orderMonitor 要更新的订单监控对象
     * @return
     */
    @Override
    public Boolean updateOrderMonitor(OrderMonitor orderMonitor) {
        return updateById(orderMonitor);
    }
}
