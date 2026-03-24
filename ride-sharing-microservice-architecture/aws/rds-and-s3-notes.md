# AWS RDS and S3 Integration Notes

## Amazon RDS
For production deployment:
- Provision separate PostgreSQL databases or schemas for rider, driver, and trip domains
- Replace local `SPRING_DATASOURCE_URL` values with RDS endpoints
- Use AWS Secrets Manager or ECS task secrets for credentials

Example:
```properties
spring.datasource.url=jdbc:postgresql://your-rds-endpoint:5432/riderdb
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

## Amazon S3
Typical ride-sharing use cases for S3:
- Driver onboarding documents
- Insurance / vehicle verification uploads
- User profile images
- Audit export files

You can extend this project by adding:
- `spring-cloud-aws-starter-s3`
- File upload endpoint in a dedicated `document-service`
- Pre-signed URL generation for direct browser uploads

## ECS
Suggested production pattern:
- Push each service image to ECR
- Deploy as ECS Fargate services behind an Application Load Balancer
- Route traffic from ALB to API Gateway
- Private service-to-service networking via service discovery or internal ALB
