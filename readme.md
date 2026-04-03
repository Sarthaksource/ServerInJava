# 🚀 Java Server Performance Comparison

This project implements and compares three different types of server architectures in Java:

- **Single-threaded server**
- **Multi-threaded server (naive implementation)**
- **Thread pool-based server**

Each server is evaluated under:
- Normal execution (without load testing)
- Load conditions using **Apache JMeter** (60,000 threads in 60 seconds)


## 🧠 Server Implementations

### 🔹 Single-Threaded Server
- Handles one request at a time
- Simple and predictable
- No concurrency support


### 🔹 Multi-Threaded Server (Naive)
- Creates a new thread per request
- Supports concurrency
- High overhead due to thread creation


### 🔹 Thread Pool Server
- Uses a fixed pool of reusable threads
- Efficient resource management
- Designed for high performance and scalability


## 🧪 Testing Approach

Each server was tested using:

- Manual client requests
- Apache JMeter for load testing

### Metrics Observed
- Response Time  
- Latency  
- Throughput  
- Stability (variance in response time)


## 📸 Screenshots

Each section below includes:
1. Server execution  
2. Client interaction  
3. JMeter results  


## 🖥️ Single-Threaded Server

### Server
![Single Server](screenshots/singlethreadedServer.png)

### Client
![Single Client](screenshots/singlethreadedClient.png)

### JMeter
![Single JMeter](screenshots/singlethreadedJMeter.png)


## 🖥️ Multi-Threaded Server

### Server
![Multi Server](screenshots/multithreadedServer.png)

### Client
![Multi Client](screenshots/multithreadedClient.png)

### JMeter
![Multi JMeter](screenshots/multithreadedJMeter.png)


## 🖥️ Thread Pool Server

### JMeter
![Thread Pool JMeter](screenshots/threadPoolJMeter.png)


## 📊 Observations (JMeter Results)

### ✅ Thread Pool Server — Best Performance
- Fastest response time  
- Lowest variance  
- Most stable behavior  
- Efficient thread reuse  


### ⚠️ Multi-Threaded Server — Worst Performance
- High latency  
- High jitter (inconsistent response times)  
- Poor scalability under load  
- Overhead from excessive thread creation  


### ⚖️ Single-Threaded Server
- Stable and predictable  
- Slightly slower than thread pool  
- No concurrency support  
- Limited scalability  


## 🏁 Conclusion

- Thread pool is the most efficient and scalable approach
- Naive multithreading leads to performance issues under load
- Single-threaded servers are reliable but not suitable for concurrent environments


## 🔮 Future Improvements

- Implement non-blocking (asynchronous) server  
- Compare with frameworks like Netty  
- Add CPU and memory benchmarking  
- Simulate real-world workloads  