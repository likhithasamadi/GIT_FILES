package views.dialogs;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Checkbox;
import java.awt.CheckboxGroup;
import java.awt.Choice;
import java.awt.Color;
import java.awt.Dialog;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;

import validators.Validator;
import dao.SchoolDAO;
import dao.SchoolDAOImpl;
import dto.Address;
import dto.School;

public class FindSchoolDialog extends Dialog implements ActionListener, ItemListener{
	Color frameColor = null;
	Color labelColor = null;
	Color labelErrorColor = null;
	Font labelFont = null;
	
	Panel pCenter = null;	
	Panel pStatus = null;
	Panel pLogo = null;
	Panel pSouth = null;
	Panel pButtons = null;
	
	Label lRegdNo, lErrRegdNo;
	Label lSchoolName, lErrSchoolName;
	Label lStatus, lErrStatus;
	Label lAddress, lErrAddress;
	Label lHno, lErrHno;
	Label lStreet, lErrStreet;
	Label lArea, lErrArea;
	Label lCity, lErrCity;
	Label lPincode, lErrPinCode;
	Label lPhoneNo, lErrPhoneNo;
	Label lEmailId, lErrEmailId;
	Label lLogo, lErrLogo;
	Label lDummy1, lDummy2;
	Label lMessage;
	
	Choice lstRegisteredNo;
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
	
	Button bUpdate;
	Button bDelete;
	Button bClear;
	Button bClose;
	Button bBrowse;
	
	SchoolDAO dao = null;
	String nextRegdNo = null;
	private static final String FIRST_ITEM = "Select a regdno...";
	
	public FindSchoolDialog(Frame frame){
		super(frame);
		labelFont = new Font("Arial", Font.BOLD, 15);
		frameColor = new Color(200, 120, 190);
		labelColor = Color.YELLOW;
		labelErrorColor = Color.RED;
		
		lRegdNo = new Label("Registered Number : ");
		lRegdNo.setBackground(labelColor);
		lRegdNo.setFont(labelFont);
		
		lSchoolName = new Label("School Name         : ");
		lSchoolName.setBackground(labelColor);
		lSchoolName.setFont(labelFont);
		
		lStatus = new Label("Status                     : ");
		lStatus.setBackground(labelColor);
		lStatus.setFont(labelFont);
		
		lAddress = new Label("Address                : ");
		lAddress.setBackground(labelColor);
		lAddress.setFont(labelFont);
		
		lHno = new Label("House Number         : ");
		lHno.setBackground(labelColor);
		lHno.setFont(labelFont);
		
		lStreet = new Label("Street Name       : ");
		lStreet.setBackground(labelColor);
		lStreet.setFont(labelFont);
		
		lArea = new Label("Area Name           : ");
		lArea.setBackground(labelColor);
		lArea.setFont(labelFont);
		
		lCity = new Label("City Name           : ");
		lCity.setBackground(labelColor);
		lCity.setFont(labelFont);
		
		lPincode = new Label("Pincode          : ");
		lPincode.setBackground(labelColor);
		lPincode.setFont(labelFont);
		
		lPhoneNo = new Label("Phone Number     : ");
		lPhoneNo.setBackground(labelColor);
		lPhoneNo.setFont(labelFont);
		
		lEmailId = new Label("Email Id         : ");
		lEmailId.setBackground(labelColor);
		lEmailId.setFont(labelFont);
		
		lLogo = new Label("Logo               : ");
		lLogo.setBackground(labelColor);
		lLogo.setFont(labelFont);
		
		lErrRegdNo = new Label("             ");
		lErrRegdNo.setForeground(labelErrorColor);
		lErrRegdNo.setFont(labelFont);
		
		lErrSchoolName = new Label("             ");
		lErrSchoolName.setForeground(labelErrorColor);
		lErrSchoolName.setFont(labelFont);
		
		lErrStatus = new Label("             ");
		lErrStatus.setForeground(labelErrorColor);
		lErrStatus.setFont(labelFont);
		
		lErrAddress = new Label("             ");
		lErrAddress.setForeground(labelErrorColor);
		lErrAddress.setFont(labelFont);
		
		lErrHno = new Label("             ");
		lErrHno.setForeground(labelErrorColor);
		lErrHno.setFont(labelFont);
		
		lErrStreet = new Label("             ");
		lErrStreet.setForeground(labelErrorColor);
		lErrStreet.setFont(labelFont);
		
		lErrArea = new Label("             ");
		lErrArea.setForeground(labelErrorColor);
		lErrArea.setFont(labelFont);
		
		lErrCity = new Label("             "); 
		lErrCity.setForeground(labelErrorColor);
		lErrCity.setFont(labelFont);
		
		lErrPinCode = new Label("             ");
		lErrPinCode.setForeground(labelErrorColor);
		lErrPinCode.setFont(labelFont);
		
		lErrPhoneNo = new Label("             ");
		lErrPhoneNo.setForeground(labelErrorColor);
		lErrPhoneNo.setFont(labelFont);
		
		lErrEmailId = new Label("             ");
		lErrEmailId.setForeground(labelErrorColor);
		lErrEmailId.setFont(labelFont);
		
		lErrLogo = new Label("             ");
		lErrLogo.setForeground(labelErrorColor);
		lErrLogo.setFont(labelFont);
		
		lDummy1 = new Label("                  ");
		lDummy2 = new Label("                  ");		
		
		lstRegisteredNo = new Choice();
		lstRegisteredNo.add(FIRST_ITEM);
		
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
		
		bUpdate = new Button("Update");
		bDelete = new Button("Delete");
		bClear = new Button("Clear");
		bClose = new Button("Close");
		bBrowse = new Button("Browse");
		
		pCenter = new Panel(new GridLayout(12,3));
		
		lMessage = new Label("              ");
		lMessage.setForeground(labelErrorColor);
		lMessage.setFont(labelFont);
		lMessage.setAlignment(Label.CENTER);
		
		pButtons = new Panel();
		pSouth = new Panel();
		pSouth.setLayout(new GridLayout(2, 1));
		pSouth.add(lMessage);
		pSouth.add(pButtons);
		
		pStatus = new Panel(new GridLayout(1, 2));
		pLogo = new Panel(new GridLayout(1, 2));
		
		pCenter.add(lRegdNo);
		pCenter.add(lstRegisteredNo);
		pCenter.add(lErrRegdNo);
		
		pCenter.add(lSchoolName);
		pCenter.add(tfSchoolName);
		pCenter.add(lErrSchoolName);
		
		pStatus.add(chkRunning);
		pStatus.add(chkClosed);
		
		pCenter.add(lStatus);
		pCenter.add(pStatus);
		pCenter.add(lErrStatus);			
		
		pCenter.add(lAddress);
		pCenter.add(lDummy1);
		pCenter.add(lDummy2);
		
		pCenter.add(lHno);
		pCenter.add(tfHno);
		pCenter.add(lErrHno);
		
		pCenter.add(lStreet);
		pCenter.add(tfStreet);
		pCenter.add(lErrStreet);
		
		pCenter.add(lArea);
		pCenter.add(tfArea);
		pCenter.add(lErrArea);
		
		pCenter.add(lCity);
		pCenter.add(tfCity);
		pCenter.add(lErrCity);
		
		pCenter.add(lPincode);
		pCenter.add(tfPincode);
		pCenter.add(lErrPinCode);
		
		pCenter.add(lPhoneNo);
		pCenter.add(tfPhoneNo);
		pCenter.add(lErrPhoneNo);
		
		pCenter.add(lEmailId);
		pCenter.add(tfEmailId);
		pCenter.add(lErrEmailId);
		
		pLogo.add(tfLogo);
		pLogo.add(bBrowse);
		
		pCenter.add(lLogo);
		pCenter.add(pLogo);
		pCenter.add(lErrLogo);
		
		pButtons.add(bUpdate);
		pButtons.add(bDelete);
		pButtons.add(bClear);
		pButtons.add(bClose);
		
		add(pCenter, BorderLayout.CENTER);
		add(pSouth, BorderLayout.SOUTH);
		
		addListeners();
		
		setSize(700, 600);
		setTitle("Find School : ");
		//setResizable(false);
		setVisible(true);
		
		this.dao = new SchoolDAOImpl();
		showRegdNos();
		
	}//constructor()
	
