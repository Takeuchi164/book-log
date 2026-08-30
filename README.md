# BookLog

「BookLog」は、Javaを使った読書記録のアプリです。

# DEMO

積読も含めた読書記録を残し、他の人とささやかに共有することができます。
<img width="1908" height="916" alt="demo" src="https://github.com/user-attachments/assets/defce418-7ab7-4721-bb0d-e98760b6f730" />


# Features

他人の読書履歴や感想を気にすることなく自分の読書記録を残しながらも新しい本と出合えるように、検索機能や感想の共有機能は限定的に作ってあります。

# Requirement

* **Java:** 21
* **Database:** MariaDB 10.5
* **IDE:** Eclipse 2024-12

# Installation

1. Gitからリポジトリをクローン（またはZIPをダウンロード）する
2. Eclipseに「既存のGradleプロジェクト」としてインポートする
3. `src/main/resources/application.properties` のDB接続情報を自分の環境に合わせて変更する

```application.properties
設定例
spring.application.name=book-log
spring.datasource.url=jdbc:mariadb://localhost:3306/bookdb
spring.datasource.driver-class-name=org.mariadb.jdbc.Driver
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.sql.init.mode=always
logging.level.com.example.webapp.repository=debug
```

# Usage

1. MariaDBで `create database bookdb;` を実行
2. Eclipseでプロジェクトをインポートします。
[実行] -> [Spring Boot アプリケーション] （または [Java アプリケーション]）を選択して起動します。
3. `http://localhost:8080/` にアクセス

# Note

LinuxやMac環境での動作確認は行っていません。

# Author

* Takeuchi
* Sugimoto

# License
Icons and UI foundations from Simple Design System by Figma / Licensed under CC BY 4.0 (Colors modified)
（アイコンおよびUI基盤：Figma「Simple Design System」を使用／CC BY 4.0ライセンス／色を変更して利用）

This project is licensed under the [MIT License](LICENSE).
(このプロジェクトは [MIT License](LICENSE) の下で公開されています。)
