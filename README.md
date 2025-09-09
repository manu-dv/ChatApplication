# ChatApplication

Aplicación de chat por consola en **Java**, diseñada para practicar comunicación **cliente-servidor** usando **Sockets** y **multihilos**.

---

## 📂 Estructura del proyecto

- **server**
  - `Server.java`: inicia el servidor en el puerto `5454`, gestiona usuarios conectados y difunde mensajes entre clientes.
- **thread**
  - `UserThread.java`: gestiona la conexión de cada cliente desde el lado del servidor.
  - `ReadThread.java`: lee mensajes desde el servidor en el cliente.
  - `WriteThread.java`: captura mensajes escritos por el usuario en el cliente y los envía al servidor.
- **client**
  - `Client.java`: inicia la conexión al servidor y lanza los hilos de lectura y escritura.

---

## ⚙️ Requisitos

- **Java 8** o superior  
- Se recomienda ejecutar en el propio IDE  
