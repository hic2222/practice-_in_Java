package practice;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BlockMovingByKeyFrame extends JFrame {
    // 추가 기능 연동용 상단 상태 안내 라벨
    private static JLabel statusLabel;

    public BlockMovingByKeyFrame() {
        // [빈칸 1] 제목과 제출자 이름, 학번 쓰기
        super("상하좌우 키로 블록 이동 - 안효찬 23011709");
        setSize(350, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container c = getContentPane();
        // [빈칸 2] NORTH 영역 메시지 및 제출자 이름 출력
        statusLabel = new JLabel("상하좌우 키로 블록이 이동시킬 수 있습니다. (안효찬) | 위치: (2, 2)");
        c.add(statusLabel, BorderLayout.NORTH);

        MyPanel gridPanel = new MyPanel();
        c.add(gridPanel, BorderLayout.CENTER);

        setVisible(true);
        gridPanel.setFocusable(true);
        gridPanel.requestFocus();
    }

    static class MyPanel extends JPanel {
        private final static int ROWS = 5, COLS = 5; // 5x5 그리드
        private JLabel labels[][] = new JLabel[ROWS][COLS]; // 각 그리드 셀에 배치된 JLabel 컴포넌트

        // [빈칸 3] 현재 선택된 블록의 초기 위치 (5x5 정중앙인 2행 2열)
        private int curCol = 2, curRow = 2;

        // [빈칸 4] 색상 상수 설정 (파란색 블록, 분홍색 격자선, 흰색 기본 셀)
        private final static Color BLOCKCOLOR = Color.BLUE;   // 선택된 블록의 배경색
        private final static Color LINECOLOR = Color.PINK;    // 그리드 선을 표현할 색, 이 패널의 배경색
        private final static Color BASECOLOR = Color.WHITE;   // 선택 안 된 블록들의 배경색

        // ★ 추가 기능용 색상 및 상태 배열 (방문 흔적/도장 색칠 기능)
        private final static Color MARKCOLOR = new Color(173, 216, 230); // 하늘색 마킹 표시
        private boolean[][] marked = new boolean[ROWS][COLS];

        public MyPanel() {
            // [빈칸 5] 5행 5열, 상하좌우 셀 간격 1픽셀의 GridLayout 설정
            setLayout(new GridLayout(ROWS, COLS, 1, 1));
            setBackground(LINECOLOR); // 배경색을 입히고, 블록이 출력되면 배경색이 1픽셀만 보이게 되어 그리드 선처럼 보임

            for (int i = 0; i < labels.length; i++) {
                for (int j = 0; j < labels[i].length; j++) {
                    labels[i][j] = new JLabel();
                    labels[i][j].setOpaque(true); // 배경색 불투명
                    labels[i][j].setBackground(BASECOLOR);
                    // [빈칸 6] 생성한 JLabel을 현재 패널에 부착
                    add(labels[i][j]);
                }
            }

            // 현재 선택된 셀(블록)에 배경색 칠함
            labels[curRow][curCol].setBackground(BLOCKCOLOR);

            // key 이벤트 리스너
            this.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    int key = e.getKeyCode();

                    // ==========================================
                    // ★ 추가 기능 1: 스페이스바 입력 시 현재 셀 색칠(마킹) 토글
                    // ==========================================
                    if (key == KeyEvent.VK_SPACE) {
                        marked[curRow][curCol] = !marked[curRow][curCol];
                        updateStatus();
                        return;
                    }

                    // ==========================================
                    // ★ 추가 기능 2: 'R' 키 입력 시 모든 마킹 초기화 및 중앙(2,2) 복귀
                    // ==========================================
                    if (key == KeyEvent.VK_R) {
                        for (int i = 0; i < ROWS; i++) {
                            for (int j = 0; j < COLS; j++) {
                                marked[i][j] = false;
                                labels[i][j].setBackground(BASECOLOR);
                            }
                        }
                        curRow = 2;
                        curCol = 2;
                        labels[curRow][curCol].setBackground(BLOCKCOLOR);
                        updateStatus();
                        ((Component) e.getSource()).repaint();
                        return;
                    }

                    switch (key) {
                        case KeyEvent.VK_LEFT:
                            if (curCol == 0) // 맨 왼쪽이면 멈춤
                                break;
                            // 마킹된 칸이면 하늘색(MARKCOLOR), 아니면 흰색(BASECOLOR)으로 복원
                            labels[curRow][curCol].setBackground(marked[curRow][curCol] ? MARKCOLOR : BASECOLOR);
                            curCol--;
                            break;
                        case KeyEvent.VK_RIGHT:
                            if (curCol == COLS - 1) // 맨 오른쪽이면 멈춤
                                break;
                            labels[curRow][curCol].setBackground(marked[curRow][curCol] ? MARKCOLOR : BASECOLOR);
                            curCol++;
                            break;
                        case KeyEvent.VK_UP:
                            if (curRow == 0) // 맨 위쪽이면 멈춤
                                break;
                            labels[curRow][curCol].setBackground(marked[curRow][curCol] ? MARKCOLOR : BASECOLOR);
                            curRow--;
                            break;
                        case KeyEvent.VK_DOWN:
                            if (curRow == ROWS - 1) // 맨 아래쪽이면 멈춤
                                break;
                            labels[curRow][curCol].setBackground(marked[curRow][curCol] ? MARKCOLOR : BASECOLOR);
                            curRow++;
                            break;
                        default:
                            return;
                    }

                    labels[curRow][curCol].setBackground(BLOCKCOLOR);
                    updateStatus(); // ★ 추가 기능 3: 상단 라벨에 현재 좌표 실시간 갱신
                    ((Component) e.getSource()).repaint(); // 블록의 배경색에 변화가 발생하였기 때문에 다시 그리기 호출
                }
            });
        }

        // ★ 추가 기능 3 헬퍼 메서드: 상단 NORTH 라벨에 현재 행·열 좌표 및 마킹 상태 표시
        private void updateStatus() {
            String markState = marked[curRow][curCol] ? " [색칠됨]" : "";
            statusLabel.setText("상하좌우 이동 (안효찬) | 위치: (" + curRow + ", " + curCol + ")" + markState);
        }

        private int getArrayIndex(int x, int y) {
            return COLS * y + x;
        }
    }

    public static void main(String[] args) {
        new BlockMovingByKeyFrame();
    }
}