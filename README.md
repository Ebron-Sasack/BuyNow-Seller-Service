# BuyNow Seller Service

## Overview

The Seller Service manages seller accounts, business information, store profiles, and seller verification within the BuyNow microservices architecture. It enables users to apply as sellers and allows administrators to review and approve seller registrations.

## Features

- Seller Registration
- Seller Profile Management
- Store Management
- Business Verification
- Seller Approval/Rejection
- Seller Status Tracking

## Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Cloud OpenFeign
- MySQL/PostgreSQL
- Maven

## APIs

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | /api/v1/sellers/apply | Apply as a seller |
| GET | /api/v1/sellers/{id} | Get seller details |
| PUT | /api/v1/sellers/{id} | Update seller profile |
| GET | /api/v1/sellers | Get all sellers |
| PATCH | /api/v1/sellers/{id}/approve | Approve seller |
| PATCH | /api/v1/sellers/{id}/reject | Reject seller |

## Responsibilities

- Maintain seller profiles
- Store business information
- Manage seller verification workflow
- Handle seller approval status
- Manage store details

## Integrations

- Auth Service
- User Service
- Product Service

## Author

Ebron Sasack
