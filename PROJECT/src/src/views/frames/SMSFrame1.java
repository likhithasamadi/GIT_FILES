package views.frames;

import java.awt.Font;
import java.awt.Frame;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SMSFrame1 extends Frame implements ActionListener{
	Font menuFont = null;
	
	MenuBar menuBar = null;
	
	Menu menuSchool = null;
	Menu menuBuilding = null;
	Menu menuCourse = null;
	Menu menuExam = null;
	Menu menuStudent = null;
	Menu menuStaff = null;
	Menu menuTransport = null;
	Menu menuEquipment = null;
	
	MenuItem miNewSchool;
	MenuItem miFindSchool;
	
	
	public SMSFrame1(){
		createMenus();
		
		setMenuBar(menuBar);
		setTitle("SCHOOL MANAGEENT SYSTEM : ");
		setSize(800, 500);
		setVisible(true);
		
	}//constructor()
	
	private void createMenus(){
		menuFont = new Font("Arial", Font.BOLD, 10);
		
		menuBar = new MenuBar();
		menuSchool = addMenu(menuBar, "School");
		
		menuBuilding = addMenu(menuBar, "Building");
		menuCourse = addMenu(menuBar, "Course");
		menuExam = addMenu(menuBar, "Exam");
		menuStudent = addMenu(menuBar, "Student");
		menuStaff = addMenu(menuBar, "Staff");
		menuTransport = addMenu(menuBar, "Transport");
		menuEquipment = addMenu(menuBar, "Equipment");
		
		miNewSchool = addMenuItem(menuSchool,"New School");
		miFindSchool = addMenuItem(menuSchool,"find School");
	}//createMenus()
	
	private Menu addMenu(MenuBar menuBar,String name){
		Menu menu = new Menu(name);
		menu.setFont(menuFont);
		menuBar.add(menu);
		return menu;
	}//addMenu()
	
	private MenuItem addMenuItem(Menu menu, String name){
		MenuItem menuItem = new MenuItem(name);
		menuItem.setFont(menuFont);
		menu.add(menuItem);
		menuItem.addActionListener(this);
		return menuItem;
	}//addMenu()
	
	public void actionPerformed(ActionEvent ae){
		String command = ae.getActionCommand();
		System.out.println("You selected : " + command);
		
		if(command.equals("New School")){
		
		}else if(command.equals("Find School")){
			
		}//else if()
	}//actionPerformed()
	
	public static void main(String args[]){
		SMSFrame1 frame = new SMSFrame1();
	}
	
}//class
