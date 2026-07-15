package shain.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
	/**
	 * 接続URL
	 * private: この変数はこのクラス内でのみ使用される
	 * static: この変数はこのクラスのインスタンスを作成しなくても使用できる
	 * final: この変数は一度値を設定すると変更できない
	 * 
	 */
	private static final String URL = "jdbc:mysql://localhost:3306/shain_kanri?"
			+ "useSSL=false&"
			+ "allowPublicKeyRetrieval=true&"
			+ "serverTimezone=UTC";
	/**
	 * 接続ユーザー
	 */
	private static final String USER = "root";
	/**
	 * 接続パスワード
	 */
	private static final String PASSWORD = "";
	/**
	 * インスタンス化禁止（ユーティリティクラスのため）
	 */
	private DBUtil() {}
	
	/**←※スラッシュ※※で書くコメントは	JavaDocコメントと呼ばれるもので、クラスやメソッドの説明を書くためのものです。
	 * 
	 * DBに接続を取得して返す
	 * <p>
	 * DBサーバー情報:
	 * <ul>
	 * 	<li>DBサーバーのIPアドレス: 127.0.0.1 (localhost)</li>
	 * 	<li>DBサーバーのポート番号: 3306</li>
	 * 	<li>DB名: shain_kanri</li>
	 * 	<li>DBユーザー名: root</li>
	 * 	<li>DBパスワード: なし</li>
	 * </ul>
	 * </p>
	 * @return DB接続オブジェクト
	 * @throws Exception DB接続に失敗した場合
	 */
	public static Connection getConnection() throws Exception {
		//DriverManagerを使用してMySQLに接続する
		//JDBCドライバを登録する
		DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
		// getConnectionメソッドを使用してMySQLに接続する
		Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
		return conn;
	}
	
	/**
	 * DB接続を閉じる
	 * <p>
	 * nullが渡された場合はなにもしません。
	 * </p>
	 * 
	 * @param conn クローズするConnection(nullも可能)
	 */
	public static void close(Connection conn) {
		if (conn != null) {
			try {
				conn.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}
