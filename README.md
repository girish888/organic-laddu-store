# TrueBites Organic Laddu Store

Spring Boot + MySQL website for selling organic laddus made with kaju, almond, dates, sunflower seeds, flax seeds, pumpkin seeds, and ghee.

## Open in IntelliJ

1. Open IntelliJ IDEA.
2. Choose `Open`.
3. Select this folder: `organic-laddu-store`.
4. Wait for Maven to load.

## MySQL setup

Create a database, or let the app create it automatically:

```sql
CREATE DATABASE organic_laddu_store;
```

Update `src/main/resources/application.properties` if your MySQL username or password is different.

The app also supports environment variables:

```text
DB_URL=jdbc:mysql://localhost:3306/organic_laddu_store?createDatabaseIfNotExist=true
DB_USERNAME=root
DB_PASSWORD=your_password
```

## Run

```bash
mvn spring-boot:run
```

Open:

```text
http://localhost:8080
```

Orders are saved in the `laddu_orders` table.
