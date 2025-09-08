package views.dialogs;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Checkbox;
import java.awt.CheckboxGroup;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import validators.Validator;
import dao.SchoolDAO;
import dao.SchoolDAOImpl;
import dto.Address;
import dto.School;

public class NewSchoolDialog1 extends Dialog implements ActionListener{
	
	Panel pCenter = null;
	Panel pTop = null;
	Panel pBottom = null;
	Panel pStatus = null;
	Panel pLogo = null;
	Panel pSouth = null;
	
	Label lRegdNo;
	Label lSchoolName;
	Label lStatus;
	Label lAddress;
	Label lHno;
	Label lStreet;
	Label lArea;
	Label lCity;
	Label lPincode;
	Label lPhoneNo;
	Label lEmailId;
	Label lLogo;
	Label lDummy1;
	Label lDummy2;
	Label lDummy3;	
	Label lDummy4;	
	Label lDummy5;	
	Label lDummy6;	
	Label lDummy7;	
	Label lDummy8;	
	Label lDummy9;	
	
	
	TextField tfRegisteredNo;
	TextField tfSchoolName;
	TextField tfStatus;
	TextField tfHno;
	TextField tfStreet;
	TextField tfArea;
	TextField tfCity;
	TextField tfPincode;
	TextField tfPhoneNo;
	TextField tfEmailId;
	TextField tfLogo;
	
	Checkbox chkRunning;
	Checkbox chkClosed;
	CheckboxGroup cbg = null;
	
	Button bInsert;
	Button bClear;
	Button bClose;
	Button bBrowse;
	
	SchoolDAO dao = null;
	
	public NewSchoolDialog1(Frame frame){
		super(frame);
		
		lRegdNo = new Label("Registered Number : ");
		lSchoolName = new Label("School Name   : ");
		lStatus = new Label("Status            : ");
		lAddress = new Label("Address          : ");
		lHno = new Label("House Number         : ");
		lStreet = new Label("Street Name       : ");
		lArea = new Label("Area Name           : ");
		lCity = new Label("City Name           : ");
		lPincode = new Label("Pincode          : ");
		lPhoneNo = new Label("Phone Number     : ");
		lEmailId = new Label("Email Id         : ");
		lLogo = new Label("Logo               : ");
		lDummy1 = new Label("        ");
		lDummy2 = new Label("        ");
		lDummy3 = new Label("        ");	
		lDummy4 = new Label("   ");	
		lDummy5 = new Label("   ");	
		lDummy6 = new Label("   ");	
		lDummy7 = new Label("   ");	
		lDummy8 = new Label("   ");	
		lDummy9 = new Label("   ");	
		
		tfRegisteredNo = new TextField(20);
		tfSchoolName = new TextField(50);
		tfStatus = new TextField(20);
		tfHno = new TextField(20);
		tfStreet = new TextField(20);
		tfArea = new TextField(20);
		tfCity = new TextField(20);
		tfPincode = new TextField(20);
		tfPhoneNo = new TextField(20);
		tfEmailId = new TextField(20);
		tfLogo = new TextField(20);
		
		cbg = new CheckboxGroup();
		chkRunning = new Checkbox("Running", false, cbg);
		chkClosed = new Checkbox("Closed", false, cbg);
		
		bInsert = new Button("Insert");
		bClear = new Button("Clear");
		bClose = new Button("Close");
		bBrowse = new Button("Browse");
		
		pTop = new Panel(new GridLayout(3, 4));
		pBottom = new Panel(new GridLayout(5, 4));
		
		pCenter = new Panel(new GridLayout(2,1));
		pCenter.add(pTop);
		pCenter.add(pBottom);
		
		pSouth = new Panel();
		pStatus = new Panel(new GridLayout(1, 2));
		pLogo = new Panel(new GridLayout(1, 2));
		
		pTop.add(lRegdNo);
		pTop.add(tfRegisteredNo);
		pTop.add(lDummy4);
		pTop.add(lDummy5);
		
		pTop.add(lSchoolName);
		pTop.add(tfSchoolName);
		pTop.add(lDummy6);
		pTop.add(lDummy7);
		
		pTop.add(lStatus);
		pTop.add(pStatus);
		pTop.add(lDummy8);
		pTop.add(lDummy9);
				
		pStatus.add(chkRunning);
		pStatus.add(chkClosed);
		
		pBottom.add(lAddress);
		pBottom.add(lDummy1);
		pBottom.add(lDummy2);
		pBottom.add(lDummy3);
		
		pBottom.add(lHno);
		pBottom.add(tfHno);
		pBottom.add(lStreet);
		pBottom.add(tfStreet);
		
		pBottom.add(lArea);
		pBottom.add(tfArea);
		pBottom.add(lCity);
		pBottom.add(tfCity);
		
		pBottom.add(lPincode);
		pBottom.add(tfPincode);
		pBottom.add(lPhoneNo);
		pBottom.add(tfPhoneNo);

		pBottom.add(lEmailId);
		pBottom.add(tfEmailId);
		pBottom.add(lLogo);
		pBottom.add(pLogo);
		
		pLogo.add(tfLogo);
		pLogo.add(bBrowse);
		
		pSouth.add(bInsert);
		pSouth.add(bClear);
		pSouth.add(bClose);
		
		add(pCenter, BorderLayout.CENTER);
		add(pSouth, BorderLayout.SOUTH);
		
		addListeners();
		
		setSize(700, 250);
		setTitle("New School : ");
		//setResizable(false);
		setVisible(true);
		
		this.dao = new SchoolDAOImpl();
	}//constructor()
	
