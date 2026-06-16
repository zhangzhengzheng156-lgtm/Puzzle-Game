package YouXi;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;
import javax.swing.Timer;  // ← 添加这一行


public class YouxiJieMian extends JFrame implements KeyListener , ActionListener {//GameJFrame 游戏界面

    JMenuItem chongxinyouxi = new JMenuItem("重新游戏");//创建“重新游戏”菜单（二级菜单）
    JMenuItem chongxindengru = new JMenuItem("重新登录");//创建“重新登录”菜单（二级菜单）
    JMenuItem guanbiyouxi = new JMenuItem("关闭游戏");//创建“关闭游戏”菜单（二级菜单）
    JMenuItem gongzhonghao = new JMenuItem("公众号");//创建“公众号”菜单（二级菜单）

    JMenuItem genghuanTupian = new JMenuItem("更换图片");

    JMenuItem dongwu = new JMenuItem("动物");
    JMenuItem yundong = new JMenuItem("运动");
    JMenuItem meinv = new JMenuItem("数字华容道");


    int shuzu02[][] = new int[4][4];
    int x = 0;
    int y = 0;
    String path = "image\\animal\\animal\\";

    //定义一个变量，记录统计游戏步数
    int step = 0;

    long startTime = 0;
    Timer timer;
    JLabel timeLabel;

    //定义一个存储正确数据的二维数组
    int [][]wim = {
            {1 ,2 ,3 ,4 },
            {5 ,6 ,7 ,8 },
            {9 ,10,11,12},
            {13,14,15,0 }
    };


    public YouxiJieMian() {//游戏界面

        jiemian();//创建界面

        gongjulan();//创建工具栏

        shuzu();//打乱数组


        tupian();//添加图片

//        tupian();//添加图片

        this.setVisible( true );//显示界面
    }

