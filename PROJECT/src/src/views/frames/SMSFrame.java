package views.frames;

import java.awt.Dialog;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import views.dialogs.FindSchoolDialog;
import views.dialogs.NewSchoolDialog;

public class SMSFrame extends Frame implements ActionListener{
	Font menuFont = null;
	
	MenuBar menuBar = null;
	
	Menu mSchool = null;
	Menu mBuilding = null;
	Menu mCourse = null;
	Menu mExam = null;
	Menu mStudent = null;
	Menu mStaff = null;
	Menu mTransport = null;
	Menu mEquipment = null;
	
	MenuItem miNewSchool = null;
	MenuItem miFindSchool = null;
	
	
	public SMSFrame(){
		menuFont = new Font("Arial", Font.BOLD, 15);
		menuBar = new MenuBar();
		
		mSchool = new Menu("School");
		mSchool.setFont(menuFont);
		
		miNewSchool = new MenuItem("New School");
		miNewSchool.addActionListener(this);
		
		miFindSchool = new MenuItem("Find School");
		miFindSchool.addActionListener(this);
		
		mSchool.add(miNewSchool);
		mSchool.add(miFindSchool);
		
		mBuilding = new Menu("Building");
		mBuilding.setFont(menuFont);
		
		mCourse = new Menu("Course");
		mCourse.setFont(menuFont);
		
		mExam = new Menu("Exam");
		mExam.setFont(menuFont);
		
		mStudent = new Menu("Student");
		mStudent.setFont(menuFont);
		
		mStaff = new Menu("Staff");
		mStaff.setFont(menuFont);
		
		mTransport = new Menu("Transport");
		mTransport.setFont(menuFont);
		
		mEquipment = new Menu("Equipment");
		mEquipment.setFont(menuFont);
		
		menuBar.add(mSchool);
		menuBar.add(mBuilding);
		menuBar.add(mCourse);
		menuBar.add(mExam);
		menuBar.add(mStudent);
		menuBar.add(mStaff);
		menuBar.add(mTransport);
		menuBar.add(mEquipment);
		
		setMenuBar(menuBar);
		setTitle("SCHOOL MANAGEMENT SYSTEM : ");
		setSize(800, 500);
		setResizable(false);
		setVisible(true);		
		
	}//constructor()
	
	public void actionPerformed(ActionEvent ae){		
		String command = ae.getActionCommand();
		if(command.equals("New School")){
			Dialog dialog = new NewSchoolDialog(this);
		}else if(command.equals("Find School")){
			Dialog dialog = new FindSchoolDialog(this);
		}
	 
	}//actionPerformed()
	
	public static void main(String args[]){
		SMSFrame frame = new SMSFrame();
	}
	
	
	
}//class
