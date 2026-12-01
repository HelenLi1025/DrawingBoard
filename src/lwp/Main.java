package lwp;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URL;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createGUI();
            }
        });

//        FrmMain frmMain = new FrmMain();
//        frmMain.setVisible(true);//设置面板可见
    }

    private static void createGUI() {
        FrmMain frmMain = new FrmMain();
        frmMain.setVisible(true);//设置面板可见
    }
}

class FrmMain extends JFrame{
    JMenuBar menuBar;//菜单栏
    JToolBar toolBar;//工具栏
    JButton[] buttons;//工具栏按钮
    JButton colorButton;//颜色按钮
    JPanel toolPanel;//侧边工具栏
    JToolBar toolSet;//侧边工具栏设置
    JCheckBox fillCheckBox;//工具栏填充复选框
    JSlider slider;//工具栏粗细滑动条
    JLabel statusBar;//状态栏
    DrawPanel drawPanel;//绘制面板
    JTextField jTextField;//输入框面板

    String type="line";//默认绘制类型
    Color color=Color.black;//默认颜色
    float strokeWidth=1.0f;//默认粗细
    float eraseStrockWidth=10.0f;//橡皮擦默认粗细
    float imageStrockWidth=10.0f;//照片默认粗细
    boolean fill=false;//默认填充状态
    Font font=new Font("宋体",Font.PLAIN,20);//输入字体格式
    int size;//字体大小
    Point start=new Point(0,0);//默认起始位置
    Point end=new Point(0,0);//默认终止位置
    Graph graph;//当前图形
    ArrayList<Graph> graphArrayList=new ArrayList<>();//绘制图形集合
    BufferedImage image;//粘贴画
    int current;//当前索引

    String[] buttonStrings={"draw","2D","3D","word","image","eraser"};//工具栏按钮图标文件名
    String[] tipStrings={"绘制","2D图形","3D图形","文字","粘贴板","橡皮擦"};//工具栏按钮图标提示文字

