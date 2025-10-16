package jp.co.monocrea;

public class UserInfo {
  int userId;
  String userName;

  public UserInfo create(int userId, String userName) {
    UserInfo userInfo = new UserInfo();
    userInfo.setUserId(userId);
    userInfo.setUserName(userName);

    return userInfo;
  }

  private void setUserId(int userId) { this.userId = userId; }

  private int getUserId() { return userId; }

  private void setUserName(String userName) { this.userName = userName; }

  private String getUserName() { return userName; }
}