	private void showRegdNos(){		
		ArrayList lstRegdNos = this.dao.getAllRegdNos();
		if(lstRegdNos==null){
			p("FindSchoolDialog : FindSchoolDialog() : ERROR : Unable to get registered numbers.");
			this.dispose();
		}//if
		
		for(int i = 0; i < lstRegdNos.size(); i++){
			lstRegisteredNo.add((String)lstRegdNos.get(i));			
		}//else
	}//showRegdNos()	
	
	private void addListeners(){
		bUpdate.addActionListener(this);
		bDelete.addActionListener(this);
		bClear.addActionListener(this);
		bClose.addActionListener(this);	
		lstRegisteredNo.addItemListener(this);
	}//addListeners()
	
	public void itemStateChanged(ItemEvent ie){
		School school = null;
		
		String selectedRegdNo = (String) ie.getItem();
		
		if(!selectedRegdNo.equals(FIRST_ITEM)){
			school = this.dao.findSchool(selectedRegdNo);
			
			if(school == null){
				p("School Details not found!!");
				lMessage.setText("School Details not found!!");
				this.dispose();
				return;
			}//if
			
			tfSchoolName.setText(school.getSchoolName());
			String status = school.getStatus().trim();
			System.out.println("\n\nSTATUS : " + status + "\nSTATUS LENGTH : " + status.length() +"\n\n");
			if(status.equals("RUNNING")){
				chkRunning.setState(true);
				System.out.println("HELLO");
			}else if(status.equals("CLOSED")){
				chkClosed.setState(true);
			}//if
			
			Address address = school.getSchoolAddress();
			tfHno.setText(address.getHno());
			tfStreet.setText(address.getStreet());
			tfArea.setText(address.getArea());
			tfCity.setText(address.getCity());
			tfPincode.setText(address.getPincode());
			tfPhoneNo.setText(address.getPhoneNo());
			tfEmailId.setText(address.getEmail());
			tfLogo.setText(" ");
		}else{
			clear();
		}//else
	}//itemStateChanged()
	
