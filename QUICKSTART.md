# LogTurismo — Quick Start

## Para Windows
```powershell
cd C:\Projetos\LogTurismo
.\run.bat
```

## Para Linux/Mac
```bash
cd /path/to/LogTurismo
chmod +x run.sh
./run.sh
```

## Manualmente (qualquer SO)
```bash
# 1. Compilar
javac -d bin -sourcepath src $(find src -name "*.java")

# 2. Criar JAR
jar cfm LogTurismo.jar manifest.txt -C bin .

# 3. Executar
java -jar LogTurismo.jar
```

---

Para detalhes completos, veja `README/DEVELOPER_GUIDE.md`