	private void addListeners(){
		bInsert.addActionListener(this);
		bClear.addActionListener(this);
		bClose.addActionListener(this);		
	}//addListeners()
	
	public void actionPerformed(ActionEvent ae){
		String command = ae.getActionCommand();
		if(command.equals("Insert")){
			if(insertSchool()){
				p("School Inserted Successfully!!");
			}else{
				p("School Insertion failed!!");
			}
		}else if(command.equals("Clear")){
			clear();
		}else if(command.equals("Close")){
			this.dispose();
		}//else		
	}//actionPerformed()
	
	private boolean insertSchool(){
		String sRegdNo = this.tfRegisteredNo.getText();
		String sSchoolName = this.tfSchoolName.getText();
		String sHno = this.tfHno.getText();
		String sStreet = this.tfStreet.getText();
		String sArea = this.tfArea.getText();
		String sCity = this.tfCity.getText();
		String sPincode = this.tfPincode.getText();
		String sPhoneNo = this.tfPhoneNo.getText();
		String sEmail = this.tfEmailId.getText();
		String sStatus =(this.chkClosed.getState())? "CLOSED" 
				: (this.chkRunning.getState())? "RUNNING" : "NONE";
		
		if(!Validator.isValidRegdNo(sRegdNo)){
			p("\nNewSchoolDialog : insertSchool() : Invalid Registered Number.");
			return false;
		}else if(!Validator.isValidSchoolName(sSchoolName)){
			p("\nNewSchoolDialog : insertSchool() : Invalid School Name.");
			return false;
		}else if(!Validator.isValidStatus(sStatus)){
			p("\nNewSchoolDialog : insertSchool() : Invalid Status.");
			return false;
		}else if(!Validator.isValidHno(sHno)){
			p("\nNewSchoolDialog : insertSchool() : Invalid House Number.");
			return false;
		}else if(!Validator.isValidStreet(sStreet)){
			p("\nNewSchoolDialog : insertSchool() : Invalid Street.");
			return false;
		}else if(!Validator.isValidArea(sArea)){
			p("\nNewSchoolDialog : insertSchool() : Invalid Area.");
			return false;
		}else if(!Validator.isValidCity(sCity)){
			p("\nNewSchoolDialog : insertSchool() : Invalid City.");
			return false;
		}else if(!Validator.isValidPinCode(sPincode)){
			p("\nNewSchoolDialog : insertSchool() : Invalid Pincode.");
			return false;
		}else if(!Validator.isValidPhoneNo(sPhoneNo, 13)){
			p("\nNewSchoolDialog : insertSchool() : Invalid Phone Number.");
			return false;
		}//else
		
		School school = new School();
		school.setRegdNo(sRegdNo);
		school.setSchoolName(sSchoolName);
		school.setStatus(sStatus);
		
		Address address = new Address();
		address.setHno(sHno);
		address.setStreet(sStreet);
		address.setArea(sArea);
		address.setCity(sCity);
		address.setPincode(sPincode);
		address.setPhoneNo(sPhoneNo);
		address.setEmail(sEmail);
		
		school.setSchoolAddress(address);
		
		return this.dao.insertSchool(school);
	}//insertSchool()
	
	private void clear(){
		this.tfRegisteredNo.setText("");
		this.tfSchoolName.setText("");
		this.tfStatus.setText("");
		this.tfHno.setText("");
		this.tfStreet.setText("");
		this.tfArea.setText("");
		this.tfCity.setText("");
		this.tfPincode.setText("");
		this.tfEmailId.setText("");
		this.chkClosed.setState(false);
		this.chkRunning.setState(false);		
	}//clear()
	
	private static void p(String s){
		System.out.println(s);
	}

}//class
