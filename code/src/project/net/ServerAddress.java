package project.net;

public record ServerAddress(String ip, int port) {
	@Override
	public String toString() {
		return ip + ":" + port;
	}
}
