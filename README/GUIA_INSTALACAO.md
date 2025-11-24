# 🚀 Guia de Instalação e Execução - LogTurismo

## 📋 Índice
1. [Pré-requisitos](#pré-requisitos)
2. [Estrutura do Projeto](#estrutura-do-projeto)
3. [Como Compilar](#como-compilar)
4. [Como Executar](#como-executar)
5. [Criar JAR Executável](#criar-jar-executável)
6. [Troubleshooting](#troubleshooting)

---

## ✅ Pré-requisitos

### Java Development Kit (JDK)
- **Versão**: Java 21 ou superior
- **Download**: https://www.oracle.com/java/technologies/downloads/

### Verificar Instalação
```bash
# Verificar versão do Java
java -version

# Deve exibir algo como:
# java version "21" 2023-09-19
```

### Definir Variáveis de Ambiente

#### Windows
1. Abra **Variáveis de Ambiente**:
   - Win + X → Sistema → Informações avançadas → Variáveis de Ambiente
2. Clique em **Nova** (em Variáveis de sistema)
3. Nome: `JAVA_HOME`
4. Valor: `C:\Program Files\Java\jdk-21`
5. Clique em **OK**
6. Na lista, selecione `Path` e clique em **Editar**
7. Clique em **Novo** e adicione: `C:\Program Files\Java\jdk-21\bin`
8. Clique em **OK** e reinicie o terminal

#### Linux/macOS
```bash
# Adicione ao final do arquivo ~/.bashrc ou ~/.zshrc
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk
export PATH=$JAVA_HOME/bin:$PATH

# Recarregue o arquivo
source ~/.bashrc  # ou source ~/.zshrc
```

---

## 📁 Estrutura do Projeto

```
LogTurismo/
├── src/                              # Código-fonte
│   └── com/logturismo/
│       ├── Main.java               # Ponto de entrada
│       ├── model/                  # Classes de dados
│       ├── view/                   # Telas (GUI)
│       ├── controller/             # Lógica de negócio
│       ├── database/               # Gerenciador de dados
│       └── util/                   # Utilidades
├── bin/                             # Arquivos compilados
├── build.bat                        # Script de build (Windows)
├── build.sh                         # Script de build (Linux/macOS)
├── create-jar.bat                   # Criar JAR (Windows)
├── create-jar.sh                    # Criar JAR (Linux/macOS)
├── Makefile                         # Build com make
├── manifest.mf                      # Manifest do JAR
├── LogTurismo.jar                   # Aplicativo executável (gerado)
└── README_PROJETO.md                # Documentação

```

---

## 🔨 Como Compilar

### Opção 1: Script de Build (Recomendado)

**Windows:**
```bash
cd C:\Projetos\LogTurismo
build.bat
```

**Linux/macOS:**
```bash
cd ~/Projetos/LogTurismo
chmod +x build.sh
./build.sh
```

### Opção 2: Usando Makefile

```bash
# Compilar
make compile

# Compilar e executar
make all

# Ver opções
make help
```

### Opção 3: Comando Manual

```bash
cd C:\Projetos\LogTurismo

# Compilar
javac -d bin -sourcepath src ^
  src\com\logturismo\*.java ^
  src\com\logturismo\model\*.java ^
  src\com\logturismo\view\*.java ^
  src\com\logturismo\controller\*.java ^
  src\com\logturismo\database\*.java
```

---

## ▶️ Como Executar

### Opção 1: Executar Diretamente (após compilação)

**Windows:**
```bash
java -cp bin com.logturismo.Main
```

**Linux/macOS:**
```bash
java -cp bin com.logturismo.Main
```

### Opção 2: Usar Script de Build

**Windows:**
```bash
build.bat
# Irá compilar E executar automaticamente
```

**Linux/macOS:**
```bash
./build.sh
# Irá compilar E executar automaticamente
```

### Opção 3: Usar Makefile

```bash
make run
```

---

## 📦 Criar JAR Executável

### Passo 1: Compilar (se ainda não tiver)
```bash
make compile
# ou
javac -d bin -sourcepath src src/com/logturismo/*.java src/com/logturismo/model/*.java src/com/logturismo/view/*.java src/com/logturismo/controller/*.java src/com/logturismo/database/*.java
```

### Passo 2: Criar JAR

**Windows:**
```bash
cd bin
"C:\Program Files\Java\jdk-21\bin\jar.exe" cf ..\LogTurismo.jar com\
cd ..
```

**Linux/macOS:**
```bash
cd bin
jar cf ../LogTurismo.jar com/
cd ..
```

### Passo 3: Executar JAR

```bash
java -jar LogTurismo.jar
```

---

## 🔐 Credenciais de Teste

Use as seguintes contas para testar o sistema:

| Email | Senha | Tipo | Permissões |
|-------|-------|------|-----------|
| admin@logturismo.com | 123456 | ADMIN | Todas |
| joao@email.com | 123456 | CLIENTE | Cliente |
| carlos@logturismo.com | 123456 | MOTORISTA | Motorista |

---

## 🎯 15 Telas Disponíveis

### Módulo Cliente (3 Telas) 🟢
1. **Tela 1**: Orçamento Rápido de Frete
2. **Tela 2**: Vitrine de Pacotes Turísticos
3. **Tela 3**: Acompanhamento de Pedidos/Reservas

### Módulo Logística (6 Telas) 🔵
4. **Tela 4**: Cadastro de Veículos e Frotas
5. **Tela 5**: Controle de Estoque e Insumos
6. **Tela 6**: Gestão de Ordens de Serviço
7. **Tela 7**: Roteirização e Alocação de Viagens
8. **Tela 8**: Gestão de Manutenções
9. **Tela 9**: Relatórios de Desempenho (OTIF)

### Módulo Turismo (6 Telas) 🟣
10. **Tela 10**: Cadastro de Clientes
11. **Tela 11**: Montagem de Pacotes Turísticos
12. **Tela 12**: Gestão de Parceiros/Fornecedores
13. **Tela 13**: Gestão de Reservas (Booking)
14. **Tela 14**: Gestão de Contas a Pagar
15. **Tela 15**: Relatórios de Vendas e Rentabilidade

---

## 🐛 Troubleshooting

### Erro: "javac: command not found"
**Solução**: 
- Verifique se Java está instalado: `java -version`
- Adicione Java ao PATH (veja seção de Pré-requisitos)

### Erro: "source path does not exist"
**Solução**:
- Certifique-se de que está no diretório correto
- Use caminhos absolutos: `C:\Projetos\LogTurismo`

### Erro: "class not found"
**Solução**:
```bash
# Limpe arquivos compilados antigos
make clean

# Recompile
make compile
```

### Erro: "port already in use" (ao executar JAR)
**Solução**:
- Feche outras instâncias da aplicação
- Ou execute em porta diferente

### Erro de Compilação com caracteres especiais
**Solução**:
```bash
# Use encoding UTF-8
javac -encoding UTF-8 -d bin -sourcepath src ...
```

---

## 📊 Informações do Sistema

- **Linguagem**: Java 21
- **Framework GUI**: Swing (AWT)
- **Banco de Dados**: Em memória (ArrayList)
- **Arquivos Compilados**: ~100 KB (aprox.)
- **JAR Executável**: ~150 KB (aprox.)

---

## 🔄 Fluxo de Uso Típico

1. **Iniciar aplicação**
   ```bash
   java -jar LogTurismo.jar
   # ou
   make run
   ```

2. **Fazer login**
   - Email: `admin@logturismo.com`
   - Senha: `123456`

3. **Explorar telas**
   - Clique nos botões da tela principal
   - Preencha formulários
   - Visualize dados em tabelas

4. **Sair**
   - Clique em "Sair" na tela principal
   - Confirme

---

## 📝 Notas Importantes

- ⚠️ **Dados em Memória**: Os dados não são persistidos. Ao fechar a aplicação, os dados são perdidos.
- 🔒 **Segurança**: Não use em produção sem melhorias de segurança.
- 📱 **Compatibilidade**: Funciona em Windows, Linux e macOS.
- 🎨 **Interface**: Otimizada para telas com resolução 1024x768 ou superior.

---

## 💬 Suporte

Para problemas, verifique:
1. Java está instalado corretamente
2. Variáveis de ambiente estão configuradas
3. Todos os arquivos `.java` estão presentes em `src/`
4. Não há espaços em nomes de pastas no caminho

---

**Última atualização**: Novembro 2025  
**Versão**: 1.0.0
