# ATIVIDADE 01/SP2 - PRODUTOR E CONSUMIDOR

* **Nome:** Juliana Murakami Oshikawa  
* **RA:** 01241043  
* **Turma:** 4ADSA

---

### Passo a passo para subir o ambiente
### Produtor

**1.** Abra o projeto **"ProdutorNotificacaoRabbitMQ"** (Java - Spring Boot) em sua IDE

**2.** Inicie o projeto e acompanhe pelo terminal 

**3.** Rode o comando `"docker ps"` e verifique se o container do RabbitMQ está rodando

![docker ps](img/image.png)

**4.** Caso o container não estiver ativo, rode o comando  `"docker compose up -d"` para subí-lo manualmente

---

### Consumidor

**1.** Abra o projeto **"ConsumidorNotificacaoRabbitMQ"** (Javascript) em sua IDE

**2.** Abra o terminal e rode o comando `"npm i"` para instalar as dependências

![npm i](img/image-1.png)

**3.** Entre na pasta *"src"* com o comando `"cd src"` e em seguida rode o comando `"json-server --watch db.json --port 3000"` para iniciar o json-server, onde irá armazenar as mensagens enviadas pelo produtor

![json server](img/image-2.png)


**4.** Abra um segundo terminal (sem fechar o anterior), entre na pasta *"src"* com o comando `"cd src"` e em seguida rode o comando "`node Consumidor.js`"

![node consumidor](img/image-4.png)

---

### Como enviar uma mensagem para teste

### Produtor

* Método: **POST**
* URL: **http://localhost:8080/notificacao/enviar**
* Exemplo de JSON: 
```json
{
    "mensagem": "Olá! Tudo bem? 😸" 
}
```

![POST](img/image-5.png)

### Consumidor

* Método: **GET**
* URL: **http://localhost:3000/mensagens**

![alt text](img/image-6.png)