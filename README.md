# Banking System POC

A proof-of-concept banking system built with Spring Boot. This project demonstrates basic transaction processing, card validation, and secure PIN handling.

## What's Included

This is a backend-only implementation with two main systems:

**System 1** handles incoming transaction requests and routes them based on card type (currently supports Visa cards only).

**System 2** validates card details, checks PINs, and processes the actual transactions.

I've also added admin and customer endpoints so you can view transactions and balances.

## Tech Stack

- Java 17
- Spring Boot 3.2
- H2 Database (runs in memory)
- Maven

## Getting Started

Make sure you have Java 17 and Maven installed.

Clone or download the project, then:
```bash
mvn clean install
mvn spring-boot:run
```

The app starts on port 8080.

## Test Cards

I've set up three test cards that load automatically:

- `4111111111111111` - PIN: 1234, Balance: $1000 (Visa - works)
- `4222222222222222` - PIN: 5678, Balance: $500 (Visa - works)
- `5333333333333333` - PIN: 9999, Balance: $2000 (Mastercard - gets rejected)

The system only processes cards starting with 4 right now.

## API Endpoints

### Process a Transaction
`POST /api/system1/transaction`

Send a JSON request like this:
```json
{
  "cardNumber": "4111111111111111",
  "pin": "1234",
  "amount": 100.00,
  "type": "withdraw"
}
```

Type can be either "withdraw" or "topup".

### View All Transactions (Admin)
`GET /api/admin/transactions`

Returns every transaction in the system.

### View Customer Transactions
`GET /api/customer/transactions/4111111111111111`

Replace the card number with the one you want to check.

### Check Balance
`GET /api/customer/balance/4111111111111111`

Shows current balance and card details.

## Testing

I've included a Postman collection in the repo. Import it and you'll have all the test cases ready to go.

You can also use curl. Here's a quick example:
```bash
curl -X POST http://localhost:8080/api/system1/transaction \
  -H "Content-Type: application/json" \
  -d '{"cardNumber":"4111111111111111","pin":"1234","amount":100.00,"type":"withdraw"}'
```

## Security Note

PINs are hashed using SHA-256 before storage. You won't find any plain text PINs in the database or logs.

## Database Access

H2 console is available at `http://localhost:8080/h2-console`

Connection details:
- URL: `jdbc:h2:mem:bankingdb`
- Username: `sa`
- Password: (leave blank)

## Project Structure
```
com.banking
├── config       - startup configuration
├── controller   - REST endpoints
├── dto          - request/response objects
├── entity       - database models
├── repository   - data access
├── service      - business logic
└── util         - helper classes
```

## Known Limitations

- Only Visa cards (starting with 4) are supported
- Database resets when you restart the app
- No frontend - everything works through APIs

## Notes

This was built as a POC to demonstrate core banking operations. It's not production-ready but shows how transaction routing, validation, and secure PIN handling would work in a real system.

The validation logic checks for missing fields, invalid amounts, wrong PINs, and insufficient balances. Each scenario returns a specific error message.

If you run into issues, check that the app is running and you're hitting the right endpoints. The console logs show what's happening with each request.