    //设置主面板
    public FrmMain() {
        super("lwp's Panel");//面板标题
        setBounds(200,100,1000,800);//设置面板大小位置
        setVisible(true);
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        //窗口关闭监听器
        addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e) {
                int option=JOptionPane.showConfirmDialog(FrmMain.this, "确定退出系统? ", "提示 ",JOptionPane.YES_NO_OPTION);
                if(option==JOptionPane.YES_OPTION) {
                    if (e.getWindow() == FrmMain.this) {
                        System.exit(0);
                    } else {
                        return;
                    }
                }
            }
        });

        ButtonListener buttonListener=new ButtonListener();//按钮监听器

        menuBar=new JMenuBar();//菜单栏
        setJMenuBar(menuBar);//将菜单栏添加到主面板
        JMenu fileMenu=new JMenu("文件");
        JMenu editMenu=new JMenu("编辑");
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        //设置”文件“菜单按钮
        JMenuItem newItem=new JMenuItem("新建");
        JMenuItem saveItem=new JMenuItem("保存");
        JMenuItem openItem=new JMenuItem("打开");
        JMenuItem exitItem=new JMenuItem("退出");
        //设置按钮激发动作事件命令名称
        newItem.setActionCommand("new");
        saveItem.setActionCommand("save");
        openItem.setActionCommand("open");
        exitItem.setActionCommand("exit");
        //添加”文件“菜单按钮到文件
        fileMenu.add(newItem);
        fileMenu.add(saveItem);
        fileMenu.add(openItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        //设置"编辑”菜单按钮
        JMenuItem undoItem=new JMenuItem("撤销");
        JMenuItem cropItem=new JMenuItem("裁剪");
        JMenuItem clearItem=new JMenuItem("清空");
        undoItem.setActionCommand("undo");
        cropItem.setActionCommand("crop");
        clearItem.setActionCommand("clear");
        //添加"编辑”菜单按钮到编辑
        editMenu.add(undoItem);
        editMenu.add(cropItem);
        editMenu.add(clearItem);
        //设置按钮监听器
        newItem.addActionListener(buttonListener);
        saveItem.addActionListener(buttonListener);
        openItem.addActionListener(buttonListener);
        exitItem.addActionListener(buttonListener);
        undoItem.addActionListener(buttonListener);
        cropItem.addActionListener(buttonListener);
        clearItem.addActionListener(buttonListener);

        //设置工具栏
        toolBar=new JToolBar(JToolBar.HORIZONTAL);//设置工具栏位置：水平
        add(toolBar,BorderLayout.NORTH);//添加工具栏到主面板
        //设置工具栏按钮
        buttons=new JButton[tipStrings.length];
        for (int i=0;i<buttons.length;i++){
            buttons[i]=new JButton(tipStrings[i]);
            buttons[i].setActionCommand(buttonStrings[i]);
            buttons[i].addActionListener(buttonListener);
            toolBar.add(buttons[i]);//添加按钮到工具栏
        }

        toolPanel=new JPanel();//设置侧边工具栏
        add(toolPanel,BorderLayout.WEST);//添加侧边工具栏到主面板

        //设置底部状态栏
        statusBar=new JLabel();
        statusBar.setText("欢迎使用画板");
        add(statusBar,BorderLayout.SOUTH);//添加状态栏到主面板

        drawPanel=new DrawPanel();//绘制画板
        add(drawPanel,BorderLayout.CENTER);//添加画板到主面板
    }

    //滑动条
    public void slider(){
        //设置粗细滑动条
        slider=new JSlider(0,20,1);//设置最小值，最大值和默认值
        slider.setMajorTickSpacing(5);//设置主刻度相距间隔
        slider.setMinorTickSpacing(1);//设置次刻度相距间距
        slider.setPaintTicks(true);//绘制主刻度
        slider.setPaintLabels(true);//绘制标签
        slider.setSnapToTicks(true);//设置滑动条值解析为最靠近主刻度的值
        slider.setSize(200,30);
        //设置监听器
        slider.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                strokeWidth=slider.getValue();
                eraseStrockWidth=slider.getValue();
                imageStrockWidth=slider.getValue();
            }
        });
        //添加粗细滑动条到工具栏
        toolSet.add(new JLabel("粗细"));
        toolSet.add(slider);
    }
    //颜色选择按钮
    public void color(){
        colorButton=new JButton("选择颜色");
        colorButton.setActionCommand("color");
        colorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Color setectedColor=JColorChooser.showDialog(FrmMain.this,"选择颜色",color);
                if(setectedColor!=null){
                    color=setectedColor;
                }
            }
        });
        toolSet.add(colorButton);
    }
    //复选框
    public void fillCheck(){
        //设置填充复选框
        fill=false;
        fillCheckBox=new JCheckBox("填充");
        //设置监听器
        fillCheckBox.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                fill=fillCheckBox.isSelected();
            }
        });
        toolSet.add(fillCheckBox);//添加填充复选框到工具栏
    }

    //设置画板类
    class DrawPanel extends JPanel{
        public DrawPanel() {
            setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
            setBackground(Color.WHITE);//设置背景颜色

            addMouseListener(new MouseA());//设置鼠标点击监听器
            addMouseMotionListener(new MouseB());//设置鼠标移动监听器
        }

        @Override
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            for (Graph graph:graphArrayList){
                graph.draw((Graphics2D) g);
            }
        }
    }

    //设置鼠标点击监听器
    class MouseA extends MouseAdapter{
        //鼠标按压
        @Override
        public void mousePressed(MouseEvent e){
            statusBar.setText("鼠标按下["+e.getX()+","+e.getY()+"]");//底部状态栏文字

            start=e.getPoint();
            end=e.getPoint();

            createNewGraph();
        }

        //鼠标释放
        @Override
        public void mouseReleased(MouseEvent e){
            statusBar.setText("鼠标释放["+e.getX()+","+e.getY()+"]");

            graph.end=e.getPoint();

            if(type.equals("spray")){
                graph.addPoint();
            }

            drawPanel.repaint();
        }

        @Override
        public void mouseExited(MouseEvent e) {
            statusBar.setText("欢迎使用面板");
        }
    }

    //设置鼠标移动监听器
    class MouseB implements MouseMotionListener{
        //鼠标拖动
        @Override
        public void mouseDragged(MouseEvent e) {
            statusBar.setText("鼠标拖动["+e.getX()+","+e.getY()+"]");

            graph.end=e.getPoint();

            //画笔绘制记录绘制线条的点
            if(type.equals("pencil")||type.equals("eraser")||type.equals("spray")){
                graph.addPoint();
            }

            drawPanel.repaint();
        }

        //鼠标移动
        @Override
        public void mouseMoved(MouseEvent e) {
            statusBar.setText("鼠标移动["+e.getX()+","+e.getY()+"]");
        }
    }

    //按钮监听器
    class ButtonListener implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            String comStr=e.getActionCommand();
            switch (comStr){
                case "new":{
                    graphArrayList.clear();//清空画板
                    drawPanel.repaint();//重新创建画板
                    break;
                }
                case "save": {
                    saveFile();//存储文件
                    break;
                }
                case "open":{
                    loadFile();//读取文件
                    break;
                }
                case "exit": {
                    System.exit(0);//退出系统
                    break;
                }
                case "undo": {
                    if(graphArrayList.size()==0){
                        System.out.println("画板空白，无操作");
                    }else {
                        graphArrayList.remove(graphArrayList.size()-1);//清空上一步
                        drawPanel.repaint();
                    }
                    break;
                }
                case "crop":{
                    toolPanel.removeAll();
                    toolPanel.updateUI();

                    toolSet=new JToolBar(JToolBar.VERTICAL);
                    toolPanel.add(toolSet);

                    String[] drawButtonsSrings={"rect-crop","oval-crop"};
                    String[] drawTipStrings={"矩形裁剪","椭圆裁剪"};
                    JButton[] drawButtons=new JButton[drawTipStrings.length];//设置工具栏按钮
                    for (int i=0;i<drawButtons.length;i++){
                        drawButtons[i]=new JButton(drawTipStrings[i]);
                        drawButtons[i].setActionCommand(drawButtonsSrings[i]);
                        drawButtons[i].addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                String str=e.getActionCommand();
                                switch (str){
                                    case "rect-crop":
                                        type=str;
                                        break;
                                    case "oval-crop":
                                        type=str;
                                        break;
                                    default:
                                        break;
                                }
                            }
                        });//设置按钮监听器
                        toolSet.add(drawButtons[i]);
                    }
                    break;
                }
                case "clear": {
                    graphArrayList.clear();//清空画板
                    drawPanel.repaint();
                }
                case "draw": {
                    //更新侧边工具栏面板
                    toolPanel.removeAll();
                    toolPanel.updateUI();

                    toolSet=new JToolBar(JToolBar.VERTICAL);//设置侧边工具栏：竖直
                    toolPanel.add(toolSet);

                    String[] drawButtonsSrings={"line","curve","pencil","spray"};
                    String[] drawTipStrings={"绘制直线","绘制曲线","自由绘制","喷壶"};
                    JButton[] drawButtons=new JButton[drawTipStrings.length];//设置工具栏按钮
                    for (int i=0;i<drawButtons.length;i++){
                        drawButtons[i]=new JButton(drawTipStrings[i]);
                        drawButtons[i].setActionCommand(drawButtonsSrings[i]);
                        drawButtons[i].addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                String str=e.getActionCommand();
                                switch (str){
                                    case "line":
                                    case "curve":
                                    case "pencil":
                                    case "spray":
                                        type=str;
                                        break;
                                    default:
                                        break;
                                }
                            }
                        });//设置按钮监听器
                        toolSet.add(drawButtons[i]);
                    }

                    slider();

                    color();

                    break;
                }
                case "2D":{
                    toolPanel.removeAll();
                    toolPanel.updateUI();

                    toolSet=new JToolBar(JToolBar.VERTICAL);
                    toolPanel.add(toolSet);

                    String[] drawButtonsSrings={"circle","oval","rect","roundrect","triangle","parallelogram","pentagon"};
                    String[] drawTipStrings={"绘制圆","绘制椭圆","绘制矩形","绘制圆角矩形","绘制三角形","绘制平行四边形","绘制五边形"};
                    JButton[] drawButtons=new JButton[drawTipStrings.length];//设置工具栏按钮
                    for (int i=0;i<drawButtons.length;i++){
                        drawButtons[i]=new JButton(drawTipStrings[i]);
                        drawButtons[i].setActionCommand(drawButtonsSrings[i]);
                        drawButtons[i].addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                String str=e.getActionCommand();
                                switch (str){
                                    case "circle":
                                    case "oval":
                                    case "rect":
                                    case "roundrect":
                                    case "triangle":
                                    case "parallelogram":
                                    case "pentagon":
                                        type=str;
                                        break;
                                    default:
                                        break;
                                }
                            }
                        });//设置按钮监听器
                        toolSet.add(drawButtons[i]);
                    }

                    fillCheck();

                    slider();

                    color();

                    break;
                }
                case "3D":{
                    toolPanel.removeAll();
                    toolPanel.updateUI();

                    toolSet=new JToolBar(JToolBar.VERTICAL);
                    toolPanel.add(toolSet);

                    String[] drawButtonsSrings={"cuboid","cylinder","cone"};
                    String[] drawTipStrings={"绘制长方体","绘制圆柱","绘制圆锥"};
                    JButton[] drawButtons=new JButton[drawTipStrings.length];//设置工具栏按钮
                    for (int i=0;i<drawButtons.length;i++){
                        drawButtons[i]=new JButton(drawTipStrings[i]);
                        drawButtons[i].setActionCommand(drawButtonsSrings[i]);
                        drawButtons[i].addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                String str=e.getActionCommand();
                                switch (str){
                                    case "cuboid":
                                    case "cylinder":
                                    case "cone":
                                        type=str;
                                        break;
                                    default:
                                        break;
                                }
                            }
                        });//设置按钮监听器
                        toolSet.add(drawButtons[i]);
                    }

                    fillCheck();

                    slider();

                    color();

                    break;
                }
                case "word":{
                    toolPanel.removeAll();
                    toolPanel.updateUI();

                    toolSet=new JToolBar(JToolBar.VERTICAL);
                    toolPanel.add(toolSet);

                    //输入框
                    jTextField=new JTextField(10);
                    jTextField.setFont(font);//设置输入框字体类型
                    //添加输入框到工具栏
                    toolSet.add(new JLabel("输入框"));
                    toolSet.add(jTextField);

                    GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
                    String[] fonts = ge.getAvailableFontFamilyNames();
                    JComboBox<String> cbx = new JComboBox<String>(fonts);
                    cbx.setSelectedItem("宋体");
                    cbx.addItemListener(new ItemListener() {
                        @Override
                        public void itemStateChanged(ItemEvent e) {
                            if(e.getStateChange()==ItemEvent.DESELECTED){
                                current= cbx.getSelectedIndex();
                                font=new Font(fonts[current],Font.PLAIN,20);
                            }
                        }
                    });
                    toolSet.add(cbx);

                    slider=new JSlider(0,20,10);//设置最小值，最大值和默认值
                    slider.setMajorTickSpacing(5);//设置主刻度相距间隔
                    slider.setMinorTickSpacing(1);//设置次刻度相距间距
                    slider.setPaintTicks(true);//绘制主刻度
                    slider.setPaintLabels(true);//绘制标签
                    slider.setSnapToTicks(true);//设置滑动条值解析为最靠近主刻度的值
                    slider.setSize(200,30);
                    //设置监听器
                    slider.addChangeListener(new ChangeListener() {
                        @Override
                        public void stateChanged(ChangeEvent e) {
                            size=slider.getValue();
                            if(fonts[current].equals("Arial")){
                                font=new Font("宋体",Font.PLAIN,size+10);
                            }else {
                                font=new Font(fonts[current],Font.PLAIN,size+10);
                            }
                        }
                    });
                    //添加粗细滑动条到工具栏
                    toolSet.add(new JLabel("粗细"));
                    toolSet.add(slider);

                    color();


                    type=comStr;
                    break;
                }
                case "image":{
                    toolPanel.removeAll();
                    toolPanel.updateUI();

                    toolSet=new JToolBar(JToolBar.VERTICAL);
                    toolPanel.add(toolSet);

                    String[] drawButtonsSrings={"1","2","3","4","5","6","7"};
                    JButton[] drawButtons=new JButton[drawButtonsSrings.length];//设置工具栏按钮
                    for (int i=0;i<drawButtonsSrings.length;i++){
                        URL url=getClass().getResource("/images/"+drawButtonsSrings[i]+".png");
                        ImageIcon imageIcon=new ImageIcon(url);
                        drawButtons[i]=new JButton(imageIcon);
                        drawButtons[i].setActionCommand(drawButtonsSrings[i]);
                        toolSet.add(drawButtons[i]);
                        drawButtons[i].addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                String str=e.getActionCommand();
                                type=str;
                                URL url=getClass().getResource("/images/"+str+".png");
                                try {
                                    image= ImageIO.read(url);
                                } catch (IOException ex) {
                                    throw new RuntimeException(ex);
                                }
                            }
                        });//设置按钮监听器
                    }

                    slider();

                    break;
                }
                case "eraser": {
                    toolPanel.removeAll();
                    toolPanel.updateUI();

                    toolSet=new JToolBar(JToolBar.VERTICAL);
                    toolPanel.add(toolSet);

                    slider();

                    type=comStr;

                    break;
                }
                default:
                    break;
            }
        }
    }

    //创建图形对象方法
    void createNewGraph(){
        switch (type){
            case "line":
                graph=new Line(type,color,strokeWidth,fill,start,end);
                break;
            case "curve":
                graph=new Curve(type,color,strokeWidth,fill,start,end);
                break;
            case "rect":
                graph=new Rect(type,color,strokeWidth,fill,start,end);
                break;
            case "cuboid":
                graph=new Cuboid(type,color,strokeWidth,fill,start,end);
                break;
            case "circle":
                graph=new Circle(type,color,strokeWidth,fill,start,end);
                break;
            case "oval":
                graph=new Oval(type,color,strokeWidth,fill,start,end);
                break;
            case "roundrect":
                graph=new RoundRect(type,color,strokeWidth,fill,start,end);
                break;
            case "triangle":
                graph=new Triangle(type,color,strokeWidth,fill,start,end);
                break;
            case "parallelogram":
                graph=new Parallelogram(type,color,strokeWidth,fill,start,end);
                break;
            case "pentagon":
                graph=new Pentagon(type,color,strokeWidth,fill,start,end);
                break;
            case "cylinder":
                graph=new Cylinder(type,color,strokeWidth,fill,start,end);
                break;
            case "cone":
                graph=new Cone(type,color,strokeWidth,fill,start,end);
                break;
            case "pencil":
                graph=new Pencil(type,color,strokeWidth,fill,start,end);
                break;
            case "spray":
                graph=new Spray(type,color,strokeWidth,fill,start,end);
                break;
            case "word":
                String string=jTextField.getText();
                graph=new Word(type,color,strokeWidth,start,end,string,font);
                break;
            case "eraser":
                graph=new Eraser(type,color,eraseStrockWidth,fill,start,end);
                break;
            case "1":
            case "2":
            case "3":
            case "4":
            case "5":
            case "6":
            case "7":
                graph=new Image(type,imageStrockWidth,start,end,image);
                break;
            case "rect-crop":
            case "oval-crop":
                graph=new Crop(type,color,eraseStrockWidth,fill,start,end);
                break;
            default:
                break;
        }

        graphArrayList.add(graph);//将绘制的图形对象添加到图形对象集合
    }

    //存储文件方法
    void saveFile(){
        ObjectOutputStream outputStream;
        JFileChooser fileChooser=new JFileChooser();
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        int result=fileChooser.showSaveDialog(this);
        if(result==JFileChooser.CANCEL_OPTION){
            return;
        }
        File file=fileChooser.getSelectedFile();
        file.canWrite();
        file.delete();

        try {
            outputStream=new ObjectOutputStream(new FileOutputStream(file));
            outputStream.writeObject(graphArrayList);
            outputStream.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,"保存文件出错");
        }
    }

    //读取文件方法
    void loadFile(){
        ObjectInputStream inputStream;
        JFileChooser fileChooser=new JFileChooser();
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        int result=fileChooser.showOpenDialog(this);
        if(result==JFileChooser.CANCEL_OPTION){
            return;
        }
        File file=fileChooser.getSelectedFile();
        file.canRead();

        try {
            inputStream=new ObjectInputStream(new FileInputStream(file));
            graphArrayList=(ArrayList<Graph>)inputStream.readObject();
            inputStream.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,"打开文件出错");
        }
    }
}

