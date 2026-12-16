# 用户登录验证 V1.0
## 1 接口契约
String login(String user, String pass)。教学夹具 admin / password123。仅验证返回值，无网络、数据库和前端。
## 2 验收标准与用例
FR-01 AC-1 TC-001 两项均匹配返回 TOKEN- 开头的非空字符串。
FR-02 AC-2 TC-002 已知账号错密返回 null。
FR-03 AC-3 TC-003 任一字段 null 或空串均返回 null。
FR-04 AC-4 TC-004 未知账号使用正确密码也返回 null。
## 3 时序
```mermaid
sequenceDiagram
 participant U as 调用者
 participant L as LoginService
 U->>L: login(user,pass)
 L->>L: 非空校验，再比较两个字段
 L-->>U: TOKEN-… 或 null
```
