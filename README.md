# toptal-java-prep

Minimal Spring Boot interview-prep project targeting Java 17.

## Dev Container Setup

This repository includes a VS Code Dev Container setup under [`.devcontainer/`](/Users/kerberak/IdeaProjects/toptal-java-prep/.devcontainer).

### What each file does

- [`.devcontainer/devcontainer.json`](/Users/kerberak/IdeaProjects/toptal-java-prep/.devcontainer/devcontainer.json) defines the VS Code devcontainer, workspace folder, Maven cache mount, post-create hook, and minimal Java extensions.
- [`.devcontainer/Dockerfile`](/Users/kerberak/IdeaProjects/toptal-java-prep/.devcontainer/Dockerfile) builds a small Ubuntu-based development image with OpenJDK 17, Maven, Git, Node.js LTS, npm, and the global OpenAI Codex CLI.
- [`.devcontainer/post-create.sh`](/Users/kerberak/IdeaProjects/toptal-java-prep/.devcontainer/post-create.sh) verifies the installed toolchain and warms Maven dependencies from the workspace root.

### Included tools

- OpenJDK 17
- Maven
- Git
- Node.js LTS and npm
- OpenAI Codex CLI via `npm i -g @openai/codex`

### Expected workflow

Open the repository in VS Code and reopen it in the container. The container is designed to work from the repository root, so these commands should run directly:

```bash
java -version
mvn -version
./mvnw test
mvn test
codex --help
```

Prefer the Maven wrapper for project commands:

```bash
./mvnw test
./mvnw spring-boot:run
```

Plain Maven is also installed for interview-style shell use:

```bash
mvn test
```

### Start the dev container

From the repository root:

```bash
code .
```

Then in VS Code:

```text
Dev Containers: Reopen in Container
```

If you use the Dev Container CLI instead:

```bash
devcontainer up --workspace-folder .
devcontainer exec --workspace-folder . bash
```

### Verify the environment

After the container starts, run:

```bash
java -version
mvn -version
node -v
npm -v
codex --help
./mvnw test
mvn test
```
