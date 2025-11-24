# LogTurismo — Developer & Maintainer Guide

Purpose
- This document helps a new developer understand, run, debug, and maintain the LogTurismo Java Swing application located in `C:\Projetos\LogTurismo`.
- It summarizes project layout, how to build/run/debug, important implementation details, common warnings you may encounter, and per-file descriptions.

Contents (quick links)
- Project overview
- Prerequisites and recommended VS Code extensions
- Build, run and debug (javac / java / jar / VS Code)
- Project structure and package responsibilities
- File-by-file description (models, views, controller, database, util)
- Common warnings and how we fixed them
- Maintenance checklist / next tasks

---

**Project overview**
- Language: Java (tested with JDK 21).
- UI: Swing (JFrame/JPanel/JTable/DefaultTableModel).
- Architecture: lightweight MVC-ish separation with packages:
  - `com.logturismo.model` — domain entities (Usuario, Veiculo, PacoteTuristico, Reserva, etc.)
  - `com.logturismo.view` — Swing screens (Tela1..Tela15, login, principal)
  - `com.logturismo.controller` — `ApplicationController` orchestrates views and database
  - `com.logturismo.database` — `DatabaseManager` singleton with in-memory lists
  - `com.logturismo.util` — (if present) helper utilities
  - `com.logturismo.Main` — application entry

Notes about the runtime
- The app uses an in-memory `DatabaseManager` for mock/demo data. There is no external DB by default.
- Metrics implemented: OTIF, Custo/KM, Margem de Lucro and tourism revenue/costs (see `DatabaseManager`).

---

**Prerequisites**
- JDK 21 (or JDK 11+ compatible, but project compiled against 21 in development).
- Git (recommended) to track changes.
- Visual Studio Code with Java tooling (recommended extensions below).

Recommended VS Code extensions
- Language Support for Java(TM) by Red Hat (`redhat.java`)
- Debugger for Java (`vscjava.vscode-java-debug`)
- Java Test Runner (`vscjava.vscode-java-test`) — optional
- Maven for Java (`vscjava.vscode-maven`) — optional, if you convert to Maven
- CheckStyle/SpotBugs — optional static analysis

Workspace settings
- A `.vscode/settings.json` was added to mark `src` as a Java source root:
```json
{
  "java.project.sourcePaths": ["src"]
}
```
If the Java language server reports "Incorrect Package", run the command palette → `Java: Clean the Java language server workspace` and reload the window.

---

How to build & run from command line (PowerShell on Windows)

1) Compile all `.java` files into `bin`:
```powershell
cd 'C:\Projetos\LogTurismo'
& javac -d bin -sourcepath src (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
```
2) Run the app (Main class):
```powershell
& 'C:\Program Files\Java\jdk-21\bin\java.exe' -cp bin com.logturismo.Main
```
3) Create a runnable JAR (optional)
```powershell
# Example: create manifest.txt with 'Main-Class: com.logturismo.Main' then:
& jar cfm LogTurismo.jar manifest.txt -C bin .
# Run:
& 'C:\Program Files\Java\jdk-21\bin\java.exe' -jar LogTurismo.jar
```

Debugging from terminal (listen for remote debugger) — example used during development
```powershell
& 'C:\Program Files\Java\jdk-21\bin\java.exe' -agentlib:jdwp=transport=dt_socket,server=n,suspend=y,address=localhost:56748 -cp bin com.logturismo.Main
```
- This starts Java paused (suspend=y) waiting for the IDE to attach at the specified port.
- In VS Code, create a Remote Attach configuration (see below) and attach to that port.

VS Code launch config (recommended) — add to `.vscode/launch.json`:
```json
{
  "version": "0.2.0",
  "configurations": [
    {
      "type": "java",
      "name": "Launch Main",
      "request": "launch",
      "mainClass": "com.logturismo.Main",
      "projectName": "LogTurismo"
    },
    {
      "type": "java",
      "name": "Attach to Main (JDWP)",
      "request": "attach",
      "hostName": "localhost",
      "port": 56748
    }
  ]
}
```
- Use "Launch Main" for normal debug runs. Use the attach config when you start Java externally with JDWP flags.

---

Project structure and responsibilities

Top-level important files/directories
- `src/` — Java source code
- `bin/` — compiled classes (output of javac)
- `README/` — existing project readmes; this file `README/DEVELOPER_GUIDE.md` added for maintainers
- `.vscode/settings.json` — workspace Java source path

Detailed packages and files (per-file summaries)

Package: `com.logturismo`
- `Main.java` — Application entry point. Instantiates `ApplicationController` and calls `iniciarAplicacao()`.
- `package-info.java` — package javadoc marker.

