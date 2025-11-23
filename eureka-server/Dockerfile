# Sử dụng Java 17 (bản nhẹ Alpine)
FROM eclipse-temurin:17-jdk-alpine

# Copy file .jar từ thư mục target vào container
# (Docker sẽ tự tìm file có đuôi .jar)
COPY target/*.jar app.jar

# Lệnh chạy ứng dụng
ENTRYPOINT ["java","-jar","/app.jar"]