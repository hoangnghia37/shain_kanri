package shain.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import shain.mode.Shain;
import shain.util.DBUtil;

/**
 * 社員リポジトリクラス
 * 社員テーブルに対するDB操作を担当します。
 * リポジトリ（Repository）とは、データベースへのアクセス処理を
 * まとめたクラスのことです
 */
public class ShainRepository {
	/**
	 * 社員一覧を全件取得して返します。
	 *
	 * @return 社員リスト（0件の場合は空のList）
	 * @throws Exception DB操作に失敗した場合
	 */
	public List<Shain> findAll()  throws Exception {
		List<Shain> shainList = new ArrayList<Shain>();
		
		// DB接続を取得する
		Connection conn = DBUtil.getConnection();
		
		//SQL文を準備する
		String sql = "SELECT * FROM shain";
		PreparedStatement ps = conn.prepareStatement(sql);
		
		//SQL文を実行する
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			Shain shain = new Shain();
			shain.setShainId(rs.getInt("shain_id"));
			shain.setShainMei(rs.getString("shain_mei"));
			shain.setMailAddress(rs.getString("mail_address"));
			shainList.add(shain);
		}
		//クローズする（ResultSet、PreparedStatement、Connectionの順番でクローズする）
		rs.close();
		ps.close();
		DBUtil.close(conn);
		return shainList;
	}

}
