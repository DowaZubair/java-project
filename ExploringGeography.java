import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ExploringGeography extends JFrame {

    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);

    private int currentQuestion = 0;
    private int scoreEasy = 0;
    private int scoreHard = 0;
    private boolean isEasyLevel = true;

    private JLabel questionLabel;
    private JLabel imageLabel;
    private JProgressBar progressBar;
    private RoundedButton[] optionButtons = new RoundedButton[4];
    private RoundedButton nextButton;

    private int selectedIndex = -1;

    private Question[] easyQuestions = new Question[10];
    private Question[] hardQuestions = new Question[10];

    class Question {
        String questionText;
        String imageFile;
        String[] options;
        int correctIndex;

        Question(String text, String img, String[] opts, int correct) {
            questionText = text;
            imageFile = img;
            options = opts;
            correctIndex = correct;
        }
    }

    public ExploringGeography() {
        setTitle("");
        setSize(900, 600);
        setUndecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createQuestions();

        mainPanel.add(openingScreen(), "Opening");
        mainPanel.add(guidanceScreen(), "Guide");
        mainPanel.add(levelScreen(), "Level");
        mainPanel.add(quizScreen(), "Quiz");
        mainPanel.add(endingScreen(), "End");

        add(mainPanel);
        cardLayout.show(mainPanel, "Opening");
    }

    private void createQuestions() {
        easyQuestions[0] = new Question(
                "Which Mosque is this?",
                "easy_q1.png",
                new String[]{"Wazir Khan Mosque", "Faisal Mosque", "Badshahi Mosque", "Mahabat Khan Mosque"},
                1
        );
        easyQuestions[1] = new Question(
                "What is the name of this building?",
                "easy_q2.jpeg",
                new String[]{"Multan Clock Tower", "Sialkot Clock Tower", "Navalrai Clock Tower ", "Faisalabad Clock Tower"},
                1
        );
        easyQuestions[2] = new Question(
                "What is name of this lake?",
                "easy_q3.png",
                new String[]{"Lulusar", "Anso Lake", "Mahodand", "Saiful Maluk"},
                1
        );
        easyQuestions[3] = new Question(
                "Which dish is this?",
                "easy_q4.png",
                new String[]{"Biryani", "Kofta", "Raita", "Nihari"},
                0
        );
        easyQuestions[4] = new Question(
                "Which Fort is this?",
                "easy_q5.png",
                new String[]{"Derawar Fort", "Lahore Fort", "Baltit Fort", "Rohtas Fort"},
                2
        );
        easyQuestions[5] = new Question(
                "Which dish is this?",
                "easy_q6.png",
                new String[]{"Mutton Nihari", "Biryani", "Korma", "Kofta"},
                0
        );
        easyQuestions[6] = new Question(
                "Which Mountain is this ?",
                "easy_q7.png",
                new String[]{"Karakoram ", "Hindu Kush", "Himalaya", "K2"},
                3
        );
        easyQuestions[7] = new Question(
                "Which Valley of Pakistan is this?",
                "easy_q8.png",
                new String[]{"Hunza Valley", "Swat Valley", "Neelum Valley", "Kaghan Valley"},
                0
        );
        easyQuestions[8] = new Question(
                "Which fruit is Pakistan's Most Famous?",
                "easy_q9.png",
                new String[]{"Guava", "Mangoes", "Kinnow", "Oranges"},
                1
        );
        easyQuestions[9] = new Question(
                "Which beach is this?",
                "easy_q10.png",
                new String[]{"Kund Malir", "Clifton Beach", " Ormara Beach", "Astola Island"},
                1
        );
        hardQuestions[0] = new Question(
                "Area separate from Tajikistan?",
                "hard_q1.png",
                new String[]{"Wakhan Corridor", "Gilgit-Baltistan", "Hindu Kush Mountain Range", "Pamir Knot"},
                0
        );
        hardQuestions[1] = new Question(
                "Total area of Pakistan?",
                "hard_q2.png",
                new String[]{"796,096 sq km", "796,098 sq km", "796,097 sq km", "796,091 sq km"},
                0
        );
        hardQuestions[2] = new Question(
                "boundary agreement signed in? ",
                "hard_q3.png",
                new String[]{"1960", "1961", "1963", "1962"},
                2
        );
        hardQuestions[3] = new Question(
                "Highest peak of Sulaiman Range?",
                "hard_q4.png",
                new String[]{"Nanga Parbat", "Takht-i-Sulaiman", "K2", "Tirich Mir"},
                1
        );
        hardQuestions[4] = new Question(
                "Oldest barrage in Pakistan?",
                "hard_q5.png",
                new String[]{"Warsak Dam", "Sukkur Barrage", "Tarbela Dam", "Mangla Dam"},
                1
        );
        hardQuestions[5] = new Question(
                "(Runn of Kutch) between Pakistan and India signed?",
                "hard_q6.png",
                new String[]{"1966", "1968", "1967", "1969"},
                3
        );
        hardQuestions[6] = new Question(
                "Range part of the Western Mountains??",
                "hard_q7.png",
                new String[]{"Karakoram", "Himalayas", "Sulaiman Range", "Hindu Kush"},
                2
        );
        hardQuestions[7] = new Question(
                "total length of coastline of Pakistan?",
                "hard_q8.png",
                new String[]{"700", "1046", "1050", "900"},
                1
        );
        hardQuestions[8] = new Question(
                "The 'smallest' river in Pakistan?",
                "hard_q9.png",
                new String[]{"Indus", "Ravi", "Jhelum", "Chenab"},
                1
        );
        hardQuestions[9] = new Question(
                "Total number of physical divisions of Pakistan?",
                "hard_q10.png",
                new String[]{"4", "5", "6", "7"},
                2
        );
    }

    private JPanel openingScreen() {
        JPanel p = new JPanel(null) {
            private int animTick = 0;
            {
                new Timer(50, e -> {
                    animTick++;
                    repaint();
                }).start();
            }
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Sunset sky gradient
                GradientPaint skyGp = new GradientPaint(0, 0, new Color(255, 165, 0), 0, getHeight(), new Color(255, 69, 0));
                g2d.setPaint(skyGp);
                g2d.fillRect(0, 0, getWidth(), getHeight());

                // Mountains
                drawMountains(g2d, getHeight() * 2 / 3, new Color(139, 69, 19), new Color(160, 82, 45));

                // Fields
                GradientPaint fieldsGp = new GradientPaint(0, getHeight() * 2 / 3, new Color(34, 139, 34), 0, getHeight(), new Color(0, 100, 0));
                g2d.setPaint(fieldsGp);
                g2d.fillRect(0, getHeight() * 2 / 3, getWidth(), getHeight() / 3);

                // Dunes
                drawDunes(g2d, getHeight() * 3 / 4, new Color(244, 164, 96), new Color(210, 180, 140));

                // Light rays
                drawLightRays(g2d, getWidth() / 2, getHeight() / 4, animTick);

                // Truck-art floral patterns
                g2d.setColor(new Color(255, 215, 0, 100));
                drawFloralPattern(g2d, 50, 50, 100);

                // Mughal arch for title
                drawMughalArch(g2d, 200, 100, 500, 150);

                g2d.dispose();
            }
        };

        JLabel title = new JLabel("Exploring Geography", SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                String text = getText();
                Font font = new Font("Serif", Font.BOLD, 48);
                g2d.setFont(font);
                FontMetrics fm = g2d.getFontMetrics();
                int tx = (getWidth() - fm.stringWidth(text)) / 2;
                int ty = fm.getAscent();
                // Glow
                g2d.setColor(new Color(255, 215, 0, 128));
                for (int dx = -2; dx <= 2; dx++) {
                    for (int dy = -2; dy <= 2; dy++) {
                        if (dx == 0 && dy == 0) continue;
                        g2d.drawString(text, tx + dx, ty + dy);
                    }
                }
                // Main text
                g2d.setColor(new Color(139, 0, 0));
                g2d.drawString(text, tx, ty);
            }
        };
        title.setBounds(0, 170, 900, 80);
        title.setOpaque(false);
        p.add(title);

        RoundedButton start = new RoundedButton("Start Quiz");
        start.setBounds(325, 280, 250, 60);
        start.addActionListener(e -> cardLayout.show(mainPanel, "Guide"));
        p.add(start);

        return p;
    }

    private JPanel guidanceScreen() {
        JPanel p = basePanel();
        JLabel guide = new JLabel("<html><center>"
                + "You will see an image with a question.<br>"
                + "Choose one correct option from four choices.<br>"
                + "Green = Correct | Red = Wrong<br>"
                + "Answer all correctly to score high!"
                + "</center></html>", SwingConstants.CENTER);
        guide.setFont(new Font("Arial", Font.PLAIN, 18));
        guide.setBounds(200, 150, 500, 150);
        p.add(guide);
        RoundedButton next = new RoundedButton("Continue");
        next.setBounds(325, 320, 250, 60);
        next.addActionListener(e -> cardLayout.show(mainPanel, "Level"));
        p.add(next);
        return p;
    }

    private JPanel levelScreen() {
        JPanel p = basePanel();
        JLabel level = new JLabel("Select Difficulty Level", SwingConstants.CENTER);
        level.setFont(new Font("Arial", Font.BOLD, 24));
        level.setBounds(250, 150, 400, 40);
        p.add(level);
        RoundedButton easy = new RoundedButton("Easy Level");
        easy.setBounds(325, 240, 250, 60);
        easy.addActionListener(e -> startLevel(true));
        p.add(easy);
        RoundedButton hard = new RoundedButton("Hard Level");
        hard.setBounds(325, 320, 250, 60);
        hard.addActionListener(e -> startLevel(false));
        p.add(hard);
        return p;
    }

    private JPanel quizScreen() {
        JPanel p = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Daytime sky gradient
                GradientPaint skyGp = new GradientPaint(0, 0, new Color(135, 206, 235), 0, getHeight(), new Color(0, 191, 255));
                g2d.setPaint(skyGp);
                g2d.fillRect(0, 0, getWidth(), getHeight());

                // Mountain pass
                drawMountains(g2d, getHeight() / 2, new Color(34, 139, 34), new Color(0, 100, 0));

                // Turquoise lake
                GradientPaint lakeGp = new GradientPaint(0, getHeight() / 2, new Color(64, 224, 208), 0, getHeight(), new Color(0, 128, 128));
                g2d.setPaint(lakeGp);
                g2d.fillOval(100, getHeight() / 2 + 50, 700, 200);

                // Desert horizon
                drawDunes(g2d, getHeight() - 100, new Color(210, 180, 140), new Color(139, 69, 19));

                // Mughal jharokha frame for question
                AlphaComposite ac = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.8f);
                g2d.setComposite(ac);
                drawMughalFrame(g2d, 50, 10, 800, 550);
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));

                g2d.dispose();
            }
        };

        questionLabel = new JLabel("", SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(139, 0, 0, 200));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
            }
        };
        questionLabel.setFont(new Font("Serif", Font.BOLD, 18));
        questionLabel.setForeground(Color.WHITE);
        questionLabel.setBounds(300, 20, 300, 30);
        p.add(questionLabel);

        progressBar = new JProgressBar(0, 10);
        progressBar.setStringPainted(true);
        progressBar.setBounds(300, 55, 300, 20);
        progressBar.setUI(new CustomProgressBarUI());
        p.add(progressBar);

        int y = 150;
        String[] motifs = {"Mountain", "Desert", "River", "Field"};
        for (int i = 0; i < 4; i++) {
            final int idx = i;
            optionButtons[i] = new RoundedButton("") {
                private final String motif = motifs[idx];
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g;
                    // Add motif accent
                    g2d.setColor(new Color(255, 215, 0, 150));
                    drawMotif(g2d, 10, 10, 30, motif);
                }
            };
            optionButtons[i].setBounds(100, y, 300, 50);
            int index = i;
            optionButtons[i].addActionListener(e -> selectOption(index));
            p.add(optionButtons[i]);
            y += 70;
        }

        nextButton = new RoundedButton("Next Question");
        nextButton.setBounds(100, y + 10, 300, 50);
        nextButton.setEnabled(false);
        nextButton.addActionListener(e -> submitAnswer());
        p.add(nextButton);

        imageLabel = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int w = getWidth();
                int h = getHeight();
                int arc = 30;
                g2d.setClip(new RoundRectangle2D.Float(0, 0, w, h, arc, arc));
                super.paintComponent(g2d);
                // Add decorative border
                g2d.setColor(new Color(255, 215, 0));
                g2d.setStroke(new BasicStroke(5));
                g2d.draw(new RoundRectangle2D.Float(2.5f, 2.5f, w - 5, h - 5, arc - 5, arc - 5));
                g2d.dispose();
            }
        };
        imageLabel.setBounds(450, 120, 350, 400);
        imageLabel.setOpaque(false);
        p.add(imageLabel);

        RoundedButton restartBtn = new RoundedButton("Restart");
        restartBtn.setBounds(100, 520, 100, 30);
        restartBtn.addActionListener(e -> {
            scoreEasy = 0;
            scoreHard = 0;
            cardLayout.show(mainPanel, "Opening");
        });
        p.add(restartBtn);

        RoundedButton exitBtn = new RoundedButton("Exit");
        exitBtn.setBounds(300, 520, 100, 30);
        exitBtn.addActionListener(e -> System.exit(0));
        p.add(exitBtn);

        // Score badge
        JLabel scoreLabel = new JLabel("0", SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int w = getWidth();
                int h = getHeight();
                GradientPaint gp = new GradientPaint(0, 0, new Color(255, 215, 0), 0, h, new Color(218, 165, 32));
                g2d.setPaint(gp);
                g2d.fillOval(0, 0, w, h);
                g2d.setColor(new Color(139, 0, 0));
                g2d.setStroke(new BasicStroke(3));
                g2d.drawOval(1, 1, w - 2, h - 2);
                // Star-crescent motif
                drawStarCrescent(g2d, w / 2, h / 2, w / 3);
                super.paintComponent(g);
            }
        };
        scoreLabel.setFont(new Font("Serif", Font.BOLD, 30));
        scoreLabel.setForeground(new Color(139, 0, 0));
        scoreLabel.setBounds(780, 20, 100, 100);
        p.add(scoreLabel);

        new Timer(500, e -> {
            int score = isEasyLevel ? scoreEasy : scoreHard;
            scoreLabel.setText(String.valueOf(score));
        }).start();

        return p;
    }

    private JPanel endingScreen() {
        JPanel p = new JPanel(null) {
            private List<Particle> particles = new ArrayList<>();
            {
                Random rand = new Random();
                for (int i = 0; i < 50; i++) {
                    Particle part = new Particle();
                    part.x = rand.nextInt(900);
                    part.y = rand.nextInt(600);
                    part.c = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
                    part.vy = 1 + rand.nextInt(3);
                    particles.add(part);
                }
                new Timer(30, e -> {
                    for (Particle part : particles) {
                        part.y += part.vy;
                        if (part.y > 600) {
                            part.y = -10;
                            part.x = rand.nextInt(900);
                        }
                    }
                    repaint();
                }).start();
            }
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Twilight gradient
                GradientPaint twilightGp = new GradientPaint(0, 0, new Color(75, 0, 130), 0, getHeight(), new Color(25, 25, 112));
                g2d.setPaint(twilightGp);
                g2d.fillRect(0, 0, getWidth(), getHeight());

                // Landscape silhouette
                drawMountains(g2d, getHeight() / 2, Color.BLACK, new Color(0, 0, 0, 150));

                // Victory panel
                drawMughalGateway(g2d, 200, 150, 500, 300);

                // Confetti particles
                for (Particle part : particles) {
                    g2d.setColor(part.c);
                    g2d.fillOval(part.x, part.y, 10, 10);
                }

                g2d.dispose();
            }
        };

        JLabel result = new JLabel("", SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                // Glow effect
                g2d.setColor(new Color(255, 215, 0, 128));
                String text = getText().replaceAll("<[^>]*>", ""); // simplify for metrics
                Font font = getFont();
                g2d.setFont(font);
                FontMetrics fm = g2d.getFontMetrics();
                int tx = (getWidth() - fm.stringWidth(text)) / 2;
                int ty = fm.getAscent();
                for (int dx = -2; dx <= 2; dx++) {
                    for (int dy = -2; dy <= 2; dy++) {
                        if (dx == 0 && dy == 0) continue;
                        g2d.drawString(text, tx + dx, ty + dy);
                    }
                }
                g2d.setColor(Color.WHITE);
                super.paintComponent(g);
            }
        };
        result.setFont(new Font("Serif", Font.BOLD, 22));
        result.setForeground(new Color(255, 215, 0));
        result.setBounds(200, 180, 500, 100);
        result.setName("resultLabel");
        p.add(result);

        RoundedButton continueBtn = new RoundedButton("Continue");
        continueBtn.setBounds(325, 260, 250, 60);
        continueBtn.setName("continueBtn");
        p.add(continueBtn);

        RoundedButton exit = new RoundedButton("Exit");
        exit.setBounds(325, 340, 250, 60);
        exit.addActionListener(e -> System.exit(0));
        p.add(exit);

        return p;
    }

    private void startLevel(boolean easy) {
        isEasyLevel = easy;
        currentQuestion = 0;
        loadQuestion();
        cardLayout.show(mainPanel, "Quiz");
    }

    private void loadQuestion() {
        selectedIndex = -1;
        nextButton.setEnabled(false);
        progressBar.setValue(currentQuestion);
        Question q = isEasyLevel ? easyQuestions[currentQuestion] : hardQuestions[currentQuestion];
        questionLabel.setText(q.questionText);
        List<Integer> indices = new ArrayList<>(Arrays.asList(0, 1, 2, 3));
        Collections.shuffle(indices);
        for (int i = 0; i < 4; i++) {
            int idx = indices.get(i);
            optionButtons[i].setText((char)('A'+i) + ". " + q.options[idx]);
            optionButtons[i].putClientProperty("correct", idx == q.correctIndex);
            optionButtons[i].resetColor();
        }
        ImageIcon icon = new ImageIcon(q.imageFile);
        Image img = icon.getImage().getScaledInstance(350, 400, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(img));
    }

    private void selectOption(int index) {
        selectedIndex = index;
        nextButton.setEnabled(true);
        for (RoundedButton b : optionButtons)
            b.resetColor();
        optionButtons[index].setBackgroundColor(new Color(200, 230, 255));
    }

    private void submitAnswer() {
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select an option");
            return;
        }
        boolean isCorrect = (boolean) optionButtons[selectedIndex].getClientProperty("correct");
        if (isCorrect) {
            optionButtons[selectedIndex].setBackgroundColor(new Color(204, 255, 204));
            if (isEasyLevel) scoreEasy++;
            else scoreHard++;
        } else {
            optionButtons[selectedIndex].setBackgroundColor(new Color(255, 160, 160));
            for (RoundedButton b : optionButtons) {
                if ((boolean) b.getClientProperty("correct"))
                    b.setBackgroundColor(new Color(204, 255, 204));
            }
        }
        nextButton.setEnabled(false);
       javax.swing.Timer timer = new javax.swing.Timer(1000, e -> {
    currentQuestion++;
    if (currentQuestion == 10) {
        showQuizEnd();
    } else {
        loadQuestion();
    }
});
timer.setRepeats(false);
timer.start();}
    private void showQuizEnd() {
        JPanel endPanel = (JPanel) mainPanel.getComponent(4);
        JLabel resultLabel = (JLabel) endPanel.getComponent(0);
        RoundedButton continueBtn = (RoundedButton) endPanel.getComponent(1);
        ActionListener[] listeners = continueBtn.getActionListeners();
        for (ActionListener l : listeners) {
            continueBtn.removeActionListener(l);
        }
        if (isEasyLevel) {
            resultLabel.setText("Easy Level Completed! Score: " + scoreEasy + "/10");
            continueBtn.setText("Continue to Hard Level");
            continueBtn.addActionListener(e -> startLevel(false));
        } else {
            int total = scoreEasy + scoreHard;
            resultLabel.setText("<html><center>Hard Level Completed! Score: " + scoreHard + "/10<br>Overall Score: " + total + "/20</center></html>");
            continueBtn.setText("Restart Quiz");
            continueBtn.addActionListener(e -> {
                scoreEasy = 0;
                scoreHard = 0;
                cardLayout.show(mainPanel, "Opening");
            });
        }
        cardLayout.show(mainPanel, "End");
    }

    private JPanel basePanel() {
        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(209, 224, 205));
        return panel;
    }

    class RoundedButton extends JButton {
        private Color color = Color.WHITE;

        public RoundedButton(String text) {
            super(text);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFont(new Font("Serif", Font.PLAIN, 16));
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    if (color == Color.WHITE) {
                        setBackgroundColor(new Color(240, 240, 240));
                    }
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    if (color.equals(new Color(240, 240, 240))) {
                        resetColor();
                    }
                }
            });
        }

        public void setBackgroundColor(Color c) {
            color = c;
            repaint();
        }

        public void resetColor() {
            color = Color.WHITE;
            repaint();
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Paint paint;
            if (color.equals(Color.WHITE) || color.equals(new Color(240, 240, 240))) {
                paint = new GradientPaint(0, 0, new Color(0, 201, 87), 0, getHeight(), new Color(0, 128, 0));
            } else if (color.equals(new Color(200, 230, 255))) {
                paint = new GradientPaint(0, 0, new Color(255, 215, 0), 0, getHeight(), new Color(218, 165, 32));
            } else if (color.equals(new Color(204, 255, 204))) {
                paint = new GradientPaint(0, 0, new Color(204, 255, 204), 0, getHeight(), new Color(0, 100, 0));
            } else if (color.equals(new Color(255, 160, 160))) {
                paint = new GradientPaint(0, 0, new Color(255, 160, 160), 0, getHeight(), new Color(139, 0, 0));
            } else {
                paint = color;
            }
            g2.setPaint(paint);
            RoundRectangle2D round = new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 30, 30);
            g2.fill(round);

            // Decorative border
            g2.setColor(new Color(255, 215, 0));
            g2.setStroke(new BasicStroke(2));
            g2.draw(new RoundRectangle2D.Double(2, 2, getWidth() - 4, getHeight() - 4, 28, 28));

            // Floral corners
            drawFloral(g2, 10, 10, 20, new Color(255, 69, 0));
            drawFloral(g2, getWidth() - 30, 10, 20, new Color(255, 69, 0));
            drawFloral(g2, 10, getHeight() - 30, 20, new Color(255, 69, 0));
            drawFloral(g2, getWidth() - 30, getHeight() - 30, 20, new Color(255, 69, 0));

            super.paintComponent(g);
        }
    }

    class CustomProgressBarUI extends javax.swing.plaf.basic.BasicProgressBarUI {
        @Override
        protected void paintDeterminate(Graphics g, JComponent c) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Insets insets = progressBar.getInsets();
            int barW = progressBar.getWidth() - (insets.right + insets.left);
            int barH = progressBar.getHeight() - (insets.top + insets.bottom);

            double percent = progressBar.getPercentComplete();
            int filledW = (int) (barW * percent);

            // Background
            g2d.setColor(new Color(200, 200, 200));
            g2d.fillRoundRect(insets.left, insets.top, barW, barH, 10, 10);

            // Filled ribbon
            GradientPaint gp = new GradientPaint(0, 0, new Color(255, 215, 0), 0, barH, new Color(218, 165, 32));
            g2d.setPaint(gp);
            Path2D path = new Path2D.Double();
            double waveAmp = 2;
            path.moveTo(insets.left, insets.top);
            for (int x = insets.left; x < insets.left + filledW; x += 4) {
                double y = insets.top + waveAmp * Math.sin((x - insets.left) / 10.0);
                path.lineTo(x, y);
            }
            path.lineTo(insets.left + filledW, insets.top + barH);
            for (int x = insets.left + filledW; x >= insets.left; x -= 4) {
                double y = insets.top + barH - waveAmp * Math.sin((x - insets.left) / 10.0);
                path.lineTo(x, y);
            }
            path.closePath();
            g2d.fill(path);

            // Border
            g2d.setColor(new Color(139, 0, 0));
            g2d.setStroke(new BasicStroke(1));
            g2d.drawRoundRect(insets.left, insets.top, barW, barH, 10, 10);

            // Progress icons (stars)
            g2d.setStroke(new BasicStroke(2));
            for (int i = 1; i < 10; i++) {
                int px = insets.left + i * barW / 10;
                Color starColor = (i <= progressBar.getValue()) ? new Color(255, 215, 0) : new Color(150, 150, 150);
                g2d.setColor(starColor);
                drawStar(g2d, px, insets.top - 10, 8);
            }

            // String
            if (progressBar.isStringPainted()) {
                String str = progressBar.getString();
                g2d.setColor(Color.BLACK);
                g2d.setFont(progressBar.getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int strW = fm.stringWidth(str);
                int strH = fm.getAscent();
                g2d.drawString(str, insets.left + (barW - strW) / 2, insets.top + (barH + strH) / 2 - 2);
            }
        }
    }

    private void drawMountains(Graphics2D g2d, int baseY, Color topColor, Color baseColor) {
        GradientPaint gp = new GradientPaint(0, baseY - 200, topColor, 0, baseY, baseColor);
        g2d.setPaint(gp);
        Polygon poly = new Polygon();
        poly.addPoint(0, baseY);
        poly.addPoint(100, baseY - 150);
        poly.addPoint(200, baseY - 100);
        poly.addPoint(300, baseY - 250);
        poly.addPoint(500, baseY - 180);
        poly.addPoint(700, baseY - 220);
        poly.addPoint(800, baseY - 120);
        poly.addPoint(900, baseY);
        poly.addPoint(900, baseY);
        poly.addPoint(0, baseY);
        g2d.fill(poly);

        // Snow caps
        g2d.setColor(Color.WHITE);
        Polygon snow = new Polygon();
        snow.addPoint(100, baseY - 150);
        snow.addPoint(120, baseY - 170);
        snow.addPoint(140, baseY - 150);
        g2d.fill(snow);
        // Add more snow polys
    }

    private void drawDunes(Graphics2D g2d, int baseY, Color topColor, Color baseColor) {
        GradientPaint gp = new GradientPaint(0, baseY - 50, topColor, 0, baseY, baseColor);
        g2d.setPaint(gp);
        Path2D path = new Path2D.Double();
        path.moveTo(0, baseY);
        path.quadTo(200, baseY - 50, 400, baseY);
        path.quadTo(600, baseY - 70, 800, baseY);
        path.lineTo(900, baseY);
        path.lineTo(900, 600);
        path.lineTo(0, 600);
        path.closePath();
        g2d.fill(path);
    }

    private void drawLightRays(Graphics2D g2d, int sunX, int sunY, int tick) {
        g2d.setColor(new Color(255, 255, 200, 50 + (int)(20 * Math.sin(tick / 20.0))));
        g2d.setStroke(new BasicStroke(40f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        for (int i = 0; i < 8; i++) {
            double angle = i * (Math.PI / 4) + (tick / 100.0);
            int endX = sunX + (int)(800 * Math.cos(angle));
            int endY = sunY + (int)(800 * Math.sin(angle));
            g2d.drawLine(sunX, sunY, endX, endY);
        }
    }

    private void drawFloral(Graphics2D g2d, int x, int y, int size, Color c) {
        g2d.setColor(c);
        // Center
        g2d.fillOval(x + size / 2 - size / 8, y + size / 2 - size / 8, size / 4, size / 4);
        // Petals
        for (int i = 0; i < 6; i++) {
            double ang = i * 60 * Math.PI / 180;
            int px = (int) (x + size / 2 + Math.cos(ang) * size / 3);
            int py = (int) (y + size / 2 + Math.sin(ang) * size / 3);
            g2d.fillOval(px - size / 6, py - size / 6, size / 3, size / 3);
        }
    }

    private void drawFloralPattern(Graphics2D g2d, int startX, int startY, int spacing) {
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                drawFloral(g2d, startX + col * spacing, startY + row * spacing, 30, new Color(255, 69, 0, 50));
            }
        }
    }

    private void drawMughalArch(Graphics2D g2d, int x, int y, int w, int h) {
        g2d.setColor(new Color(139, 0, 0));
        // Columns
        g2d.fillRect(x, y + h / 2, w / 5, h / 2);
        g2d.fillRect(x + w - w / 5, y + h / 2, w / 5, h / 2);
        // Arch
        g2d.fill(new Arc2D.Double(x, y, w, h, 0, 180, Arc2D.OPEN));
        // Inlays
        g2d.setColor(Color.WHITE);
        for (int i = 0; i < 5; i++) {
            g2d.fillRect(x + i * w / 5 + 10, y + h / 2 + 10, 10, 10);
        }
    }

    private void drawMughalFrame(Graphics2D g2d, int x, int y, int w, int h) {
        g2d.setColor(new Color(139, 0, 0, 150));
        g2d.fillRoundRect(x, y, w, h, 20, 20);
        g2d.setColor(new Color(255, 215, 0));
        g2d.setStroke(new BasicStroke(5));
        g2d.drawRoundRect(x + 5, y + 5, w - 10, h - 10, 15, 15);
        // Corner accents
        drawFloral(g2d, x + 10, y + 10, 40, Color.WHITE);
        drawFloral(g2d, x + w - 50, y + 10, 40, Color.WHITE);
        drawFloral(g2d, x + 10, y + h - 50, 40, Color.WHITE);
        drawFloral(g2d, x + w - 50, y + h - 50, 40, Color.WHITE);
    }

    private void drawMotif(Graphics2D g2d, int x, int y, int size, String type) {
        g2d.setColor(new Color(255, 215, 0));
        switch (type) {
            case "Mountain":
                Polygon mtn = new Polygon();
                mtn.addPoint(x, y + size);
                mtn.addPoint(x + size / 2, y);
                mtn.addPoint(x + size, y + size);
                g2d.fill(mtn);
                break;
            case "Desert":
                Path2D dune = new Path2D.Double();
                dune.moveTo(x, y + size / 2);
                dune.quadTo(x + size / 2, y, x + size, y + size / 2);
                dune.quadTo(x + size / 2, y + size, x, y + size / 2);
                g2d.fill(dune);
                break;
            case "River":
                g2d.setStroke(new BasicStroke(3));
                g2d.draw(new QuadCurve2D.Double(x, y, x + size / 2, y + size, x + size, y));
                break;
            case "Field":
                g2d.fillRect(x, y, size, size);
                break;
        }
    }

    private void drawStarCrescent(Graphics2D g2d, int cx, int cy, int size) {
        // Crescent
        g2d.setColor(new Color(0, 128, 0));
        Area crescent = new Area(new Ellipse2D.Double(cx - size / 2, cy - size / 2, size, size));
        crescent.subtract(new Area(new Ellipse2D.Double(cx - size / 2 + size / 5, cy - size / 2, size, size)));
        g2d.fill(crescent);

        // Star
        g2d.setColor(new Color(255, 215, 0));
        drawStar(g2d, cx + size / 4, cy, size / 4);
    }

    private void drawStar(Graphics2D g2d, int cx, int cy, int size) {
        Polygon star = new Polygon();
        for (int i = 0; i < 10; i++) {
            double r = (i % 2 == 0) ? size : size / 2;
            double a = i * Math.PI / 5 - Math.PI / 2;
            star.addPoint(cx + (int) (r * Math.cos(a)), cy + (int) (r * Math.sin(a)));
        }
        g2d.fill(star);
    }

    private void drawMughalGateway(Graphics2D g2d, int x, int y, int w, int h) {
        g2d.setColor(new Color(139, 0, 0));
        g2d.fillRect(x + w / 4, y + h / 2, w / 2, h / 2);
        g2d.fill(new Arc2D.Double(x, y, w, h, 0, 180, Arc2D.CHORD));
        g2d.setColor(new Color(255, 215, 0));
        g2d.setStroke(new BasicStroke(5));
        g2d.draw(new Arc2D.Double(x + 5, y + 5, w - 10, h - 10, 0, 180, Arc2D.OPEN));
    }

    class Particle {
        int x, y, vy;
        Color c;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ExploringGeography().setVisible(true));
    }
}