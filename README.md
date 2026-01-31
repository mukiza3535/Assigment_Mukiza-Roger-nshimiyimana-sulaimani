Mukiza Roger 2401001428<br>
Nshimiyimana Sulaimani 2405001075

# Multi-Tier Caching Architecture

Nginx + Redis + Spring Boot (Docker)

## Architecure

Client<br>
|<br>
v<br>
Nginx (HTTP Cache)<br>
|<br>
v<br>
Spring Boot Application<br>
|<br>
v<br>
Redis (Data Cache)<br>
|<br>
v<br>
Database (optional / future)

#Request Flow

Client sends request to Nginx
Nginx:
Returns cached response if available
Otherwise forwards request to Spring Boot
Spring Boot:
Checks Redis for cached data
If not found, computes/fetches data
Stores result in Redis
Response flows back:
Spring Boot → Nginx → Client
Nginx may cache the HTTP response

## Tech Stack

Java 17+
Spring Boot
Redis
Nginx
Docker
Docker Compose

## 📁Project Structure

.<br>
├── docker-compose.yml<br>
├── nginx/<br>
│ └── nginx.conf<br>
├── spring-boot-app/<br>
│ ├── Dockerfile<br>
│ └── src/<br>
├── redis/<br>
│ └── redis.conf (optional)<br>
└── README.md

## ⚙️Configuration Highlights

🔸 Nginx<br>
Acts as reverse proxy
Configured with proxy_cache
Routes traffic to Spring Boot container
🔸 Spring Boot<br>
Uses Redis as cache provider
Annotated caching (@Cacheable, @CacheEvict)
Redis accessed via Docker network
🔸 Redis<br>
Shared cache across requests
Stores application data, not HTTP responses
