package shain.mode;
/**
 * 社員クラス
 * エンティティクラスです
 * エンティティとはデータベースのテーブル行を表すオブジェクトのことです。
 */




public class Shain {
	/**社員ID　shain_id*/
	private int shainId;
	/**社員名 shain_mei*/
	private String shainMei;
	/**メールアドレス mailAddress*/
	private String mailAddress;
	
	/**ゲッター*/
	public int getShainId() {
		return shainId;
	}
	/**セッター*/
	public void setShainId(int shainId) {
		this.shainId = shainId;
	}
	public String getShainMei() {
		return shainMei;
	}
	public void setShainMei(String shainMei) {
		this.shainMei = shainMei;
	}
	public String getMailAddress() {
		return mailAddress;
	}
	public void setMailAddress(String mailAddress) {
		this.mailAddress = mailAddress;
	}

}
