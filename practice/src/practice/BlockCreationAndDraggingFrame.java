package practice;
import java.awt.Color;
import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class BlockCreationAndDraggingFrame extends JFrame {
    public BlockCreationAndDraggingFrame() {
        
        super("블록 생성 및 드래깅 배치 - 안효찬 23011709"); 
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        MyPanel contentPane = new MyPanel();
        setContentPane(contentPane);

        setVisible(true);
        contentPane.setFocusable(true);
        contentPane.requestFocus();
    }

    class MyPanel extends JPanel {
        private MyMouse ml = new MyMouse();

        public MyPanel() {
            setLayout(null); // 배치 관리자 제거 (절대 위치 배치를 위해 필수)

            this.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    // ==========================================
                    // ★ 추가 기능 1: 'c' 키를 누르면 모든 블록 초기화(삭제)
                    // ==========================================
                    if (e.getKeyChar() == 'c' || e.getKeyChar() == 'C') {
                        MyPanel.this.removeAll(); // 패널의 모든 컴포넌트 제거
                        MyPanel.this.repaint();   // 화면 갱신
                        return;
                    }

                    if (e.getKeyChar() != 'm') // m이 아닌 다른 키가 눌러진 경우
                        return;

                    // 라벨 la를 생성한다.
                    JLabel la = new JLabel();
                    
                    // 라벨 la 크기를 (80, 80)으로 설정한다.
                    la.setSize(80, 80);
                    
                    // 라벨 la 생성 위치를 (100, 100)으로 설정한다.
                    la.setLocation(100, 100);
                    
                    //  라벨 la를 불투명하게 한다.
                    la.setOpaque(true);

                    int r = (int) (Math.random() * 256);
                    int g = (int) (Math.random() * 256);
                    int b = (int) (Math.random() * 256);
                    la.setBackground(new Color(r, g, b));

                    //  라벨 la에 마우스 리스너를 달아야 한다.
                    la.addMouseListener(ml);
                    
                    // 라벨 la에 모션 리스너를 달아야 한다.
                    la.addMouseMotionListener(ml);

                    MyPanel.this.add(la); // 현재 패널에 레이블 부착
                    
                    // 추가 기능 2-1: 새로 생성된 블록이 기존 블록에 가려지지 않고 맨 위에 보이도록 설정
                    MyPanel.this.setComponentZOrder(la, 0); 
                    
                    MyPanel.this.repaint(); // 패널 다시 그리기
                }
            });
        }

        class MyMouse extends MouseAdapter { // 마우스 리스너
            private Point pressedP = null;

            @Override
            public void mousePressed(MouseEvent e) {
                JLabel la = (JLabel) e.getSource();

                // ==========================================
                // 추가 기능 3: 마우스 우클릭 시 해당 블록 개별 삭제
                // ==========================================
                if (SwingUtilities.isRightMouseButton(e)) {
                    MyPanel.this.remove(la);
                    MyPanel.this.repaint();
                    return;
                }

                // ==========================================
                // 추가 기능 2-2: 클릭한 블록을 가장 위(Z-Order 0번)로 가져오기
                // ==========================================
                MyPanel.this.setComponentZOrder(la, 0);
                MyPanel.this.repaint();

                pressedP = e.getPoint(); // 마우스가 눌러진 위치 저장
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (pressedP == null) return; // 우클릭 후 드래그 예외 방지

                Point draggedP = e.getPoint();
                int distX = draggedP.x - pressedP.x; // 마우스 드래그된 거리 x
                int distY = draggedP.y - pressedP.y; // 마우스 드래그된 거리 y

                JLabel la = (JLabel) e.getSource(); // 마우스가 드래그된 JLabel 컴포넌트
                la.setLocation(la.getX() + distX, la.getY() + distY); // 마우스가 드래그되는 거리만큼 la 이동
            }
        }
    }

    public static void main(String[] args) {
        new BlockCreationAndDraggingFrame();
    }
}