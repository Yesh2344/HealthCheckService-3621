# HealthCheckService

[![Java](https://img.shields.io/badge/Java-17-blue)](https://adoptium.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-green)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/License-MIT-yellow)](LICENSE)

## Overview

HealthCheckService is a production‑ready microservice that monitors the health of external HTTP endpoints. 
It exposes a single REST endpoint (`/health`) that returns a JSON payload describing the status of each configured service.

Key features:

* **Spring Boot** – rapid development, embedded Tomcat, and auto‑configuration. 
* **Configuration‑driven** – services to monitor are defined in `application.yml`. 
* **Robust error handling** – timeouts, connection errors, and unexpected responses are captured. 
* **Logging** – SLF4J with Logback provides structured logs. 
* **Unit tests** – JUnit 5 + Mockito ensure core logic works as expected. 

## Getting Started

### Prerequisites

* Java 17 or higher
* Gradle 8.0+ (wrapper included)

### Installation

<!-- small cleanup -->

<!-- rewrote this part -->

<!-- noticed this could be clearer -->
