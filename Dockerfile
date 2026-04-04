# ── ステージ1: ビルド ──────────────────────────────────
FROM maven:3.9-eclipse-temurin-17 AS builder

WORKDIR /build

# 依存関係を先にキャッシュ（pom.xmlが変わらない限りレイヤー再利用）
COPY pom.xml .
RUN mvn dependency:go-offline -q

# ソースコードをコピーしてビルド
COPY src ./src
RUN mvn clean package -DskipTests -q

# ── ステージ2: 実行 ────────────────────────────────────
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# セキュリティ: rootで動かさない
RUN addgroup --system appgroup && adduser --system --ingroup appgroup appuser
USER appuser

# ビルド成果物をコピー
COPY --from=builder /build/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
