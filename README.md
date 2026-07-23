# Доска объявлений

[![Application CI](https://github.com/autobol4ik/project-devops-deploy/actions/workflows/ci.yml/badge.svg?branch=project-5)](https://github.com/autobol4ik/project-devops-deploy/actions/workflows/ci.yml)

Spring Boot и React-приложение для публикации объявлений. Ветка `project-5`
собирается в Docker-образ
`autobol4ik/hexlet-5-bulletin-board:<app-sha>`, где тег равен полному SHA
коммита приложения.

Production-конфигурация поддерживает PostgreSQL, S3, Actuator probes и
graceful shutdown. Runtime-контейнер запускается непривилегированным
пользователем с UID/GID `10001`.

## Запуск контейнера

```bash
APP_SHA=<полный SHA коммита ветки project-5>
docker run --rm --name hexlet-5-app \
  -p 8080:8080 \
  -p 127.0.0.1:9090:9090 \
  -e SPRING_PROFILES_ACTIVE=dev \
  -v hexlet-5-local-data:/tmp/bulletin-images \
  "autobol4ik/hexlet-5-bulletin-board:${APP_SHA}"
```

После старта интерфейс доступен на `http://localhost:8080`, а readiness probe —
на `http://localhost:9090/actuator/health/readiness`.
