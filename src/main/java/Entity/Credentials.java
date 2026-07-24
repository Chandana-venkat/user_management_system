// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package Entity;

public class Credentials {
    private int credentialsId;
    private String username;
    private String loginPassword;

    public Credentials() {
    }

    public Credentials(int credentialsId, String username, String loginPassword) {
        this.credentialsId = credentialsId;
        this.username = username;
        this.loginPassword = loginPassword;
    }

    public int getCredentialsId() {
        return this.credentialsId;
    }

    public void setCredentialsId(int credentialsId) {
        this.credentialsId = credentialsId;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getLoginPassword() {
        return this.loginPassword;
    }

    public void setLoginPassword(String loginPassword) {
        this.loginPassword = loginPassword;
    }

    public String toString() {
        return "Credentials{credentialsId=" + this.credentialsId + ", username='" + this.username + '\'' + ", loginPassword='" + this.loginPassword + '\'' + '}';
    }
}
