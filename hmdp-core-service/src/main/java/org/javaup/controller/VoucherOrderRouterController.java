package org.javaup.controller;


import jakarta.annotation.Resource;
import org.javaup.service.IVoucherOrderRouterService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**

 * @description: 优惠券订单路由api

 **/
@RestController
@RequestMapping("/voucher-order-router")
public class VoucherOrderRouterController {

    @Resource
    private IVoucherOrderRouterService voucherOrderRouterService;
}