Package: `com.logturismo.controller`
- `ApplicationController.java` — central orchestrator. Responsibilities:
  - Starts the app and opens the login screen.
  - Wires event listeners from `TelaPrincipal` and all `Tela*` views to actions that call `DatabaseManager` methods.
  - Handles authentication gating via `TelaLogin` and `TelaLoginDialog`.
  - Contains helper methods `abrirTelaLogin()`, `abrirTelaPrincipal()` and `sair()` (now returns to login instead of exiting the JVM).
  - Note: There are several `catch (Exception ...)` initially; we progressively narrowed many of them to multicatch for common parsing exceptions. Review each handler when changing behavior.

Package: `com.logturismo.database`
- `DatabaseManager.java` — in-memory singleton "database" for demo data. Responsibilities:
  - Manage lists for `Usuario`, `Veiculo`, `PacoteTuristico`, `Reserva`, `OrcamentoFrete`, `OrdemServico`, `Insumo`, `Manutencao`, `ContaPagar`, `Parceiro`.
  - CRUD-style methods: `adicionarX`, `atualizarX`, `listarX`, `buscarXPorId`, etc.
  - Initialize realistic mock data via `inicializarDados()` (users, vehicles, packages, orders, etc.).
  - Implement business metrics: OTIF (`calcularOTIF()`), Custo por KM (`calcularCustoPorKM()`), tourism sales/costs (`calcularVendasTotaisTurismo()`, `calcularCustoTotalTurismo()`).

Package: `com.logturismo.model`
- Models (OOP entities) — each file is a simple POJO storing fields and getters/setters. Brief notes:
  - `Usuario.java` — user entity: id, nome, email, senha, tipo (CLIENTE, ADMIN), ativo flag, contato info.
  - `Veiculo.java` — vehicle entity: id, placa, modelo, marca, ano, tipo (CARRO/CAMINHAO/MOTO), custoAquisicao, quilometragem, status.
  - `PacoteTuristico.java` — travel package: id, nome, destino, datas, custo/venda, tipo (e.g., "Aventura", "Cultural"), descrição.
  - `Reserva.java` — booking/reservation: id, usuarioId, pacoteTuristicoId, quantidade, valorTotal, voucher.
  - `OrcamentoFrete.java` — freight quote: id, usuarioId, origem, destino, peso/dimensions, urgencia, valor, prazo.
  - `OrdemServico.java` — service/order for logistics: id, origem, destino, status, motoristaId, veiculoId, custo estimado.
  - `Insumo.java` — inventory item: nome, tipo, unidade, quantidade, pontoMinimo, valorUnitario.
  - `Manutencao.java` — maintenance entry: id, veiculoId, tipo, descricao, oficina, custo, status.
  - `ContaPagar.java` — payable account entry: fornecedor, valor, vencimento, pago flag.
  - `Parceiro.java` — partner/supplier entity.

Package: `com.logturismo.view`
- Swing UI screens. Each `TelaX` is a JFrame/JDialog-style class providing UI components and listener registration methods. Most have:
  - constructors receiving initial list data (e.g., `new Tela4CadastroVeiculos(database.listarVeiculos())`),
  - `addXListener` methods to register callbacks,
  - public `atualizarTabela(List<...>)` and `getLinhaSelecionada()` helpers.

Files in `view` and what they do:
- `TelaLogin.java` — main login window with fields for email/password and register button; fires login/register events.
- `TelaLoginDialog.java` — modal `JDialog` used by controller; collects email/password. Implemented as a proper modal dialog (with `showDialog()`, `getEmail()`, `getSenha()`).
- `TelaPrincipal.java` — main menu/dashboard with buttons to open 15 modules (Tela1..Tela15). Has `showOnlyClientModules()` to hide admin modules for CLIENTE users.
- `Tela1OrcamentoFrete.java` — freight quote screen (origin/destination, dimensions), allows requesting a quote and shows options.
- `Tela2VitrinePacotes.java` — package marketplace/vitrine; filters by type and allows viewing details and reserving packages.
- `Tela3AcompanhamentoPedidos.java` — order/reservation tracking; displays two tables (orcamentos and reservas). Exposes `atualizarFretes()/atualizarReservas()` used by controller.
- `Tela4CadastroVeiculos.java` — vehicles CRUD screen (add/edit/mark INATIVO). Exposes `limparCampos()`, numeric getters.
- `Tela5EstoqueInsumos.java` — inventory management (add/update insumos). Has `limparCampos()` and robust numeric parsing.
- `Tela6OrdensServico.java` — order assignment and status management for logistics.
- `Tela7Roteirizacao.java` — route optimization UI (placeholder for generating routes).
- `Tela8Manutencoes.java` — maintenance scheduling and registering completions.
- `Tela9RelatoriosOperacional.java` — operational reports (shows OTIF and Custo/KM statistics).
- `Tela10CadastroClientes.java` — client/customer management screen.
- `Tela11MontagemPacotes.java` — assembly of tourism packages; calculates margin.
- `Tela12GestParceiros.java` — manage partners/suppliers.
- `Tela13Booking.java` — simplified booking UI (uses `Reserva`).
- `Tela14ContasPagar.java` — accounts payable UI and payment marking.
- `Tela15RelatoriosVendas.java` — sales reports and KPIs (vendas, custos, margem).

