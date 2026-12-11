# Criação de um Servidor de Aplicação

1. Faça o download do WildFly (Jakarta EE)
```bash
wget https://github.com/wildfly/wildfly/releases/download/25.0.1.Final/wildfly-25.0.1.Final.zip
```

2. Descompacte
```bash
unzip wildfly-25.0.1.Final.zip
```

3. No IntelliJ IDEA, clique em `Add Configuration`

<img src="../imagens/intellij_add_config.png" align="center" height=auto width=90%/>


4. No menu esquerdo, clique em `JBoss Server > Local` e selecione a pasta do WildFly descompactada no passo 2

<img src="../imagens/config_jboss.png" align="center" height=auto width=90%/>


5. Renomeie a configuração, selecione a versão do Java e, na aba `Deployment`, selecione o artefato `.war`. Por fim, clique em `Apply` e `OK`.

<img src="../imagens/configs_jboss.png" align="center" height=auto width=90%/>
