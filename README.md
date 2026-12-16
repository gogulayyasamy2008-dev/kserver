# Java DevOps Project 2

Beginner Java 17 and Maven project with two source classes, a JUnit test, and a GitHub Actions CI pipeline.

## Run locally

```bash
mvn clean verify
java -cp target/classes com.example.App
```

## GitHub
Create an empty repository, then from this extracted project directory:

```bash
git init
git add .
git commit -m "Add second Java DevOps project"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/java-devops-project-2.git
git push -u origin main
```

The workflow runs automatically on pushes and pull requests. See the Actions tab.
