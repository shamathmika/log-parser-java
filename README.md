# About
This is a command-line application that parses a log (`.txt`) file with each line containing a log entry of various categories. It then classifies these logs to their respective categories, performs aggregations based on the log category and saves the aggregations in `JSON` files.<br>
The current logs are of one of these types:
| |**APM Logs (Application Performance Metrics)**|**Application Logs**| **Request Logs**|
|---|--------------------|--------------------|--------------------|
|eg|`timestamp=2024-02-24T16:22:15Z metric=cpu_usage_percent host=webserver1 value=72`|`timestamp=2024-02-24T16:22:20Z level=INFO message="Scheduled maintenance starting" host=webserver1`| `timestamp=2024-02-24T16:22:25Z request_method=POST request_url="/api/update" response_status=202 response_time_ms=200 host=webserver1`|
|keys|- **`metric`** = `cpu_usage_percent`, `memory_usage_percent`, `disk_usage_percent` etc <br>- **`value`** will have the respective value|- **`level`** can be `INFO`, `ERROR`, `DEBUG`, `WARNING`|- **`request_url`** can be `/api/update`, `/api/status`, `/api/retry` etc <br>- **`response_time_ms`** has the response time for the API route <br>-**`response_status`** has the response status for the API route|
|find| for each `metric`:<br>- `minimum`<br>- `median`<br>- `average`<br>- `max`|for each `level`:<br>- `count`|for each route:<br>- `min` of `response_time`<br>- `50_percentile` of `response_time`<br>- `90_percentile` of `response_time`<br>- `95_percentile` of `response_time`<br>- `99_percentile` of `response_time`<br>- `max` of `response_time`<br>- `count` of `response_status`|
|file|`apm.json`|`application.json`|`request.json`|

***Notes***
1. To run the program, use the command `./LogParser.sh --file <filename.txt>` from the LogParser root directory (might have to run `chmod +x LogParser.sh` once to give it permission to run)
2. The parser ignores a log entry in case it is corrupted or incomplete
3. Output files are created even if no entry exists for that type
4. **Part I.pdf** contains the solutions for the first question along with the class diagram
5. **LogParser** is the solution for the second question - Java code and JUnit unit tests

# Class Diagram

![Individual Project - Log Parser - Class Diagram](https://github.com/user-attachments/assets/ad8759b5-a947-4802-9076-4f3df0b00478)


***
[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/s-rKpyLY)
