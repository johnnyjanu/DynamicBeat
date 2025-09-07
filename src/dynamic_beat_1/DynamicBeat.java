package dynamic_beat_1;

import java.awt.Graphics;
import java.awt.Image;

import javax.swing.JFrame;

public class DynamicBeat extends JFrame {
	
	public DynamicBeat() {
		setTitle("Dynamic Beat");							// 제목설정
		setSize(Main.SCREEN_WIDTH, Main.SCREEN_HEIGHT);		// 창 사이즈 설정
		setResizable(false);								// 창 사이즈 변경 여부(false)
		setLocationRelativeTo(null);						// 창 위치 중앙
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);		// 창 종료시 프로그램 종료(필수)
		setVisible(true);									// 창 가시성
	}
	
}