	public void actionPerformed(ActionEvent ae){
		String command = ae.getActionCommand();
		if(command.equals("Update")){
			
			int selectedIndex = lstRegisteredNo.getSelectedIndex();
			if(selectedIndex > 0){
				if(updateSchool()){
					p("School Updated Successfully!!");
					lMessage.setText("School Updated Successfully!!");
					clear();
					lstRegisteredNo.removeAll();
					showRegdNos();
				}else{
					p("School Updation failed!!");
					lMessage.setText("School Updation failed!!");
				}
			}//if
		}if(command.equals("Delete")){
			
			int selectedIndex = lstRegisteredNo.getSelectedIndex();
			if(selectedIndex > 0){
				String selectedRegdNo = lstRegisteredNo.getSelectedItem();
				if(this.dao.deleteSchool(selectedRegdNo)){
					p("School Deleted Successfully!!");
					lMessage.setText("School Deleted Successfully!!");
					clear();
					lstRegisteredNo.removeAll();
					showRegdNos();
				}else{
					p("School Delete failed!!");
					lMessage.setText("School Delete failed!!");
				}//else
			}//if
		}else if(command.equals("Clear")){
			clear();
		}else if(command.equals("Close")){
			this.dispose();
		}//else		
	}//actionPerformed()
	
	private boolean updateSchool(){
		String sRegdNo = this.lstRegisteredNo.getSelectedItem();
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
			p("\nNewSchoolDialog : updateSchool() : Invalid Registered Number.");
			//lErrRegdNo.setText("Registered number should have 'REGD' followed by four digits only");
			lErrRegdNo.setText("Invalid Registered Number.");
			return false;
		}else{
			lErrRegdNo.setText("                ");
		}//else
		
		
		if(!Validator.isValidSchoolName(sSchoolName)){
			p("\nNewSchoolDialog : updateSchool() : Invalid School Name.");
			lErrSchoolName.setText("Invalid School Name.");
			return false;
		}else{
			lErrSchoolName.setText("                ");
		}//else
		
		
		if(!Validator.isValidStatus(sStatus)){
			p("\nNewSchoolDialog : updateSchool() : Invalid Status.");
			lErrStatus.setText("Invalid Status.");
			return false;
		}else{
			lErrStatus.setText("                ");
		}//else
		
		
		if(!Validator.isValidHno(sHno)){
			p("\nNewSchoolDialog : updateSchool() : Invalid House Number.");
			lErrHno.setText("Invalid House Number.");
			return false;
		}else{
			lErrHno.setText("                ");
		}//else
		
		if(!Validator.isValidStreet(sStreet)){
			p("\nNewSchoolDialog : updateSchool() : Invalid Street.");
			lErrStreet.setText("Invalid Street.");
			return false;
		}else{
			lErrStreet.setText("                ");
		}//else
		
		if(!Validator.isValidArea(sArea)){
			p("\nNewSchoolDialog : updateSchool() : Invalid Area.");
			lErrArea.setText("Invalid Area.");
			return false;
		}else{
			lErrArea.setText("                ");
		}//else
		
		if(!Validator.isValidCity(sCity)){
			p("\nNewSchoolDialog : updateSchool() : Invalid City.");
			lErrCity.setText("Invalid City.");
			return false;
		}else{
			lErrCity.setText("                ");
		}//else
		
		if(!Validator.isValidPinCode(sPincode)){
			p("\nNewSchoolDialog : updateSchool() : Invalid Pincode.");
			lErrPinCode.setText("Invalid Pincode.");
			return false;
		}else{
			lErrPinCode.setText("                ");
		}//else
		
		if(!Validator.isValidPhoneNo(sPhoneNo, 13)){
			p("\nNewSchoolDialog : updateSchool() : Invalid Phone Number.");
			lErrPhoneNo.setText("Invalid Phone Number.");
			return false;
		}else{
			lErrPhoneNo.setText("                ");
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
		
		return this.dao.updateSchool(school);
	}//updateSchool()
	
	private void clear(){
		this.lstRegisteredNo.select(0);
		this.tfSchoolName.setText(" ");
		this.tfStatus.setText(" ");
		this.tfHno.setText(" ");
		this.tfStreet.setText(" ");
		this.tfArea.setText(" ");
		this.tfCity.setText(" ");
		this.tfPincode.setText(" ");
		this.tfPhoneNo.setText(" ");
		this.tfEmailId.setText(" ");
		this.chkClosed.setState(false);
		this.chkRunning.setState(false);	
		this.repaint();
	}//clear()
	
	private static void p(String s){
		System.out.println(s);
	}

}//class