    private void shuzu() {
        int t;
        int []shuzu = {0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        Random random = new Random();

        for (int i = 0; i < shuzu.length; i++) {
            int num = random.nextInt(shuzu.length);
            t = shuzu[i];
            shuzu[i] = shuzu[num];
            shuzu[num] = t;
        }
        for (int i = 0; i < shuzu.length; i++) {
            if (shuzu[i]==0) {
                x = i/4;
                y = i%4;
            }
                shuzu02[i/4][i%4] = shuzu[i];
        }

            }



    private void tupian() {//添加图片方法


        this.getContentPane().removeAll();//清空界面

        if (victory()) {

            stopTimer();

            JLabel winJLabel = new JLabel(new ImageIcon("image\\win.png"));// 胜利图片
            winJLabel.setBounds(203,283,197,73);//设置图片的位置和大小
            this.getContentPane().add(winJLabel);//显示图片

        }


        //添加步数标签
        JLabel stepCount = new JLabel("步数：" + step);//创建步数标签

        if (timeLabel == null) {
            timeLabel = new JLabel("时间：0秒");
        }

        timeLabel.setBounds(500,20,100,30);//设置时间标签的位置和大小
       this.getContentPane().add(timeLabel);

        stepCount.setBounds(20,20,100,30);//设置步数标签的位置和大小
        this.getContentPane().add(stepCount);//添加步数标签到界面




        for (int i = 0; i < shuzu02.length; i++) {//i行
            for (int j = 0; j < shuzu02[i].length; j++) {//j列
                int num = shuzu02[i][j];
                //创建一个JLabel的对象（管理容器）
                JLabel jLtupian = new JLabel(new ImageIcon(path + num + ".jpg"));//对象名称：jLtupian，图片：Tupian
                //设置图片的位置(坐标)和大小(宽度，高度)
                jLtupian.setBounds(105*j+84,105*i+145,105,105);//设置图片的位置和大小，j左右，i上下
                //设置小图片的边框
                jLtupian.setBorder(new BevelBorder(0));
                //把管理容器添加到界面中
                this.getContentPane().add(jLtupian);//添加图片到界面

            }


        }
        beijing();//添加背景


    }

public void beijing(){
    //创建背景
    JLabel background = new JLabel(new ImageIcon("image\\background.png"));//创建背景图片对象
    background.setBounds(40,40,508,580);
    this.getContentPane().add(background);

    //刷新界面
    this.getContentPane().repaint();

}
    public void jiemian() {//创建界面方法

        this.setSize(600,680);
        this.setTitle("游戏界面");
        this.setAlwaysOnTop( true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);//设置布局为null，方便手动布局
        //添加键盘监听
        this.addKeyListener(this);





    }
    public void gongjulan() {//创建工具栏方法

        JMenuBar zhukuangjia = new JMenuBar();

        JMenu gongneng = new JMenu("功能");//创建“功能”菜单（一级菜单）
        JMenu guanyu = new JMenu("关于我们");//创建“关于我们”菜单（一级菜单）

        JMenu genghuan = new JMenu("更换图片");//创建“更换图片”菜单（二级菜单）


        zhukuangjia.add(gongneng);//添加功能菜单


        gongneng.add(genghuan);//添加更换图片菜单
        gongneng.add(chongxinyouxi);//添加重新游戏菜单
        gongneng.add(chongxindengru);//添加重新登录菜单
        gongneng.add(guanbiyouxi);//添加关闭游戏菜单



        genghuan.add(dongwu);//添加动物菜单
        genghuan.add(yundong);//添加云菜单
        genghuan.add(meinv);//添加数字华容道菜单

        //给菜单栏中的菜单添加点击事件
        chongxinyouxi.addActionListener(this);//给菜单栏中的“重新游戏”添加点击事件
        chongxindengru.addActionListener(this);//给菜单栏中的“重新登录”添加点击事件
        guanbiyouxi.addActionListener(this);//给菜单栏中的“关闭游戏”添加点击事件

        zhukuangjia.add(guanyu);//添加关于我们菜单
        guanyu.add(gongzhonghao);//添加公众号菜单

        //给菜单栏中的菜单添加点击事件
        gongzhonghao.addActionListener(this);//给菜单栏中的“公众号”添加点击事件

        meinv.addActionListener(this);
        dongwu.addActionListener(this);
        yundong.addActionListener(this);


        this.setJMenuBar(zhukuangjia);//添加到工具栏界面

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }
    //键盘按下事件，按下键盘不松时执行这个方法
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == 65) {
            this.getContentPane().removeAll();//清空界面
            JLabel all = new JLabel(new ImageIcon(path+"all.jpg"));
            all.setBounds(40,100,508,508);
            this.getContentPane().add(all);

            beijing();//添加背景图片
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {

        if (victory()) {
           return;
        }
        //对上下左右进行监听
        // 左：37 上：38 右：39 下：40
        int code = e.getKeyCode();
        if (code == 37) {

            if (y==3) {
                return;
            }
            //向左移动
            System.out.println("向左移动");

            step++;//步数增加

            if (step == 1) {
                startTime = System.currentTimeMillis();
                startTimer();
            }

            shuzu02[x][y] = shuzu02[x][y+1];
            shuzu02[x][y+1] = 0;
            y++;
            //添加 图片
            tupian();
        }else if (code == 38) {

            if (x==3) {//到达边界，不可能移动
                return;
            }
            //向上移动
            System.out.println("向上移动");

            step++;//步数增加

            if (step == 1) {
                startTime = System.currentTimeMillis();
                startTimer();
            }

            shuzu02[x][y] = shuzu02[x+1][y];
            shuzu02[x+1][y] = 0;
            x++;
            //添加 图片
            tupian();
        }else if (code == 39) {

            if (y==0) {
                return;
            }
            //向右移动
            System.out.println("向右移动");

            step++;//步数增加

            tupian();//添加 图片

            if (step == 1) {
                startTime = System.currentTimeMillis();
                startTimer();
            }


            shuzu02[x][y] = shuzu02[x][y-1];
            shuzu02[x][y-1] = 0;
            y--;

        }else if (code == 40) {

            if (x==0) {
                return;
            }

            //向下移动
            System.out.println("向下移动");

            step++;//步数增加

            if (step == 1) {
                startTime = System.currentTimeMillis();
                startTimer();
            }


            shuzu02[x][y] = shuzu02[x-1][y];
            shuzu02[x-1][y] = 0;
            x--;
            //添加 图片
            tupian();
        }
        else if (code == 65) {
            //查看全部图片
            System.out.println("查看完整图片");
            tupian();
        }
        else if (code == 87) {//一件通关，“w”一件通关
            shuzu02 = new int [][]{
                    {1,2,3,4},
                    {5,6,7,8},
                    {9,10,11,12},
                    {13,14,15,0}
            };
            tupian();
        }


    }


    //判断是否通关的方法
    public boolean victory(){
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (shuzu02[i][j] != wim[i][j]) {
                    //不相等，说明没有通关
                    return false;
                }
            }
        }
        //如果所有元素都相等，说明通关
        return true;
    }

    private void stopTimer() {
        if (timer != null) {
            timer.stop();
            long elapsed = System.currentTimeMillis() - startTime;
            long seconds = elapsed / 1000;
            long minutes = seconds / 60;
            long secs = seconds % 60;

            JOptionPane.showMessageDialog(this,
                    "恭喜通关!\n\n步数：" + step + " 步\n用时：" + minutes + "分" + secs + "秒",
                    "游戏胜利",
                    JOptionPane.INFORMATION_MESSAGE);
            timeLabel.setText("时间：" + minutes + "分" + secs + "秒");
        }
    }

    private void startTimer() {
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                long elapsed = System.currentTimeMillis() - startTime;
                long seconds = elapsed / 1000;
                long minutes = seconds / 60;
                long secs = seconds % 60;
                timeLabel.setText("时间：" + minutes + "分" + secs + "秒");
            }
        });
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object obj = e.getSource();
        if (obj == chongxinyouxi) {
            //重新游戏
            System.out.println("重新游戏");

            this.getContentPane().removeAll();//清空界面

            step = 0;//重置步数

            shuzu();//重新打乱数组

            tupian();//重新添加图片
            if (timer != null) {
                timer.stop();
            }

            if (timeLabel != null) {
                timeLabel.setText("时间：0秒");
            }

        } else if (obj == chongxindengru) {
            //重新登录
            System.out.println("重新登录");
            if (timer != null) {
                timer.stop();
            }
            this.dispose();//隐藏(关闭)当前游戏界面

            new DengruJieMian();//打开登录界面

        } else if (obj == guanbiyouxi) {
            //关闭游戏
            System.out.println("关闭游戏");
            if (timer != null) {
                timer.stop();
            }
            System.exit(0);//关闭游戏界面

        } else if (obj == gongzhonghao) {
            //公众号
            System.out.println("公众号");

            //创建一个弹窗对象，弹窗对象中显示公众号的图片
            JDialog jDialog = new JDialog();
            JLabel jLabel = new JLabel(new ImageIcon("image\\about.png"));//创建一个添加公众号的图片地址的容器

            jLabel.setBounds(400,400,400,400);//设置容器在弹窗中显示的大小和位置

            jDialog.getContentPane().add(jLabel);//添加图片容器到弹窗中显示

            jDialog.setSize(400,400);//设置弹窗的大小

            jDialog.setLocationRelativeTo(null);//设置弹窗居中显示
            jDialog.setAlwaysOnTop(true);//设置弹窗置于顶层
            jDialog.setModal(true);//弹框不关闭则不能操作其他窗口
            jDialog.setVisible(true);//显示弹窗

            jDialog.setVisible(true);
        } else if (obj == dongwu) {
            System.out.println("切换到动物图片");

            Random random = new Random();
            int num = random.nextInt(9) + 1;
            path = "image\\animal\\animal" + num + "\\";

            resetGame();

        } else if (obj == yundong) {
            System.out.println("切换到运动图片");

            Random random = new Random();
            int num = random.nextInt(10) + 1;
            path = "image\\sport\\sport" + num + "\\";

            resetGame();
        }
        else if (obj == meinv) {
            System.out.println("切换到数字华容道图片");
            path = "image\\animal\\animal\\";
            resetGame();
        }
    }

    private void resetGame() {
        this.getContentPane().removeAll();

        step = 0;

        if (timer != null) {
            timer.stop();
        }

        if (timeLabel != null) {
            timeLabel.setText("时间：0秒");
        }

        shuzu();

        tupian();
    }
}


