## Deploy automático Java (Spring Boot) + Docker + Postgres + GHCR + GitHub Actions + VPS

### PRÉ-REQUISITOS
* VPS Linux (Ubuntu/Debian) – KingHost
* Repositório GitHub
* Aplicação Spring Boot com Flyway
* Acesso SSH ao VPS
* Conta GitHub com acesso ao GHCR 
* Dockerfile funcional
* github workflow
* docker-compose.yml
* docker-compose.prod.yml
* docker-compose.dev.yml  **para o desenvolvimento local 

### 1. CONFIGURAÇÃO INICIAL DO VPS
#### 1. Acessar o VPS
```bash
    ssh usuario@IP_DO_VPS
```

#### 2.  Atualizar o sistema
```bash
    sudo apt update && sudo apt upgrade -y
```
#### 3.  Instalar /Verificar Docker

Verificar:
```bash
    docker version
```

Se não estiver instalado, proceder com a instalação, caso contrário vá para o passo 4:
```bash
    sudo apt install -y docker.io
    sudo systemctl start docker
    sudo systemctl enable docker
```
Ou
```bash
    snap install docker 
```
#### 4. Instalar Docker Compose

Verificar
```bash
   docker compose version
```

Se não estiver instalado, proceder com a instalação, caso contrário vá para o passo 4:
```bash
    sudo apt install -y docker-compose
```

#### 5. Criar user específico para o deploy (e.g api_user)
```bash
    adduser api_user
```

#### 5. Permitir uso do Docker sem sudo
Verificar se Grupo docker existe
```bash
    getent group docker
```
❌ Se não aparecer nada: → O grupo não existe  

Criar o grupo docker manualmente, caso não exista
```bash
    groupadd docker
```
Adicionar o usuário ao grupo docker  
```bash
    usermod -aG docker api_user
```

Verificar se está adicionado ao grupo
```bash
   id api_user
```

Entra no perfil
```bash
   su - api_user
```

#### 6. Criar diretório do projeto no VPS
```bash
    mkdir -p ~/apps/website-back
    cd ~/apps/website-back
```
Copie uma única vez para o diretório criado para fazer o primeiro deploy manual:
* docker-compose.yml
* docker-compose.prod.yml

#### 7. Configurar acesso SSH seguro
1. Gerar chave SSH (local ou na máquina de deploy) 
```bash
   ssh-keygen -t ed25519 -C "github-actions"
```

2. Copiar chave pública para o VPS

*Should be in /home/usuario/.ssh/authorized_keys2
```bash
   ssh-copy-id usuario@IP_DO_VPS
```

3. Testar acesso
```bash
   ssh usuario@IP_DO_VPS
```

4. Copiar a chave privada para o secrets do Github  


### 2. CONFIGURAR VARIAVEIS DE AMBIENTE NO GITHUB **
** No repositório → Settings → Secrets → Actions crie:

	
| Nome                       | Valor 2                                  |
|:---------------------------|:-----------------------------------------|
| VPS_HOST	                  | IP_DO_VPS                                | 
| VPS_USER	                  | usuario                                  | 
| VPS_SSH_KEY                | chave privada inteira                    | 
| VPS_PATH	                  | /home/usuario/apps/java-app              | 
| GHCR_TOKEN **              | ghp_ ...                                 | 
| GHCR_USERNAME              | seu usuário GitHub                       | 
| POSTGRES_DB                | nome do banco                            | 
| POSTGRES_PASSWORD          | senha do banco                           | 
| POSTGRES_USER              | usuário do banco                         | 
| SPRING_DATASOURCE_PASSWORD | senha do banco                           | 
| SPRING_DATASOURCE_USERNAME | usuário do banco                         | 


** Para GHCR_TOKEN vá em Settings → Developer settings → Personal access tokens → Tokens (Classic)  
📌 Nunca use .env para isso  
   Em Repository permissions: Repo → all; Packages → Read

### 3. CONFIGURAR VARIÁVEIS DE AMBIENTE NO SERVIDOR (VPS)
1. Editar o arquivo ~/.bashrc
 ```bash
    nano ~/.bashrc
 ```

2. Adicionar
 ```bash
    export POSTGRES_DB=javagirlsjug
    export POSTGRES_USER=postgres
    export POSTGRES_PASSWORD=senha_do_banco
    
    export SPRING_DATASOURCE_USERNAME=postgres
    export SPRING_DATASOURCE_PASSWORD=senha_do_banco
 ```  

3. Aplicar
 ```bash
    source ~/.bashrc
 ```

4. Validar
 ```bash
    env | grep POSTGRES
 ```

### 4. PRIMEIRO DEPLOY (MANUAL – UMA VEZ)
No VPS
 ```bash
    docker login ghcr.io
    docker-compose -f docker-compose.yml -f docker-compose.prod.yml pull
    docker-compose -f docker-compose.yml -f docker-compose.prod.yml up -d
 ```


### 5. TESTAR DEPLOY
 ```bash
    docker ps
    docker logs registration_app
    curl http://<SERVIDOR>:8080/actuator/health
 ```