# 🛡️ FIRCO Sanctions Screening Simulator

> AML Name & Transaction Screening Engine — Spring Boot REST API  
> Built by [Tajudeen Jalaudin](https://github.com/Tajudeenj)

## Overview

Simulates **FIRCO Trust** (name screening) and **FIRCO Continuity** (transaction screening) logic used in Tier-1 UAE banks for AML compliance. Screens individuals/entities against OFAC, UN, and PEP watchlists.

Built from hands-on experience delivering FIRCO implementation across all ADIB affiliates.

## Architecture

```
POST /api/v1/screening/name
POST /api/v1/screening/transaction
          │
          ▼
  SanctionsScreeningService
   ├── Exact Match → BLOCKED (score: 100)
   ├── Fuzzy Match → REVIEW  (score: 75)
   ├── PEP Match   → PEP_ALERT (score: 60)
   └── No Match    → CLEAR   (score: 0)
```

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Framework | Spring Boot 3.x |
| Language | Java 17 |
| API | REST / JSON |
| Build | Maven |

## Quick Start

```bash
git clone https://github.com/Tajudeenj/firco-sanctions-simulator.git
cd firco-sanctions-simulator
mvn spring-boot:run
```

## Sample Requests

**Name Screening:**
```json
POST /api/v1/screening/name
{
  "name": "Iran Nuclear Corp",
  "entityType": "ORGANIZATION"
}
```

**Response:**
```json
{
  "status": "BLOCKED",
  "matchType": "EXACT_MATCH",
  "riskScore": 100,
  "message": "Entity found on OFAC/UN Sanctions list. Transaction blocked."
}
```

## Risk Score Guide

| Score | Status | Action |
|-------|--------|--------|
| 0 | CLEAR | Proceed |
| 60 | PEP_ALERT | Enhanced due diligence |
| 75 | REVIEW | Manual review |
| 100 | BLOCKED | Block transaction |

## Related Skills

`FIRCO Trust` `FIRCO Continuity` `AML` `Sanctions Screening` `Spring Boot` `Java` `Banking Compliance`

---
*Part of the [Tajudeen Jalaudin](https://github.com/Tajudeenj) Banking Tech Portfolio*
