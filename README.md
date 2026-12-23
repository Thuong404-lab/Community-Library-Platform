<div align="center">

# Community Library Platform

**Nền tảng thư viện cộng đồng kết hợp mạng xã hội & thương mại sách**  
Xây dựng theo kiến trúc **Microservices** hướng sự kiện (Event-Driven Architecture).

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-231F20?style=for-the-badge&logo=apachekafka&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![Kubernetes](https://img.shields.io/badge/Kubernetes-326CE5?style=for-the-badge&logo=kubernetes&logoColor=white)

</div>

---

## Tổng quan hệ thống

- **Clients:** Web App (`React JS`) & Mobile App (`Flutter`)
- **Gateway & Hạ tầng:** `API Gateway` (Routing, JWT Auth, Rate Limit, CORS), `Eureka Server` (Service Discovery), `Config Server` (Spring Cloud Config)

---

## Core Microservices

| Service | Database | Chức năng chính |
| :--- | :--- | :--- |
| **Identity** | `MySQL` | Đăng ký/đăng nhập, phân quyền (RBAC), JWT Token |
| **Profile** | `Neo4j` | Hồ sơ cá nhân, quan hệ Follow (Social Graph), sở thích |
| **Post** | `MongoDB` | Bài viết, bình luận, like/unlike, news feed |
| **Book** | `MongoDB` | Quản lý sách, thể loại, tác giả, chi tiết sách |
| **File** | `MongoDB` + `S3 / Azure Blob` | Upload/download và quản lý metadata file |
| **Search** | `Elasticsearch` | Tìm kiếm toàn văn, gợi ý từ khóa, autocomplete |
| **Notification** | `MongoDB` | Email, SMS, Push & thông báo In-App |
| **Cart** | `Redis` | Giỏ hàng, cập nhật số lượng, mã giảm giá |
| **Order** | `MySQL` | Tạo, theo dõi & quản lý lịch sử đơn hàng |
| **Payment** | `MySQL` | Thanh toán online (VNPay, MoMo, PayPal, Stripe) |
| **Chat** | `MongoDB` + `Socket.IO` | Nhắn tin real-time 1-1 & nhóm |

---

## Event-Driven (Apache Kafka) *(Dự kiến)*

Giao tiếp bất đồng bộ giúp tách rời các dịch vụ và xử lý sự kiện:

- **Search Indexer** (`Elasticsearch`): Đồng bộ dữ liệu tìm kiếm
- **Notification Sender**: Lắng nghe sự kiện và gửi thông báo
- **Analytics** (`ClickHouse`): Thu thập & phân tích hành vi người dùng
- **Audit** (`MongoDB`): Ghi log hệ thống & lịch sử thay đổi
- **Cache Warmer** (`Redis`): Làm nóng cache khi có dữ liệu mới
- **Recommendation** (`MongoDB / Neo4j`): Gợi ý sách (AI/ML)

---

## DevOps & Giám sát *(Dự kiến)*

| Nhóm | Công nghệ |
| :--- | :--- |
| **Triển khai & CI/CD** | `Docker`, `Kubernetes`, `Helm`, `Nginx`, `GitHub Actions` |
| **Bảo mật & Chịu lỗi** | `Spring Security (JWT / OAuth2)`, `Resilience4j` |
| **Giám sát & Logging** | `Prometheus`, `ELK Stack`, `Spring Cloud Sleuth + Zipkin` |
