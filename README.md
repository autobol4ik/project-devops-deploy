# Доска объявлений

[![Application CI](https://github.com/autobol4ik/project-devops-deploy/actions/workflows/ci.yml/badge.svg?branch=project-3)](https://github.com/autobol4ik/project-devops-deploy/actions/workflows/ci.yml)

Spring Boot и React-приложение для публикации объявлений. Ветка `project-3`
собирается в Docker-образ
`autobol4ik/hexlet-3-bulletin-board:<app-sha>`, где тег равен полному SHA
коммита приложения.

Приложение: [https://hexlet-3.duckdns.org](https://hexlet-3.duckdns.org)

## Запуск контейнера

```bash
APP_SHA=<полный SHA коммита ветки project-3>
docker run --rm --name hexlet-3-app \
  -p 8080:8080 \
  -p 127.0.0.1:9090:9090 \
  -e SPRING_PROFILES_ACTIVE=dev \
  -v hexlet-3-local-data:/tmp/bulletin-images \
  "autobol4ik/hexlet-3-bulletin-board:${APP_SHA}"
```

После старта интерфейс доступен на `http://localhost:8080`, а readiness probe —
на `http://localhost:9090/actuator/health/readiness`.
