package com.atguigu.daijia.customer.service.impl;

import com.atguigu.daijia.common.constant.RedisConstant;
import com.atguigu.daijia.common.result.Result;
import com.atguigu.daijia.customer.client.CustomerInfoFeignClient;
import com.atguigu.daijia.customer.service.CustomerService;
import com.atguigu.daijia.model.form.customer.UpdateWxPhoneForm;
import com.atguigu.daijia.model.vo.customer.CustomerLoginVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@SuppressWarnings({"unchecked", "rawtypes"})
public class CustomerServiceImpl implements CustomerService {

    //注入远程调用接口
    @Autowired
    private CustomerInfoFeignClient client;
    //注入Redis
    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private CustomerInfoFeignClient customerInfoFeignClient;

    //微信小程序登录
    @Override
    public String login(String code) {
        //1 拿着code进行远程调用，返回用户id
        Long customerId = client.login(code).getData();

        //2 生产token字符串
        String token = UUID.randomUUID().toString().replaceAll("-", "");

        //3 把用户id放到Redis,设置过期时间
        //key:token value:customerId
        //redisTemplate.opsForValue().set(token,customerId.toString(),30, TimeUnit.MINUTES);
        redisTemplate.opsForValue().set(RedisConstant.USER_LOGIN_KEY_PREFIX + token,
                customerId.toString(),
                RedisConstant.USER_LOGIN_KEY_TIMEOUT,
                TimeUnit.SECONDS);

        //4 返回token
        return token;
    }

    //获取客户登录用户信息
    @Override
    public CustomerLoginVo getCustomerInfo(Long customerId) {
        //根据用户id进行远程调用 得到用户信息
        return customerInfoFeignClient.getCustomerLoginInfo(customerId).getData();
    }

    //更新用户微信手机号
    @Override
    public Boolean updateWxPhoneNumber(UpdateWxPhoneForm updateWxPhoneForm) {
        Result<Boolean> booleanResult = customerInfoFeignClient.updateWxPhoneNumber(updateWxPhoneForm);
        return true;
    }
}
