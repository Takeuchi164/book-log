# BookLog

「BookLog」は、Javaを使った読書記録のアプリです。

# DEMO

積読も含めた読書記録を残し、他の人とささやかに共有することができます。
<img width="1908" height="916" alt="demo" src="https://github.com/user-attachments/assets/defce418-7ab7-4721-bb0d-e98760b6f730" />


# Features

他人の読書履歴や感想を気にすることなく自分の読書記録を残しながらも新しい本と出合えるように、検索機能や感想の共有機能は限定的に作ってあります。

# Team Development & Role
職業訓練での共同開発（全2名 / 開発期間：約半月）

* **担当役割**: リーダー / フロントエンド・バックエンド開発（閲覧・検索機能） / 画面設計・環境構築
* **主な担当機能**:
  * **画面設計・遷移図の作成**: Figmaを用いたワイヤーフレームおよび画面遷移・動線の設計
  * **閲覧・検索機能の実装**: Spring Boot（バックエンド）およびフロントエンド（HTML/CSS等）を統合した検索・閲覧機能の設計・コーディング
  * **開発環境の構築**: EclipseおよびGit/GitHubの初期設定・プロジェクト構築手順の整備、チームへの共有

# Design & Architecture

## Screen Transitions & Wireframes
Figmaで作成した実際の画面デザインと、ボタン操作による画面の繋がり（画面遷移）をまとめた図です。
<img width="10201" height="6871" alt="wireframe" src="https://github.com/user-attachments/assets/45b62b03-c71d-4876-a1c1-720514494931" />

## Class Diagram
ava（Spring Boot）のバックエンドにおける、コントローラー・サービス・リポジトリ・エンティティなどのクラス構造や、オブジェクト同士の関係性を表したクラス図です。draw.ioで作成しました。

### 閲覧機能
<img width="696" height="492" alt="class-diagram2" src="https://github.com/user-attachments/assets/5c400b79-b17d-463a-a2ae-e388c51f4c04" />

### 検索機能
<img width="685" height="492" alt="class-diagram1" src="https://github.com/user-attachments/assets/f34c6b0a-36c9-4706-99a1-c7854605a2e9" />


## Database Design (ER Diagram)
MariaDBでのデータ管理を行うためのテーブル設計および、テーブル同士のリレーション（繋がり）を可視化したER図です。draw.ioで作成しました。

### 閲覧機能
<img width="1159" height="784" alt="er-diagram1" src="https://github.com/user-attachments/assets/ff20f2ee-6d2b-4330-8756-fd9c7b8def25" />

### 検索機能
<img width="1159" height="784" alt="er-diagram2" src="https://github.com/user-attachments/assets/bc5e79a9-0514-445a-a6b4-4998cfe99abf" />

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
