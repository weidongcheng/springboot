package com.atguigu.daijia.order.service.impl;

import com.atguigu.daijia.order.service.TestService;
import org.apache.commons.lang3.StringUtils;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * @author wdc。
 * @date 2026/11/27 12:04。
 */
@Service
public class TestServiceImpl implements TestService {

    @Autowired
    private StringRedisTemplate redisTemplate;
    @Autowired
    private RedissonClient redissonClient;

    //Redisson实现
    @Override
    public void testLock() {
        //1 通过redisson创建锁对象
        RLock lock = redissonClient.getLock("lock1");

        //2 尝试获取锁
        //(1) 阻塞一直等待直到获取到，获取锁之后，默认过期时间30s
        lock.lock();

        //(2) 获取到锁，锁过期时间10s
//        lock.lock(10,TimeUnit.SECONDS);

        //(3) 第一个参数获取等待时间
        //    第二个参数获取到锁，锁过期时间
//        try {
//            boolean tryLock = lock.tryLock(30, 10, TimeUnit.SECONDS);
//
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }

        //3 编写业务代码
        //从Redis里面获取数据
        String value = redisTemplate.opsForValue().get("num");
        if (StringUtils.isBlank(value)) {
            return;
        }
        //把从Redis获取数据+1
        int num = Integer.parseInt(value);
        //数据+1之后放回到redis里面
        redisTemplate.opsForValue().set("num", String.valueOf(++num));

        // 4 释放锁
        lock.unlock();
    }

    //lua脚本保证原子性 问题：业务代码和加锁释放锁混在一起
    public void testLock4() {
        String uuid = UUID.randomUUID().toString();
        //从Redis里面获取数据
        //1 获取当前锁 setnx + 过期时间
//        Boolean isAbsent = redisTemplate.opsForValue().setIfAbsent("lock", "lock");
        Boolean isAbsent = redisTemplate.opsForValue().setIfAbsent("lock", uuid, 3, TimeUnit.SECONDS);

        //2 如果获取到锁，从redis获取数据 数据+1 放回redis里面
        if (isAbsent) {
            //从Redis里面获取数据
            String value = redisTemplate.opsForValue().get("num");
            if (StringUtils.isBlank(value)) {
                return;
            }

            //把从Redis获取数据+1
            int num = Integer.parseInt(value);

            //数据+1之后放回到redis里面
            redisTemplate.opsForValue().set("num", String.valueOf(++num));

            //3 释放锁 lua脚本实现
            DefaultRedisScript<Long> redisScript = new DefaultRedisScript<>();
            //lua脚本
            String script = "if redis.call(\"get\",KEYS[1]) == ARGV[1]\n" +
                    "then\n" +
                    "    return redis.call(\"del\",KEYS[1])\n" +
                    "else\n" +
                    "    return 0\n" +
                    "end";
            redisScript.setScriptText(script);
            //设置返回结果
            redisScript.setResultType(Long.class);
            redisTemplate.execute(redisScript, Collections.singletonList("lock"), uuid);
        } else {
            try {
                Thread.sleep(100);
                this.testLock();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    //UUID防止误删 问题：释放锁不具备原子性
    public void testLock3() {
        String uuid = UUID.randomUUID().toString();
        //从Redis里面获取数据
        //1 获取当前锁 setnx + 过期时间
//        Boolean isAbsent = redisTemplate.opsForValue().setIfAbsent("lock", "lock");
        Boolean isAbsent = redisTemplate.opsForValue().setIfAbsent("lock", uuid, 3, TimeUnit.SECONDS);

        //2 如果获取到锁，从redis获取数据 数据+1 放回redis里面
        if (isAbsent) {
            //从Redis里面获取数据
            String value = redisTemplate.opsForValue().get("num");
            if (StringUtils.isBlank(value)) {
                return;
            }

            //把从Redis获取数据+1
            int num = Integer.parseInt(value);

            //数据+1之后放回到redis里面
            redisTemplate.opsForValue().set("num", String.valueOf(++num));

            //3 释放锁
            String redisUuid = redisTemplate.opsForValue().get("lock");
            if (uuid.equals(redisUuid)) {
                redisTemplate.delete("lock");
            }
        } else {
            try {
                Thread.sleep(100);
                this.testLock();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    //redis里面setnx实现 问题：可能误删别人的锁
    public void testLock2() {

        //从Redis里面获取数据
        //1 获取当前锁 setnx + 过期时间
//        Boolean isAbsent = redisTemplate.opsForValue().setIfAbsent("lock", "lock");
        Boolean isAbsent = redisTemplate.opsForValue().setIfAbsent("lock", "lock", 10, TimeUnit.SECONDS);

        //2 如果获取到锁，从redis获取数据 数据+1 放回redis里面
        if (isAbsent) {
            //从Redis里面获取数据
            String value = redisTemplate.opsForValue().get("num");
            if (StringUtils.isBlank(value)) {
                return;
            }

            //把从Redis获取数据+1
            int num = Integer.parseInt(value);

            //数据+1之后放回到redis里面
            redisTemplate.opsForValue().set("num", String.valueOf(++num));

            //3 释放锁
            redisTemplate.delete("lock");
        } else {
            try {
                Thread.sleep(100);
                this.testLock();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    //本地索演示 问题：集群网不生效
    public synchronized void testLock1() {

        //从Redis里面获取数据
        String value = redisTemplate.opsForValue().get("num");
        if (StringUtils.isBlank(value)) {
            return;
        }

        //把从Redis获取数据+1
        int num = Integer.parseInt(value);

        //数据+1之后放回到redis里面
        redisTemplate.opsForValue().set("num", String.valueOf(++num));

    }
}
