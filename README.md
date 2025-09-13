### README — Stocky Rewards Service

A Spring Boot project for managing stock rewards.

## Requirements
- Java 17+
- Maven
- PostgreSQL

## Setup
1. Create a PostgreSQL database:
   ```sql
   CREATE DATABASE stocky;
- The application will not start if the PostgreSQL database is not running or if the username/password in `application.properties` is incorrect.


2. Update application.properties with your DB username and password.

3. Run the schema/data initialization: Spring will automatically load data.sql.

4. Start the application: mvn spring-boot:run


### APIs

1. Create user

```
POST /users/create
Example body:
{
    "userName":"ritik2",
    "email":"ritik2@gmail.com"
}
Example response:
{
    "id": 7,
    "email": "ritik2@gmail.com",
    "userName": "ritik2",
    "createdAt": "2025-09-11T20:32:02.962047"
}
```
2. Reward

```
POST /reward
Example body:
{
  "userId": 3,
  "stockSymbol": "TCS",
  "quantity": 5
}
Example response:
{
    "id": 4,
    "userId": 3,
    "stockSymbol": "TCS",
    "quantity": 5,
    "priceAtRewarded": 3564.50,
    "rewardTime": "2025-09-11T23:05:33.954383"
}
```

3. INR value of the user’s stock

```
GET /historical-inr/3

Example response:
[
    {
        "date": "2025-09-11",
        "totalInrValue": 40329.320000000000
    }
]
```
4. Total shares rewarded today, current INR value

```
GET /stats/3

Example response:
{
    "todayShares": {
        "TCS": 5.000000,
        "RELIANCE": 2.000000
    },
    "portfolioValue": 22599.20000000
}
```
4. all stock rewards for the user for today

```
GET /today-stocks/7

Example response:
[
    {
        "id": 5,
        "userId": 7,
        "stockSymbol": "TCS",
        "quantity": 5.000000,
        "priceAtRewarded": 3480.460000,
        "rewardTime": "2025-09-12T00:22:11.175998"
    }
]
```

### Price updates
- Hourly random price updates stored in stock_price (simulates external market feed).

### Database schema

- users → user_id, email, user_name, created_at
- stock_price → id, stock_symbol, price, last_updated
- rewards → id, user_id, stock_symbol, quantity, price_at_rewarded, reward_time 
- ledger → id, user_id, stock_symbol, entry_type, account, amount, created_at



### Scaling 
- Indexes: rewards(user_id, reward_time), ledger(user_id, created_at), stock_price(stock_symbol).  
- Concurrency: use transactions to handle at-least-once event delivery.

### What I skipped (due to time)
- Authentication/authorization.  
- Global error handling (consistent error payloads).  
- Input validation with Bean Validation.  


I