package shain;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import shain.mode.Shain;
import shain.repository.ShainRepository;

// 社員一覧画面コントローラークラス

@WebServlet("/shain/ichiran")
public class ShainIchiranController extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//社員リポジトリを読み込む
		ShainRepository shainRepository = new ShainRepository();
		try {
			//社員一覧を取得する
			List<Shain> shainList = shainRepository.findAll();
			//ResultSetをリクエストコープに保存する
			req.setAttribute("shainList", shainList);
		} catch (Exception e) {
				e.printStackTrace();
		}
		
		//一覧JSPにフォワードする
		req.getRequestDispatcher("/WEB-INF/view/shain/ichiran.jsp")
						.forward(req, resp);
		}
	}
