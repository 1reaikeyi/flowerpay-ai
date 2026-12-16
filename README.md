<div align="center">
  <h1>鲜花商店和人工智能</h1>
     <h1>
    <img src="https://img.shields.io/badge/Java-17+ -6DB33F?style=flat-square&logo=java&logoColor=white" alt="Java" />
    <img src="https://img.shields.io/badge/Spring%20Boot-3.+ -6DB33F?style=flat-square&logo=springboot&logoColor=white" alt="Spring Boot" />
    <img src="https://img.shields.io/badge/postgreSQL-17.0+ -6DB33F?style=flat-square&logo=postgresql&logoColor=white" alt="postgreSQL" />
    <img src="https://img.shields.io/badge/Redis-7.0+ -6DB33F?style=flat-square&logo=redis&logoColor=white" alt="Redis" />
    <img src="https://img.shields.io/badge/Spring%20AI-1.1.+ -6DB33F?style=flat-square&logo=spring&logoColor=white" alt="Spring AI" />
    <img src="https://img.shields.io/badge/Node.js-20.+-6DB33F?style=flat-square&logo=nodedotjs&logoColor=white" alt="Node.js" />
    <img src="https://img.shields.io/badge/阿里云-qwen-6DB33F?style=flat-square&logo=java&logoColor=white" alt="阿里云" />
    </h1>
    <h5>项目结构:flowerpay-ai\说明\wiki.md</h5>
</div>



后端利用 Spring Boot 3 的高效与安全性提供 RESTful API 服务，前端借助 Vue 3 实现流畅的用户交互体验的构建的现代化前后端分离系统。通过多级缓存热点数据以提升系统响应速度，Druid 负责postgresql连接池与 SQL 监控，保障订单、库存数据访问；使用redis_exporter采集多级缓存命中率使用情况，监视redis。
 主业务为B2C的多摊位模式，由一个店长、多个店员和多个客户组成，前台鲜花经营及RBAC后台管理系统,统计数据分析,店铺管理,博客发布更新和评论服务，附近的店寻找，优惠卷秒杀服务。分支业务org.springframework.ai的openai +com.alibaba.cloud.ai的graph，问一问rag的使用用途和送人对象，拍一拍识别推荐花束。


# 前端说明

## admin端

| <img src="说明/前端功能/1.png" alt="管理端登录" style="zoom: 25%;" /> | <img src="说明/前端功能/flower1.png" alt="管理端登录" style="zoom: 25%;" /> |
| :----------------------------------------------------------: | :----------------------------------------------------------: |
| <img src="说明/前端功能/flower3.png" alt="管理端登录" style="zoom: 25%;" /> | <img src="说明/前端功能/flower4.png" alt="管理端登录" style="zoom: 25%;" /> |
| <img src="说明/前端功能/flower2.png" alt="管理端登录" style="zoom: 25%;" /> | <img src="说明/前端功能/blog2.png" alt="管理端登录" style="zoom: 25%;" /> |
| <img src="说明/前端功能/blog1.png" alt="管理端登录" style="zoom: 25%;" /> | <img src="说明/前端功能/shop1.png" alt="管理端登录" style="zoom: 25%;" /> |
| <img src="说明/前端功能/shop2.png" alt="管理端登录" style="zoom: 25%;" /> | <img src="说明/前端功能/pay1.png" alt="管理端登录" style="zoom: 25%;" /> |
| <img src="说明/前端功能/pay2.png" alt="管理端登录" style="zoom: 25%;" /> | <img src="说明/前端功能/statistics2.png" alt="statistics" style="zoom: 25%;" /> |
| <img src="说明/前端功能/statistics3.png" alt="statistics" style="zoom: 25%;" /> | <img src="说明/前端功能/statistics1.png" alt="statistics" style="zoom: 25%;" /> |

## 用户端

| <img src="说明/前端功能/uni3.png" alt="user登录" style="zoom: 25%;" /> | <img src="说明/前端功能/uni1.png" alt="user登录" style="zoom: 25%;" /> | <img src="说明/前端功能/uni6.png" alt="user登录" style="zoom: 25%;" /> |
| ------------------------------------------------------------ | ------------------------------------------------------------ | ------------------------------------------------------------ |
| <img src="说明/前端功能/uni5.png" alt="user登录" style="zoom: 25%;" /> | <img src="说明/前端功能/uni4.png" alt="user登录" style="zoom: 25%;" /> |                                                              |

## AI

| 点击切换出浮空窗口 | <img src="说明/前端功能/ai1.png" alt="ai" style="zoom: 50%;" /> | 1    | <img src="说明/前端功能/ai3.png" alt="ai" style="zoom:50%;" /> |
| ------------------ | ------------------------------------------------------------ | ---- | ------------------------------------------------------------ |
| 2                  | <img src="说明/前端功能/ai2.png" alt="ai" style="zoom:50%;" /> | 3    | <img src="说明/前端功能/ai4.png" alt="ai" style="zoom:50%;" /> |

# 后端设计

- [1接入AI模块](说明/接入AI模块.md)
- [2博客模块](说明/博客模块.md)
- [3角色权限模块](说明/角色权限模块.md)
- [4鲜花商品模块](说明/鲜花商品模块.md)
- [5订单模块](说明/订单模块.md)
- [6员工模块](说明/员工模块.md)
- [7在线地图模块](说明/在线地图模块.md)
- [8优惠券使用模块](说明/优惠券使用模块.md)
- [9运维监测模块](说明/运维监测模块.md)
- [10用户使用模块](说明/用户使用模块.md)
- [11店铺模块](说明/店铺模块.md)

