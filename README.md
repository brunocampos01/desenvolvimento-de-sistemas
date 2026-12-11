# Desenvolvimento de Sistemas Orientados a Objetos
![License](https://img.shields.io/badge/Code%20License-MIT-blue.svg)
![java](https://img.shields.io/badge/UFSC-Desenvolvimento%20de%20Sistemas-blue.svg)

## Requirements
| Requisite                                                               | Version      | Used by                        |
|-------------------------------------------------------------------------|--------------|--------------------------------|
| [Java (JDK)](https://adoptium.net/)                                     | 8+           | `gui/`, `handle_exceptions/`, `serialization/` |
| [JDK](https://adoptium.net/) + [Android Studio](https://developer.android.com/studio) | 17 / Koala+ | `trabalho-app_android/` (Gradle 8.7 via wrapper) |
| [IntelliJ IDEA](https://www.jetbrains.com/idea/download/)               | 2020.1+      | `application_server/`          |
| [WildFly](https://www.wildfly.org/)                                     | 25.0.1.Final | `application_server/`          |
| [MySQL](https://www.mysql.com/)                                         | 5.7          | JDBC (link externo)            |

### Conteúdos
- [Criar um servidor de aplicação JBoss](application_server/)
- [Aplicação Android - Próximos filmes](trabalho-app_android/)
- [Conexão com banco de dados - JDBC](https://github.com/brunocampos01/becoming-an-expert-data/tree/e4e71fa824614d95aaf37b164c33e3815463f08e/storage/database-cookbook/relational) (arquivado)
- [Interfaces gráficas - GUI](gui/)
- [Serialização e arquivos de texto](serialization/)
- [Exceptions](handle_exceptions/)

## How to run

Os exercícios em Java puro não usam build tool; basta o `javac`:

```bash
# GUI (abre janelas Swing)
javac -encoding UTF-8 -d out/gui gui/*.java
java -cp out/gui RetanguloEOvaisApp        # ou DesenhoSimplesApp, DesenhoSimplesPreenchidoApp, ExibeCaixaDialogo

# Exceptions
javac -encoding UTF-8 -d out/ex handle_exceptions/*.java
java -cp out/ex TryCatch                   # ou TryCatchFinally

# Serialização e arquivo de texto (os arquivos são criados na pasta atual)
javac -encoding UTF-8 -d out/ser -sourcepath serialization/src serialization/src/*/*.java
java -cp out/ser salvandoEmArquivoDeTexto.Main
java -cp out/ser serializacao.SerializadorEDesserializador
```

App Android: abra `trabalho-app_android/` no Android Studio, coloque a sua Google Maps API key em
`app/src/debug/res/values/google_maps_api.xml` e rode. Os unit tests rodam com `./gradlew test`.

---

<p  align="left">
	<br/>
	<a href="mailto:brunocampos01@gmail.com" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/email.png" width="30">
	</a>
	<a href="https://stackoverflow.com/users/8329698/bruno-campos" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/stackoverflow.png" width="30">
	</a>
	<a href="https://www.linkedin.com/in/brunocampos01" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/linkedin.png" width="30">
	</a>
	<a href="https://github.com/brunocampos01" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/github.png" width="30"></a>
	<a href="https://medium.com/@brunocampos01" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/medium.png" width="30">
	</a>
    <br/>
</p>

