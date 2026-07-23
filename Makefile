SHELL := /bin/bash

GRADLE := ./gradlew --no-daemon
IMAGE_NAME ?= autobol4ik/hexlet-4-bulletin-board
IMAGE_TAG ?= dev
CONTAINER_NAME ?= hexlet-4-app

.PHONY: install test lint lint-fix frontend-check frontend-build check build \
	run start docker-build docker-run

install:
	$(GRADLE) dependencies
	npm ci --prefix frontend

test:
	$(GRADLE) test

lint:
	$(GRADLE) spotlessCheck

lint-fix:
	$(GRADLE) spotlessApply

frontend-check:
	npm run lint --prefix frontend
	npm run type-check --prefix frontend

frontend-build:
	npm run build --prefix frontend

check: lint test frontend-check frontend-build

build: check
	$(GRADLE) bootJar

run:
	$(GRADLE) bootRun

start: run

docker-build:
	docker build --tag $(IMAGE_NAME):$(IMAGE_TAG) .

docker-run:
	docker run --rm --name $(CONTAINER_NAME) \
		--publish 8080:8080 \
		--publish 127.0.0.1:9090:9090 \
		--env SPRING_PROFILES_ACTIVE=dev \
		--volume hexlet-4-local-data:/tmp/bulletin-images \
		$(IMAGE_NAME):$(IMAGE_TAG)
