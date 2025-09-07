package dynamic_beat_5;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;

import javazoom.jl.player.Player;

public class Music extends Thread {
	
	private Player player;
	private boolean isLoop;
	private File file;
	private FileInputStream fis;
	private BufferedInputStream bis;
	
	public Music(String name, boolean isLoop) {
		try {
			this.isLoop = isLoop;
			file = new File(Main.class.getResource("/music/" + name).toURI());
			fis = new FileInputStream(file);
			bis = new BufferedInputStream(fis);
			player = new Player(bis);
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	// 현재 재생중인 노래의 시간값 불러오는 메소드
	public int getTime() {
		if(player == null)
			return 0;
		return player.getPosition();
	}

	// 노래 종료 메소드
	public void close() {
		isLoop = false;
		player.close();
		this.interrupt();
	}
	
	// 음악 실행 메소드
	@Override
	public void run() {
		try {
			do {
				player.play();
				fis = new FileInputStream(file);
				bis = new BufferedInputStream(fis);
				player = new Player(bis);
			} while(isLoop);
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
