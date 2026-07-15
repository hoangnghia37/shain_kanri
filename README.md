
# 📘 **README.md（HAL名古屋レポート風）— ShainKanri（社員管理システム）**

```markdown
# HAL名古屋  
## JV31 エンドポイントプログラミング（Java）  
### 社員管理システム（ShainKanri）  
#### 作成者：ホアン・チョン・ギア（Hoang Trong Nghia）  
#### 学籍番号：NHS40584  
---

## 1. 概要（Overview）

本プロジェクト「**ShainKanri（社員管理システム）**」は、Java Servlet・JSP・MySQL を用いて  
社員情報を管理する Web アプリケーションである。  
授業内で学習した MVC モデル、JDBC によるデータベース接続、Servlet によるコントローラ処理を実践する目的で作成した。

---

## 2. 開発目的（Purpose）

- Web アプリケーションの基本構造（MVC）の理解  
- Servlet / JSP を用いた画面遷移とデータ表示  
- JDBC による MySQL との連携  
- Git / GitHub を用いたバージョン管理の習得  
- 実務に近い社員管理機能の基礎実装

---

## 3. 使用技術（Technologies）

### Backend
- Java 8+
- Servlet / JSP
- JDBC
- Tomcat（Pleiades Eclipse）

### Database
- MySQL / MariaDB  
- 文字コード：UTF-8MB4

### Tools
- Pleiades Eclipse  
- XAMPP  
- Git / GitHub  

---

## 4. システム構成（System Structure）

```
ShainKanri/
│
├── WEB-INF/
│   ├── src/
│   │   ├── shain/
│   │   │   ├── ShainIchiranController.java   # 社員一覧コントローラ
│   │   │   ├── mode/Shain.java               # 社員モデル
│   │   │   └── util/DBUtil.java              # DB接続ユーティリティ
│   └── view/
│       └── shain/ichiran.jsp                 # 社員一覧画面
│
├── shain_kanri.sql                           # DB構築用SQL
└── README.md
```

---

## 5. データベース構築手順（Database Setup）

XAMPP の MySQL を使用する場合、以下のコマンドでデータベースを作成する。

```bash
mysql -u root -p --default-character-set=utf8mb4 < shain_kanri.sql
```

### ※エラー対処  
`Directory not empty` が発生した場合：

1. MySQL を停止  
2. 以下のフォルダを削除  
   ```
   C:\xampp\mysql\data\shain_kanri
   ```
3. 再度 SQL を実行する

---

## 6. 動作確認方法（How to Run）

1. Eclipse にプロジェクトをインポート  
2. Tomcat を設定  
3. サーバー起動  
4. ブラウザで以下にアクセス  

```
http://localhost:8080/ShainKanri/shain/ichiran
```

---

## 7. 実装機能（Implemented Features）

### ✔ 社員一覧表示（Read）
- データベースから社員情報を取得  
- Servlet で処理し JSP で表示  
- MVC の基本構造を確認できる  

### ✔ JDBC による DB 接続
- DBUtil による接続管理  
- PreparedStatement による安全な SQL 実行  

---

## 8. コード例（Sample Code）

### 社員一覧取得（Controller）

```java
PreparedStatement ps = conn.prepareStatement("SELECT * FROM shain");
ResultSet rs = ps.executeQuery();

List<Shain> shainList = new ArrayList<>();

while (rs.next()) {
    Shain shain = new Shain();
    shain.setShainId(rs.getInt("shain_id"));
    shain.setShainMei(rs.getString("shain_mei"));
    shain.setMailAddress(rs.getString("mail_address"));
    shainList.add(shain);
}
```

---

## 9. 今後の課題（Future Work）

- 社員登録（INSERT）機能の追加  
- 社員情報編集（UPDATE）  
- 社員削除（DELETE）  
- ログイン機能の実装  
- Spring Boot への移行による拡張  

---

## 10. まとめ（Conclusion）

本システムは、Java Servlet・JSP・JDBC を用いた Web アプリケーション開発の基礎を  
総合的に学習するための教材として構築した。  
今後は CRUD 機能の拡張やフレームワーク導入を通じて、より実践的な開発へ発展させる予定である。

---

## 11. 作者情報（Author）

- 氏名：ホアン・チョン・ギア（Hoang Trong Nghia）  
- GitHub：@hoangnghia37 [(github.com in Bing)](https://www.bing.com/search?q="https%3A%2F%2Fgithub.com%2Fhoangnghia37")
  
