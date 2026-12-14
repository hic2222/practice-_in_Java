package practice;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MoneyChangerFrame extends JFrame {
    public MoneyChangerFrame() {
        setTitle("Money Changer - 안효찬 23011709"); // 프레임 title에 이름 학번 표시
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(new MyPanel());
        setSize(320, 320);
        setVisible(true);
    }

    class MyPanel extends JPanel {
        private int[] unit = {50000, 10000, 1000, 500, 100, 50, 10, 1}; // 환산할 돈의 종류
        private String[] text = {"오만원", "만원", "천원", "500원", "100원", "50원", "10원", "1원"}; // 환산할 돈의 이름
        private JTextField source; // 사용자로부터 금액이 입력될 텍스트 필드
        private JTextField[] tf = new JTextField[8]; // 환산된 돈의 개수가 출력될 텍스트필드
        private JLabel totalLabel; // 추가 기능: 총 화폐 개수 표시 라벨

        public MyPanel() {
            setBackground(Color.YELLOW); // 패널의 배경색 설정 (노란색)
            setLayout(null); // 패널의 배치관리자 제거

            // 금액 레이블
            JLabel la = new JLabel("금액");
            la.setHorizontalAlignment(JLabel.RIGHT);
            la.setSize(50, 20);
            la.setLocation(20, 20);
            add(la); // 레이블 la를 패널에 추가하기

            // 금액을 입력하는 JTextField
            source = new JTextField(30);
            source.setSize(100, 20);
            source.setLocation(80, 20);
            add(source);

            // 계산 버튼
            JButton calcBtn = new JButton("계산");
            calcBtn.setSize(60, 20);
            calcBtn.setLocation(185, 20);
            add(calcBtn);

            // 추가 기능 1: 초기화 버튼
            JButton resetBtn = new JButton("초기화");
            resetBtn.setMargin(new Insets(0, 0, 0, 0));
            resetBtn.setSize(48, 20);
            resetBtn.setLocation(250, 20);
            add(resetBtn);

            // 계산된 액수별 돈의 갯수
            for (int i = 0; i < text.length; i++) {
                la = new JLabel(text[i]);
                la.setHorizontalAlignment(JLabel.RIGHT);
                la.setSize(50, 20);
                la.setLocation(50, 50 + i * 20);
                add(la);

                tf[i] = new JTextField(30);
                tf[i].setHorizontalAlignment(JTextField.CENTER);
                tf[i].setSize(70, 20);
                tf[i].setLocation(120, 50 + i * 20);
                tf[i].setEditable(false); // 추가 기능 2: 출력창 임의 수정 방지
                tf[i].setBackground(Color.WHITE);
                add(tf[i]);
            }

            // 추가 기능 3: 총 화폐 개수 요약 라벨
            totalLabel = new JLabel("총 화폐 개수 : 0개");
            totalLabel.setHorizontalAlignment(JLabel.CENTER);
            totalLabel.setSize(200, 25);
            totalLabel.setLocation(60, 225);
            add(totalLabel);

            // 계산 버튼의 Action 리스너
            ActionListener calcAction = new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String str = source.getText().trim(); // 텍스트 필드 source에 입력된 금액 문자열 가지고 오기
                    if (str.length() == 0) return; // 입력된 금액이 없음

                    try {
                        int money = Integer.parseInt(str); // 입력된 금액 문자열 str을 정수로 변환
                        if (money < 0) {
                            JOptionPane.showMessageDialog(MyPanel.this, "0 이상의 금액을 입력하세요.", "입력 오류", JOptionPane.WARNING_MESSAGE);
                            return;
                        }

                        int res;
                        int totalCount = 0;
                        for (int i = 0; i < unit.length; i++) {
                            res = money / unit[i]; // unit[i]의 개수 계산
                            tf[i].setText(Integer.toString(res)); // 정수 res를 문자열로 바꾸기
                            totalCount += res;
                            if (res > 0)
                                money = money % unit[i]; // money 갱신
                        }
                        totalLabel.setText("총 화폐 개수 : " + totalCount + "개");
                    } catch (NumberFormatException ex) {
                        // 추가 기능 4: 숫자 외 문자열 입력 시 예외 처리 경고창
                        JOptionPane.showMessageDialog(MyPanel.this, "정수 형태의 금액만 입력해주세요.", "입력 오류", JOptionPane.ERROR_MESSAGE);
                        source.setText("");
                        source.requestFocus();
                    }
                }
            };

            calcBtn.addActionListener(calcAction);
            source.addActionListener(calcAction); // Enter 키 입력 시에도 계산 실행

            // 초기화 버튼 Action 리스너
            resetBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    source.setText("");
                    for (int i = 0; i < tf.length; i++) {
                        tf[i].setText("");
                    }
                    totalLabel.setText("총 화폐 개수 : 0개");
                    source.requestFocus();
                }
            });
        }
    }

    public static void main(String[] args) {
        new MoneyChangerFrame();
    }
}