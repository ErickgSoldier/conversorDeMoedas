# 💱 Conversor de Moedas (Currency Converter)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)

## 📝 Descrição
Projeto desenvolvido como parte do **Challenge Java** do programa **ONE (Oracle Next Education) + Alura**. O objetivo é criar um conversor de moedas que interage com o usuário via console e consome dados atuais de uma API externa.

## 🔨 Funcionalidades
* Menu interativo via console.
* Conversão de moedas em tempo real (USD, BRL, ARS, COP).
* Consumo da **ExchangeRate-API**.
* Desserialização de JSON usando a biblioteca **GSON**.

## 💻 Tecnologias Utilizadas
* **Java** (JDK 17 ou superior)
* **Gson** (Biblioteca do Google para JSON)
* **Java.net.http** (Para requisições HTTP)
* **IntelliJ IDEA** (IDE)

## ⚙️ Como Executar
1.  **Clone** este repositório.
2.  Abra o projeto na sua IDE favorita (Recomendado: IntelliJ).
3.  Adicione a biblioteca **Gson** às dependências do projeto.
4.  Obtenha uma chave gratuita em [ExchangeRate-API](https://www.exchangerate-api.com/).
5.  No arquivo `Main.java`, substitua `"SUA-CHAVE-AQUI"` pela sua chave.
6.  Execute a classe `Main`.

## 📌 Exemplo de Uso
```text
Escolha uma opção válida:
1) USD (Dólar) => ARS (Peso Argentino)
...
Digite o valor para converter: 100
Valor convertido: 35000.00 ARS