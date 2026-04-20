import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;
import javax.swing.JToolBar;
import java.net.URL;

public class MenuFrame extends JFrame {
	public MenuFrame()throws Exception{
		super("Dictionary");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JMenuBar mb = new JMenuBar();
		JMenu mnuDictionary = new JMenu("Dictionary");
		mb.add(mnuDictionary);
		
		JMenuItem option = new JMenuItem("Add word...");
		option.setIcon(getImage("add.png", 20, 20));
		option.setAccelerator(KeyStroke.getKeyStroke("F5"));
		mnuDictionary.add(option);
		option.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				MenuFrame.this.addWord();
			}
		});
		
		option = new JMenuItem("Delete Word...");
		option.setIcon(getImage("delete.png", 20, 20));
		option.setAccelerator(KeyStroke.getKeyStroke("F6"));
		mnuDictionary.add(option);
		option.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				MenuFrame.this.deleteWord();
			}
		});
		mnuDictionary.addSeparator();
		option = new JMenuItem("Search Word...");
		option.setIcon(getImage("search.png", 20, 20));
		option.setAccelerator(KeyStroke.getKeyStroke("F7"));
		mnuDictionary.add(option);
		option.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				MenuFrame.this.searchWord();
			}
		});
		option = new JMenuItem("List Words");
		option.setIcon(getImage("list.png", 20, 20));
		option.setAccelerator(KeyStroke.getKeyStroke("F8"));
		mnuDictionary.add(option);
		option.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				MenuFrame.this.listWord();
			}
		});
		mnuDictionary.addSeparator();
		option = new JMenuItem("Exit");
		mnuDictionary.add(option);
		option.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				MenuFrame.this.exit();
			}
		});
		addStorageMenu(mb);
		addToolbar();
		setJMenuBar(mb);
		Dictionary.loadFromDisk();
	}
	
	public void exit(){
		if(Dictionary.isModified()){
			int option = JOptionPane.showConfirmDialog(this,"You have some pending change.Do you want to write them to disk and then exit?","save",1,3);
			if(option == 0){
				Dictionary.saveToDisk();
				System.exit(0);
			}else if(option == 1){
				System.exit(0);
			}
		}else{
			System.exit(0);
		}
	}
	
	
	public ImageIcon getImage(String filename, int width, int height) {
    URL location = getClass().getResource("/images/" + filename);
    if (location == null) {
        System.err.println("Image not found: " + filename);
        return null;
    }
    ImageIcon icon = new ImageIcon(location);
    java.awt.Image scaledImage = icon.getImage().getScaledInstance(width, height, java.awt.Image.SCALE_SMOOTH);
    return new ImageIcon(scaledImage);
}
	
	
	public void centerToParent(JFrame parent,JFrame child){
		Dimension pd = parent.getSize();
		Dimension cd = child.getSize();
	    int x = (int)(pd.getWidth()-cd.getWidth())/2;
		int y = (int)(pd.getHeight()-cd.getHeight())/2;
		child.setLocation(x,y);
	}
	
	public void addWord(){
		AddWord w = new AddWord();
		centerToParent(this,w);
		w.setVisible(true);
	}
	public void deleteWord(){
		DeleteWord w = new DeleteWord();
		centerToParent(this,w);
		w.setVisible(true);
	}
	public void searchWord(){
		SearchWord w = new SearchWord();
		centerToParent(this,w);
		w.setVisible(true);
	}
	public void listWord(){
		ListWord w = new ListWord();
		centerToParent(this,w);
		w.setVisible(true);
	}
	public void addToolbar(){
		JToolBar tb = new JToolBar();
		JButton b = new JButton(getImage("add.png", 20, 20));
		b.setPreferredSize(new Dimension(32,32));
		tb.add(b);
		b.setToolTipText("Add Word");
		b.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				MenuFrame.this.addWord();
			}
		});
		b = new JButton(getImage("delete.png", 20, 20));
		b.setPreferredSize(new Dimension(32,32));
		tb.add(b);
		b.setToolTipText("Delete Word");
		b.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				MenuFrame.this.deleteWord();
			}
		});
		b = new JButton(getImage("search.png", 20, 20));
		b.setPreferredSize(new Dimension(32,32));
		tb.add(b);
		b.setToolTipText("Search Word");
		b.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				MenuFrame.this.searchWord();
			}
		});
		b = new JButton(getImage("list.png", 20, 20));
		b.setPreferredSize(new Dimension(32,32));
		tb.add(b);
		b.setToolTipText("List Word");
		b.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				MenuFrame.this.listWord();
			}
		});
		tb.addSeparator();
		b = new JButton(getImage("save.png", 20, 20));
		tb.add(b);
		b.setToolTipText("Save Dictionary To Disk");
		b.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				Dictionary.saveToDisk();
			}
		});
		b = new JButton(getImage("load.png", 20, 20));
		tb.add(b);
		b.setToolTipText("Load Dictionary from Disk");
		b.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				Dictionary.loadFromDisk();

			}
		});
		getContentPane().add(tb,"North");
	}
	
	public void addStorageMenu(JMenuBar mb){
		JMenu mnuStorage = new JMenu("Storage");
		JMenuItem option = new JMenuItem("Save Dictionary");
		option.setIcon(getImage("save.png", 20, 20));
		option.setAccelerator(KeyStroke.getKeyStroke("F2"));
		mnuStorage.add(option);
		option.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				boolean result = Dictionary.saveToDisk();
				if(result){
					JOptionPane.showMessageDialog(MenuFrame.this,"Saved Dictionary Successfully","Feedback",JOptionPane.INFORMATION_MESSAGE);
				}else{
					JOptionPane.showMessageDialog(MenuFrame.this,"Could not save dictionary successfully! Error -->"+Dictionary.getMessage(),"Feedback",JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});
		
		option = new JMenuItem("Load Dictionary");
		option.setIcon(getImage("load.png", 20, 20));
		option.setAccelerator(KeyStroke.getKeyStroke("F3"));
		mnuStorage.add(option);
		option.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				boolean result = Dictionary.loadFromDisk();
				if(result){
					JOptionPane.showMessageDialog(MenuFrame.this,"Loaded Dictionary Successfully","Feedback",JOptionPane.INFORMATION_MESSAGE);
				}else{
					JOptionPane.showMessageDialog(MenuFrame.this,"Could not save dictionary successfully! Error -->"+Dictionary.getMessage(),"Feedback",JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});
		mb.add(mnuStorage);
	}
	
		public static void main(String[] args)throws Exception{
			MenuFrame f = new MenuFrame();
			f.setVisible(true);
			f.setExtendedState(JFrame.MAXIMIZED_BOTH);
		}
}