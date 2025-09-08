package views.dialogs;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Checkbox;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;

public class NewSchoolDialog extends Dialog {
	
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
	
	Button bInsert;
	Button bClear;
	Button bClose;
	Button bBrowse;
	
	public NewSchoolDialog(Frame frame){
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
		
		chkRunning = new Checkbox("Running");
		chkClosed = new Checkbox("Closed");
		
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
		
		setSize(700, 250);
		setTitle("New School : ");
		//setResizable(false);
		setVisible(true);
	}//constructor()
	

}//class
