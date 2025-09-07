package dynamic_beat_5;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class DynamicBeat extends JFrame {
	
	private Image screenImage;
	private Graphics screenGraphic;
	
	// 시작화면 배경 이미지
	private Image introBackground = new ImageIcon(Main.class.getResource("/images/introBackground(Title).jpg")).getImage();
	
	// 메뉴바
	private JLabel menuBar = new JLabel(new ImageIcon(Main.class.getResource("/images/menuBar.png")));
	
	// 나가기 버튼
	private ImageIcon exitButtonEnteredImage = new ImageIcon(Main.class.getResource("/images/exitButtonEntered.png"));
	private ImageIcon exitButtonBasicImage = new ImageIcon(Main.class.getResource("/images/exitButtonBasic.png"));
	
	// 시작하기, 나가기 버튼 이미지
	private ImageIcon startButtonBasicImage = new ImageIcon(Main.class.getResource("/images/startButtonBasic.png"));
	private ImageIcon startButtonEnteredImage = new ImageIcon(Main.class.getResource("/images/startButtonEntered.png"));
	private ImageIcon quitButtonBasicImage = new ImageIcon(Main.class.getResource("/images/quitButtonBasic.png"));
	private ImageIcon quitButtonEnteredImage = new ImageIcon(Main.class.getResource("/images/quitButtonEntered.png"));
	
	private JButton exitButton = new JButton(exitButtonBasicImage);
	private JButton startButton = new JButton(startButtonBasicImage);
	private JButton quitButton = new JButton(quitButtonBasicImage);
	
	// 마우스 위치 좌표
	private int mouseX, mouseY;
	
	public DynamicBeat() {
		setUndecorated(true);
		setTitle("Dynamic Beat");							// 제목설정
		setSize(Main.SCREEN_WIDTH, Main.SCREEN_HEIGHT);		// 창 사이즈 설정
		setResizable(false);								// 창 사이즈 변경 여부(false)
		setLocationRelativeTo(null);						// 창 위치 중앙
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);		// 창 종료시 프로그램 종료(필수)
		setVisible(true);
		setBackground(new Color(0, 0, 0, 0));
		setLayout(null);
		
		// 종료 버튼
		exitButton.setBounds(1245, 0, 30, 30);
		// 기본 버튼 이미지 디자인 삭제
		exitButton.setBorderPainted(false);
		exitButton.setContentAreaFilled(false);
		exitButton.setFocusPainted(false);
		// 버튼에 마우스 추적 함수
		exitButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				exitButton.setIcon(exitButtonEnteredImage);
				exitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
//				Music buttonEnteredMusic = new Music("buttonEnteredMusic.mp3", false);
//				buttonEnteredMusic.start();
			}
			@Override
			public void mouseExited(MouseEvent e) {
				exitButton.setIcon(exitButtonBasicImage);
				exitButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}
			@Override
			public void mousePressed(MouseEvent e) {
//				Music buttonPressedMusic = new Music("buttonPressedMusic.mp3", false);
//				buttonPressedMusic.start();
				try {
					Thread.sleep(1000);
				} catch(InterruptedException ex) {
					ex.printStackTrace();
				}
				System.exit(0);
			}
		});
		add(exitButton);
		
		// 시작하기 버튼
		startButton.setBounds(1245, 0, 30, 30);
		// 기본 버튼 이미지 디자인 삭제
		exitButton.setBorderPainted(false);
		startButton.setContentAreaFilled(false);
		startButton.setFocusPainted(false);
		// 버튼에 마우스 추적 함수
		startButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				startButton.setIcon(startButtonEnteredImage);
				startButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
//				Music buttonEnteredMusic = new Music("buttonEnteredMusic.mp3", false);
//				buttonEnteredMusic.start();
			}
			@Override
			public void mouseExited(MouseEvent e) {
				startButton.setIcon(startButtonBasicImage);
				startButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}
			@Override
			public void mousePressed(MouseEvent e) {
//				Music buttonPressedMusic = new Music("buttonPressedMusic.mp3", false);
//				buttonPressedMusic.start();
				try {
					Thread.sleep(1000);
				} catch(InterruptedException ex) {
					ex.printStackTrace();
				}
				System.exit(0);
			}
		});
		add(startButton);
		
		
		
		
		// 메뉴바
		menuBar.setBounds(0, 0, 1280, 30);
		menuBar.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				mouseX = e.getX();
				mouseY = e.getY();
			}
		});
		menuBar.addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {
				int x = e.getXOnScreen();
				int y = e.getYOnScreen();
				setLocation(x - mouseX, y - mouseY);
			}
		});
		add(menuBar);
		
		// intro 음악 재생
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
		paintComponents(g);									// 추가로 그릴 그림(동적 X), 버튼, 메뉴 바 등
		this.repaint();
	}
	
}
