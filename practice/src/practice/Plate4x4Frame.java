package practice;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class Plate4x4Frame extends JFrame {
    // 16개의 색상 배열 선언 
    private Color[] color = {
        Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN,
        Color.CYAN, Color.BLUE, Color.MAGENTA, Color.GRAY,
        Color.PINK, Color.LIGHT_GRAY, Color.WHITE, Color.DARK_GRAY,
        Color.BLACK, Color.ORANGE, Color.BLUE, Color.MAGENTA
    };
    
    public Plate4x4Frame() {
        //  제목 "4x4 Color 프레임" 과 제출자 이름 학번 쓰기
        super("4x4 Color 프레임 - 안효찬 23011709"); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //  컨텐트팬 알아내기
        Container c = getContentPane();
        
        //  컨텐트팬에 4x4 격자의 GridLayout 배치관리자 지정
        c.setLayout(new GridLayout(4, 4));

        JLabel[] label = new JLabel[16]; // 16개의 JLabel 객체에 대한 레퍼런스 배열 생성

        for (int i = 0; i < label.length; i++) {
            //  JLabel 객체 생성 (실행 결과 이미지처럼 0~15 숫자가 들어가도록 설정)
            label[i] = new JLabel(Integer.toString(i));
            
            label[i].setOpaque(true); // JLabel 객체의 배경색이 불투명하게 출력되도록 지정
            
            //  JLabel 객체에 배경색 설정
            label[i].setBackground(color[i]);
            // ==========================================
            // ★ 추가 기능 구현 영역 (95점~100점 목표용)
            // ==========================================
            // 추가 기능 1-1: 텍스트 정렬 및 가독성 개선 (어두운 배경에서는 글씨를 흰색으로)
            label[i].setHorizontalAlignment(JLabel.CENTER); // 글자를 라벨 중앙에 배치
            if (color[i] == Color.BLACK || color[i] == Color.DARK_GRAY || color[i] == Color.BLUE) {
                label[i].setForeground(Color.WHITE);
            }
            
            // 추가 기능 1-2: 마우스 클릭 이벤트 (라벨 클릭 시 배경색이 무작위로 변경됨)
            label[i].addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    JLabel clickedLabel = (JLabel) e.getSource();
                    int r = (int)(Math.random() * 256);
                    int g = (int)(Math.random() * 256);
                    int b = (int)(Math.random() * 256);
                    clickedLabel.setBackground(new Color(r, g, b));
                }
            });
            // ==========================================

            //  JLabel 객체를 컨텐트팬에 부착
            c.add(label[i]);
        }

        //  창 크기 설정
        setSize(500, 200);
        //  화면에 보이게 설정
        setVisible(true);
    }

    public static void main(String[] args) {
        new Plate4x4Frame();
    }
}