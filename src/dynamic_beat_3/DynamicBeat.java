package dynamic_beat_3;

import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class DynamicBeat extends JFrame {
	
	private Image screenImage;
	private Graphics screenGraphic;
	
	private Image introBackground;
	
	public DynamicBeat() {
		setTitle("Dynamic Beat");							// 제목설정
		setSize(Main.SCREEN_WIDTH, Main.SCREEN_HEIGHT);		// 창 사이즈 설정
		setResizable(false);								// 창 사이즈 변경 여부(false)
		setLocationRelativeTo(null);						// 창 위치 중앙
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);		// 창 종료시 프로그램 종료(필수)
		setVisible(true);									// 창 가시성
		
		introBackground = new ImageIcon(Main.class.getResource("/images/MainCat.jpg")).getImage();
		
		Music introMusic = new Music("Unwelcome School.mp3", true);
		introMusic.start();
	}
	
	// 약속된 메소드 中1
	// paint 메소드는 JFrame 상속 메소드중 제일 처음 화면을 그려주는 메소드(약속, 불변)
	public void paint(Graphics g) {
		screenImage = createImage(Main.SCREEN_WIDTH, Main.SCREEN_HEIGHT);
		screenGraphic = screenImage.getGraphics();
		screenDraw(screenGraphic); 							// 이 메소드가 그림
		g.drawImage(screenImage, 0, 0, null); 
	}
	
	
	public void screenDraw(Graphics g) {
		g.drawImage(introBackground, 0, 0, null);
		this.repaint();
	}
	
}