Package: `com.logturismo.util`
- If present, holds small helpers. (Check the folder for utility classes used by multiple modules.)

---

Common warnings and how to address them
- "Incorrect Package" (editor warning): often caused by the Java language server not seeing `src` as a source root. Solution: `.vscode/settings.json` includes `"java.project.sourcePaths": ["src"]`. After adding this, run Command Palette → `Java: Clean the Java language server workspace` → reload window.
- Broad `catch (Exception e)`: The code had many catch-all blocks. We replaced many with targeted multicatch clauses (e.g., `NumberFormatException`, `DateTimeParseException`, `IllegalArgumentException`, `NullPointerException`). When changing these, test the handler thoroughly to avoid hiding unexpected runtime errors.
- Anonymous inner classes vs. lambdas: Editor suggests turning `new ActionListener() { ... }` into lambdas. This is a safe style change and reduces warnings.
- "Field can be final": Some fields (especially UI components) can be made `final` — harmless and encouraged.
- Overridable method call in constructor: Be cautious when calling methods that subclasses may override from constructors; prefer final/private helper methods where appropriate.

---

How to debug & test changes
- Manual smoke test (recommended after any change):
  1. Compile.
  2. Run `com.logturismo.Main`.
  3. Try these flows:
     - Login as `admin@example.com` (or inspect `DatabaseManager.inicializarDados()` for mock credentials). Confirm you reach `TelaPrincipal`.
     - Reserve a package from `Tela2` and verify `Tela3` shows the reservation.
     - Create an orcamento in `Tela1` and verify it appears in `Tela3`.
     - Add an insumo in `Tela5` and update it; confirm table refresh.
     - Schedule a manutencao in `Tela8` and register it as completed.
     - Click `Sair` in `TelaPrincipal`: you should return to the login screen (no JVM exit).

- Using VS Code Debugger:
  - Use the Java extension launch configuration shown above to launch within the editor or attach to an externally started process.
  - Put breakpoints in `ApplicationController`, `DatabaseManager`, or any `Tela` class to inspect runtime behavior.

---

Maintenance checklist — prioritized tasks for the next developer
1. Friendly package names in `Tela3`:
   - Problem: `Reserva` stores `pacoteTuristicoId`, but `Tela3` currently shows `Pacote #id`. Fix: update `Tela3.atualizarReservas()` to look up `PacoteTuristico` by id using `DatabaseManager.buscarPacotePorId(...)` and display `pacote.getNome()` and destination.
2. Dynamic `veiculo` list in `Tela8`:
   - Replace any hard-coded plate combos with `database.listarVeiculos().stream().map(Veiculo::getPlaca)` and refresh when vehicles change.
3. Replace remaining broad `catch (Exception)` in `ApplicationController` and other classes with targeted exception types and add logging.
4. Add unit/integration tests (JUnit) for `DatabaseManager` operations and for any standalone logic (e.g., financial calculations).
5. Consider moving to Maven/Gradle for reproducible builds and dependency management.
6. Add persistence (SQLite / H2) if demo data should be persistent across runs.
7. Improve UI UX: consistent spacing, i18n strings externalization, validation for numeric fields.

---

Contributing guidelines (quick)
- Follow the existing code style: short, focused edits; avoid renaming many files in a single change.
- Run the app and smoke test before committing.
- When changing exception handling, catch specific exceptions; log unexpected ones.
- Write small, testable changes and add unit tests where possible.

---

Contacts / provenance
- This project started as a Swing demo ERP-style app for logistics & tourism. Many UI and controller fixes were applied iteratively.

If you want, I can also:
- Add a `launch.json` and `tasks.json` to automate compile/run in VS Code.
- Add JUnit tests for `DatabaseManager` and basic controller flows.
- Convert to a Maven project skeleton to simplify builds.

---

Appendix: Quick commands summary
- Compile all sources:
```powershell
& javac -d bin -sourcepath src (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
```
- Run app:
```powershell
& 'C:\Program Files\Java\jdk-21\bin\java.exe' -cp bin com.logturismo.Main
```
- Start JVM for remote debug (suspend until IDE attaches):
```powershell
& 'C:\Program Files\Java\jdk-21\bin\java.exe' -agentlib:jdwp=transport=dt_socket,server=n,suspend=y,address=localhost:56748 -cp bin com.logturismo.Main
```

---

End of developer guide. If you want, I will:
- Add `launch.json` + `tasks.json` to the `.vscode` folder to automate compile + run + debug.
- Split this guide into smaller files (e.g., `SETUP.md`, `ARCHITECTURE.md`, `MAINTENANCE.md`) if you prefer separate documents.

Tell me which follow-up you'd like next.