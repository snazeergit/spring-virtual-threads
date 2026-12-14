## Spring virtual threads

This application demonstrate the significance of Spring virtual threads.


**Execute Spring Boot application.**

```bash
mvn spring-boot:run
```


**Generate report using -Without Multi Threading**

```bash
  curl --request POST 'http://localhost:9191/api/v1/reports/US'  \
   --header 'Content-Type: application/json' \
   --data-raw ''
```

**Generate report using -Platform threads**

```bash
  curl --request POST 'http://localhost:9191/api/v1/reports/platform/US'  \
   --header 'Content-Type: application/json' \
   --data-raw ''
```

**Generate report using -Virtual threads**

```bash
  curl --request POST 'http://localhost:9191/api/v1/reports/virtual/US'  \
   --header 'Content-Type: application/json' \
   --data-raw ''
```


On your Mac, install ApacheBench (`ab`) with Homebrew:
```bash
brew install httpd
```
Verify it’s available:
```bash
ab -V
```
Homebrew’s `httpd` package includes the `ab` command. You’re installing it to get ApacheBench; you don’t need to start the Apache web server. [Homebrew `httpd` formula](https://formulae.brew.sh/formula/httpd)

For example, to send 100 requests to your local app:

```bash
ab -n 100 -c 10 http://localhost:9191/api/v1/reports/US
```
Here,
`ab` is Apache HTTP server benchmarking tool
`-n` is the total number of requests
`-c` is the number sent concurrently.