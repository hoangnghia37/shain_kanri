package shain;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import shain.mode.Shain;
import shain.util.DBUtil;

/**
 * 社員一覧画面コントローラークラス
 * 
 */
@WebServlet("/shain/ichiran")
public class ShainIchiranController extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			//リファクタリング:表面上の動作は変えずに、
			//コードの構造を改善すること
			//
			//DBUtilクラスのgetConnectionメソッドを使用してDB接続を取得する
			Connection conn = DBUtil.getConnection();
			
			//社員一覧を取得する
			//prepareStatementメソッドを使用して、SQL文を準備する
			//prepareは「準備する」という意味、Statementは「SQL文を実行するためのオブジェクト」という意味です。
			PreparedStatement ps = conn.prepareStatement("SELECT * FROM shain");
			
			//executeQueryメソッドを使用して、SQL文を実行する
			//executeは「SQL文を実行する」という意味です。Queryは「問い合わせ」という意味です。
			//Resultは「結果」という意味で、Setは「集合」という意味です。
			ResultSet rs = ps.executeQuery();
			//Jspに渡すためのListを作成ｓる
			List<Shain> shainList = new ArrayList<Shain>();
			

			/**
			 * 今回は結果をコンソールに表示してみる
			 */
			
			while (rs.next()) {
				/**
				 * SELECT `shain`.`shain_id`.
				 * `shain`.`shain_mei`,
				 * `shain`.`mail_address`, 
				 * `shain`.`password`,
				 * `shain`.`busho_id`,
				 * `shain`.`yakushoku`,
				 *  `shain`.`nyuusha_bi`,
				 *  `shain`.`kyuyo`,
				 * FROM `shain`
				 */
				System.out.println(rs.getInt("shain_id") + " " + rs.getString("shain_mei") + " " + rs.getString("mail_address"));
				
				//Shainオブジェクトを作成す
				Shain shain = new Shain();
				//Shainオブジェクトに値をセットする
				shain.setShainId(rs.getInt("shain_id"));
				shain.setShainMei(rs.getString("shain_mei"));
				shain.setMailAddress(rs.getString("mail_address"));
				//ShainオブジェクトをListに追加する
				shainList.add(shain);
			}
			//ResultSetをリクエストコープに保存する
			req.setAttribute("shainList", shainList);

			
			//PreparedStatementをクローズする
			ps.close();
			//Connectionをクローズする
			DBUtil.close(conn);
			
		} catch (Exception e) {
				e.printStackTrace();
			}
		
		//一覧JSPにフォワードする
		req.getRequestDispatcher("/WEB-INF/view/shain/ichiran.jsp")
						.forward(req, resp);
		}
			

	}
