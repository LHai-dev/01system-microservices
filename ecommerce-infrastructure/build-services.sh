#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
SRC="$ROOT/../ecommerce-system"
OUT="$ROOT/services"

mvn -f "$SRC/pom.xml" clean package -DskipTests

# copy <module-path> <service-name>
copy() {
  local jar
  jar="$(find "$SRC/$1/target" -maxdepth 1 -name '*.jar' \
    ! -name '*.original' ! -name '*-sources.jar' ! -name '*-javadoc.jar' | head -n1)"
  if [ -z "$jar" ]; then
    echo "no jar found in $1/target" >&2
    exit 1
  fi
  mkdir -p "$OUT/$2"
  cp "$jar" "$OUT/$2/app.jar"
  echo "$2 <- $(basename "$jar")"
}

copy gateway-service          gateway-service
copy order-service/order-service-main        order-service
copy customer-service/customer-service-main  customer-service
copy business-service/business-service-main  business-service
copy payment-service/payment-service-main    payment-service
copy user-service/user-service-main          user-service
copy notification-service                    notification-service

for d in "$OUT"/*/; do
  [ -f "$d/app.jar" ] || continue
  cat > "$d/Dockerfile" <<'EOF'
FROM eclipse-temurin:25-jre-alpine
WORKDIR /app
COPY app.jar app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
EOF
done

echo "done. jars in $OUT"
