import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.table.*;

class Student{
	private String regNo;
	private String name;
	private String nic;
	private int prfMarks;
	private int dbmsMarks;
	
	Student(String regNo,String name,String nic,int prfMarks,int dbmsMarks){
		this.regNo=regNo;
		this.name=name;
		this.nic=nic;
		this.prfMarks=prfMarks;
		this.dbmsMarks=dbmsMarks;
	}
	
	public void setRegNo(String regNo){
		this.regNo=regNo;
	}
	public void setName(String name){
		this.name=name;
	}
	public void setNIC(String nic){
		this.nic=nic;
	}
	public void setPRFMarks(int prfMarks){
		this.prfMarks=prfMarks;
	}
	public void setDBMSMarks(int dbmsMarks){
		this.dbmsMarks=dbmsMarks;
	}
	
	public String getRegNo(){
		return regNo;
	}
	public String getName(){
		return name;
	}
	public String getNIC(){
		return nic;
	}
	public int getPRFMarks(){
		return prfMarks;
	}	
	public int getDBMSMarks(){
		return dbmsMarks;
	}
	
	public String toString(){
		return regNo+","+name+","+nic+","+prfMarks+","+dbmsMarks;
	}
	
	public boolean equals(Student student){
		return this.regNo.equalsIgnoreCase(student.regNo);
	}
}

class StudentCollection{
	private Student[] studentArray;
	private int nextIndex;
	private int initCapacity;
	private double loadFact;
	
	StudentCollection(int initCapacity,double loadFact){
		this.initCapacity=initCapacity;
		this.loadFact=loadFact;
		nextIndex=0;
		studentArray=new Student[initCapacity];
	}
	
	private void extendsArray(){
		Student[] tempStudentArray=new Student[studentArray.length+(int)(initCapacity*loadFact)];
		for(int i=0;i<studentArray.length;i++){
			tempStudentArray[i]=studentArray[i];
		}
		studentArray=tempStudentArray;
	}
	
	public boolean addFirst(Student student){
		return add(0,student);
	}
	
	public boolean addLast(Student student){
		return add(nextIndex,student);
	}
	
	public boolean add(Student student){
		return addLast(student);
	}
	
	public boolean add(int index,Student student){
		if(index>=0 && index<=nextIndex){
			if(nextIndex>=studentArray.length){
				extendsArray();
			}
			for(int i=nextIndex-1;i>=index;i--){
				studentArray[i+1]=studentArray[i];
			}
			studentArray[index]=student;
			nextIndex++;
			return true;
		}
		return false;
	}
	
	public boolean isEmpty(){
		return nextIndex==0;
	}
	
	public int size(){
		return nextIndex;
	}
	
	public int capacity(){
		return studentArray.length;
	}
	
	public int indexOf(Student student){
		for(int i=0;i<nextIndex;i++){
			if(studentArray[i].equals(student)){
				return i;
			}
		}
		return -1;
	}
	
	public boolean search(Student student){
		return indexOf(student)!=-1;
	}

	public Student get(int index){
		if(index>=0 && index<nextIndex){
			return studentArray[index];
		}
		return null;
	}
	
	public boolean set(int index,Student student){
		if(index>=0 && index<nextIndex){
			studentArray[index]=student;
			return true;
		}
		return false;
	}
	
	public boolean set(Student student){
		int index=indexOf(student);
		return set(index,student);
	}
	
	public boolean remove(int index){
		if(index>=0 && index<nextIndex){
			for(int i=index;i<nextIndex-1;i++){
				studentArray[i]=studentArray[i+1];
			}
			nextIndex--;
			return true;
		}
		return false;
	}
	
	public boolean remove(Student student){
		int index=indexOf(student);
		return remove(index);
	}
	
	public boolean removeFirst(){
		return remove(0);
	}
	
	public boolean removeLast(){
		return remove(nextIndex-1);
	}
	
	public String toString(){
		String list="[";
		for(int i=0;i<nextIndex;i++){
			list+=studentArray[i]+",";
		}
		return nextIndex==0 ? "[empty]":list+"\b\b]";
	}
	
	public void clear(){
		studentArray=new Student[initCapacity];
		nextIndex=0;
	}
	
	public Student[] toArray(){
		Student[] tempStudentArray=new Student[studentArray.length];
		for(int i=0;i<nextIndex;i++){
			tempStudentArray[i]=studentArray[i];
		}
		return tempStudentArray;
	}
	
	public String genarateID(){
		int max=0;
		if(nextIndex==0){
			return "24110001";
		}
		for(int i=0;i<nextIndex;i++){
			int lastNo=Integer.parseInt((studentArray[i].getRegNo()).substring(7));
			if(max<lastNo){
				max=lastNo;
			}
		}
		max+=1;
		String lastNoString="24110";
		if(max<10){
			lastNoString+="00"+max;
		}else  if(max<100){
			lastNoString+="0"+max;
		}else{
			lastNoString+=""+max;
		}
		return lastNoString;
	}
	
	public boolean checkNIC(String nic){
		for(int i=0;i<nextIndex;i++){
			if((studentArray[i].getNIC()).equals(nic)){
				return true;
			}
		}
		return false;
	}
	
	public int checkIndexID(String regNo){
		for(int i=0;i<nextIndex;i++){
			if(studentArray[i].getRegNo().equals(regNo)){
				return i;
			}
		}
		return -1;
	}
	
	public boolean searchID(String regNo){
		for(int i=0;i<nextIndex;i++){
			if(studentArray[i].getRegNo().equals(regNo)){
				return true;
			}
		}
		return false;
	}
	
	public double generateGPA(double i){
		double gpa=0;
		if(i>=90 && i<=100){
			gpa=4.25;
		}else if(i>=80 && i<90){
			gpa=4.00;
		}else if(i>=75 && i<80){
			gpa=3.70;
		}else if(i>=70 && i<75){
			gpa=3.30;
		}else if(i>=65 && i<70){
			gpa=3.00;
		}else if(i>=60 && i<65){
			gpa=2.70;
		}else if(i>=55 && i<60){
			gpa=2.30;
		}else if(i>=50 && i<55){
			gpa=2.00;
		}else if(i>=45 && i<50){
			gpa=1.70;
		}else if(i>=40 && i<45){
			gpa=1.30;
		}else if(i>=30 && i<40){
			gpa=1.00;
		}else if(i>=20 && i<30){
			gpa=0.70;
		}
		return gpa;
	}
	
	public void sortArray(){
		for(int i=0;i<size()-1;i++){
			for(int j=0;j<size()-1;j++){
				if(studentArray[j].getName().compareTo(studentArray[j+1].getName())>0){
					Student temp=studentArray[j];
					studentArray[j]=studentArray[j+1];
					studentArray[j+1]=temp;
				}
			}
		}
	}
}

class MainForm extends JFrame{
	private JLabel lblTitle1;
	private JLabel lblTitle2;
	private JLabel lblTitle3;
	
	private JButton btnStudentMng;
	private JButton btnReportMng;
	private JButton btnExit;
	
	private StudentCollection studentCollection;
	
	MainForm(StudentCollection studentCollectionLocal){
		this.studentCollection=studentCollectionLocal;
		setSize(500,450);
		setTitle("iCET Student Management System - Main Page");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		
		JPanel titlePanel=new JPanel(new GridLayout(3,1));
		titlePanel.setBackground(Color.BLUE); 
		
		lblTitle1=new JLabel("iCET");
		lblTitle1.setFont(new Font("",1,30));
		lblTitle1.setHorizontalAlignment(JLabel.CENTER);
		titlePanel.add(lblTitle1);
		
		lblTitle2=new JLabel("Learning Management System");
		lblTitle2.setFont(new Font("",1,30));
		lblTitle2.setHorizontalAlignment(JLabel.CENTER);
		titlePanel.add(lblTitle2);
		
		lblTitle3=new JLabel("Choose an option from the menu below to get started");
		lblTitle3.setFont(new Font("",1,15));
		lblTitle3.setHorizontalAlignment(JLabel.CENTER);
		titlePanel.add(lblTitle3);
		
		add("North",titlePanel);
		
		JPanel buttonPanel=new JPanel(new GridLayout(3,1,20,10));

		btnStudentMng=new JButton("Student Management");
		btnStudentMng.setFont(new Font("",1,20));
		btnStudentMng.setBackground(Color.GREEN);
		btnStudentMng.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				dispose();
				StudentManagement a1=new StudentManagement(studentCollection);
				a1.setVisible(true);
			}
		});
		buttonPanel.add(btnStudentMng);
		
		btnReportMng=new JButton("Report Generator");
		btnReportMng.setFont(new Font("",1,20));
		btnReportMng.setBackground(Color.GREEN);
		btnReportMng.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				StudentReport b1=new StudentReport(studentCollection);
				b1.setVisible(true);
			}
		});
		buttonPanel.add(btnReportMng);
		
		btnExit=new JButton("Exit");
		btnExit.setFont(new Font("",1,20));
		btnExit.setBackground(Color.GREEN);
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				dispose();
			}
		});
		buttonPanel.add(btnExit);
			
		add("Center",buttonPanel);
	}
}

class StudentManagement extends JFrame{
	private  JLabel lblTitle1;
	private  JLabel lblTitle2;
	
	private JButton btnAddStudent;
	private JButton btnUpdateStudent;
	private JButton btnViewStudent;	
	private JButton btnDeleteStudent;
	private JButton btnBackToMain;
	
	private StudentCollection studentCollection;
	
	StudentManagement(StudentCollection studentCollectionLocal){
		this.studentCollection=studentCollectionLocal;
		setSize(500,450);
		setTitle("iCET Student Management Page");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		
		JPanel titlePanel=new JPanel(new GridLayout(2,1,1,1));
		titlePanel.setBackground(Color.BLUE); 
		
		lblTitle1=new JLabel("Student Management");
		lblTitle1.setFont(new Font("",1,30));
		lblTitle1.setHorizontalAlignment(JLabel.CENTER);
		titlePanel.add(lblTitle1);
		
		lblTitle2=new JLabel("Choose an option from the menu below to get Started");
		lblTitle2.setFont(new Font("",1,15));
		lblTitle2.setHorizontalAlignment(JLabel.CENTER);
		titlePanel.add(lblTitle2);
		
		add("North",titlePanel);
		
		JPanel buttonPanel=new JPanel(new GridLayout(5,1,40,10));
		
		btnAddStudent=new JButton("Add Student");
		btnAddStudent.setFont(new Font("",1,25));
		btnAddStudent.setBackground(Color.GREEN);
		btnAddStudent.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				AddStudent a1=new AddStudent(studentCollection);
				a1.setVisible(true);
			}
		});
		buttonPanel.add(btnAddStudent);

		btnUpdateStudent=new JButton("Update Student");
		btnUpdateStudent.setFont(new Font("",1,25));
		btnUpdateStudent.setBackground(Color.GREEN);
		btnUpdateStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				dispose();
				UpdateStudent b1=new UpdateStudent(studentCollection);
				b1.setVisible(true);
			}
		});
		buttonPanel.add(btnUpdateStudent);
		
		btnViewStudent=new JButton("View Student");
		btnViewStudent.setFont(new Font("",1,25));
		btnViewStudent.setBackground(Color.GREEN);
		btnViewStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				dispose();
				ViewStudent c1=new ViewStudent(studentCollection);
				c1.setVisible(true);
			}
		});
		buttonPanel.add(btnViewStudent);
		
		btnDeleteStudent=new JButton("Delete Student");
		btnDeleteStudent.setFont(new Font("",1,25));
		btnDeleteStudent.setBackground(Color.GREEN);
		btnDeleteStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				dispose();
				DeleteStudent d1=new DeleteStudent(studentCollection);
				d1.setVisible(true);
			}
		});
		buttonPanel.add(btnDeleteStudent);
		
		add("Center",buttonPanel);
		
		btnBackToMain=new JButton("<- Back To Main");
		btnBackToMain.setFont(new Font("",1,18));
		btnBackToMain.setBackground(Color.BLUE);
		btnBackToMain.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){ 
				dispose();
				MainForm m1=new MainForm(studentCollection);
				m1.setVisible(true); 
			} 
		});

		add("South",btnBackToMain);
		
	}
}

class AddStudent extends JFrame{
	private JLabel titleAdd;
	private JLabel lblNIC;
	private JLabel lblName;
	private JLabel lblPRF;
	private JLabel lblDBMS;
	private JLabel lblLecMode; 
	
	private JTextField txtNIC;
	private JTextField txtName;
	private JTextField txtPRF;
	private JTextField txtDBMS;
	private JTextField txtLecMode;
	
	private JButton btnAdd;
	private JButton btnCancel;
	
	private StudentCollection studentCollection;
	
	AddStudent(StudentCollection studentCollectionLocal){
		this.studentCollection=studentCollectionLocal;
		setSize(500,450);
		setTitle("Add Student");
		setLocationRelativeTo(null);
		
		titleAdd=new JLabel("Add Student");
		titleAdd.setFont(new Font("",1,35));
		titleAdd.setHorizontalAlignment(JLabel.CENTER);
		titleAdd.setBackground(Color.BLUE); 
		add("North",titleAdd);
		
		JPanel labelPanel=new JPanel(new GridLayout(5,2));
		
		lblNIC=new JLabel("NIC : ");
		lblNIC.setFont(new Font("",1,18));
		
		lblName=new JLabel("Name : ");
		lblName.setFont(new Font("",1,18));
		
		lblPRF=new JLabel("PRF Marks : ");
		lblPRF.setFont(new Font("",1,18));
		
		lblDBMS=new JLabel("DBMS Marks : ");
		lblDBMS.setFont(new Font("",1,18));
		
		lblLecMode=new JLabel("Lec Mode (PR-1/OR-0) : ");
		lblLecMode.setFont(new Font("",1,18));
		
		txtNIC=new JTextField(15);
		txtNIC.setFont(new Font("",1,18));
		
		txtName=new JTextField(15);
		txtName.setFont(new Font("",1,18));
		
		txtPRF=new JTextField(5);
		txtPRF.setFont(new Font("",1,18));
		
		txtDBMS=new JTextField(5);
		txtDBMS.setFont(new Font("",1,18));
		
		txtLecMode=new JTextField(5);
		txtLecMode.setFont(new Font("",1,18));
		
		labelPanel.add(lblNIC);
		labelPanel.add(txtNIC);
		labelPanel.add(lblName);
		labelPanel.add(txtName);
		labelPanel.add(lblPRF);
		labelPanel.add(txtPRF);
		labelPanel.add(lblDBMS);
		labelPanel.add(txtDBMS);
		labelPanel.add(lblLecMode);
		labelPanel.add(txtLecMode);
		
		add("Center",labelPanel);
		
		JPanel buttonAddPanel=new JPanel(new FlowLayout(FlowLayout.RIGHT));
			
		btnAdd=new JButton("Add Student");
		btnAdd.setFont(new Font("",1,18));
		btnAdd.setBackground(Color.BLUE);
		
		btnCancel=new JButton("Cancel");
		btnCancel.setFont(new Font("",1,18));
		btnCancel.setBackground(Color.BLUE);
		
		buttonAddPanel.add(btnAdd);
		buttonAddPanel.add(btnCancel);
		
		add("South",buttonAddPanel);
		
		btnAdd.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				String nic=txtNIC.getText();
				String name=txtName.getText();
				int prfMarks=Integer.parseInt(txtPRF.getText());
				int dbmsMarks=Integer.parseInt(txtDBMS.getText());
				int lecMode=Integer.parseInt(txtLecMode.getText());
				
				if(studentCollection.checkNIC(nic)){
					JOptionPane.showMessageDialog(null,"NIC all ready exsits...");
					return;
				}
				if(nic.length()!=12){
					JOptionPane.showMessageDialog(null,"NIC is not valid...");
					return;
				}
				if(prfMarks<0 || prfMarks>100){
					JOptionPane.showMessageDialog(null,"PRF Mark is not valid...");
					return;
				}
				if(dbmsMarks<0 || dbmsMarks>100){
					JOptionPane.showMessageDialog(null,"DBMS Mark is not valid...");
					return;
				}
				String registerNo="";
				if(lecMode==1){
					registerNo+="PR"+studentCollection.genarateID();
				}else if(lecMode==0){
					registerNo+="OR"+studentCollection.genarateID();
				}
				
				Student student=new Student(registerNo,name,nic,prfMarks,dbmsMarks);
				
				studentCollection.add(student);
				
				try{
					FileWriter fw=new FileWriter("Student.txt",true);
					fw.write(registerNo+","+name+","+nic+","+prfMarks+","+dbmsMarks+"\n");
					fw.close();
				}catch(IOException ex){
					
				}
				JOptionPane.showMessageDialog(null,"Successfully Register No is "+registerNo);
				
				txtNIC.setText("");
				txtName.setText("");
				txtPRF.setText("");
				txtDBMS.setText("");
				txtLecMode.setText("");
			}
		});
		
		btnCancel.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				dispose();
				StudentManagement s1=new StudentManagement(studentCollection);
				s1.setVisible(true);
			}
		});
	}
}

class UpdateStudent extends JFrame{
	private JLabel titleUpdate;
	private JLabel nicLbl;
	private JLabel nameLbl;
	private JLabel prfLbl;
	private JLabel dbmsLbl;
	
	private JTextField regNoTxt;
	private JTextField nicTxt;
	private JTextField nameTxt;
	private JTextField prfTxt;
	private JTextField dbmsTxt;
	
	private JButton searchBtn;
	private JButton updateBtn;
	private JButton cancelBtn;
	
	private StudentCollection studentCollection;
	
	UpdateStudent(StudentCollection studentCollection){
		this.studentCollection=studentCollection;
		setSize(500,450);
		setTitle("Update Student");
		setLocationRelativeTo(null);
		
		titleUpdate=new JLabel("Update Student");
		titleUpdate.setFont(new Font("",1,35));
		titleUpdate.setHorizontalAlignment(JLabel.CENTER);
		titleUpdate.setBackground(Color.BLUE); 
		add("North",titleUpdate);
		
		JPanel updatePanel=new JPanel(new GridLayout(5,2,10,10));
		
		regNoTxt=new JTextField();
		regNoTxt.setFont(new Font("",1,18));
		
		searchBtn=new JButton("Search");
		searchBtn.setFont(new Font("",1,18));
		searchBtn.setBackground(Color.BLUE);
		
		nicLbl=new JLabel("NIC : ");
		nicLbl.setFont(new Font("",1,18));
		
		nicTxt=new JTextField();
		nicTxt.setFont(new Font("",1,18));
		
		nameLbl=new JLabel("Name : ");
		nameLbl.setFont(new Font("",1,18));
		
		nameTxt=new JTextField();
		nameTxt.setFont(new Font("",1,18));
		
		prfLbl=new JLabel("PRF Marks : ");
		prfLbl.setFont(new Font("",1,18));
		
		prfTxt=new JTextField();
		prfTxt.setFont(new Font("",1,18));
		
		dbmsLbl=new JLabel("DBMS Marks : ");
		dbmsLbl.setFont(new Font("",1,18));
		
		dbmsTxt=new JTextField();
		dbmsTxt.setFont(new Font("",1,18));
		
		updatePanel.add(regNoTxt);
		updatePanel.add(searchBtn);
		updatePanel.add(nicLbl);
		updatePanel.add(nicTxt);
		updatePanel.add(nameLbl);
		updatePanel.add(nameTxt);
		updatePanel.add(prfLbl);
		updatePanel.add(prfTxt);
		updatePanel.add(dbmsLbl);
		updatePanel.add(dbmsTxt);
		
		add("Center",updatePanel);
		
		JPanel buttonUpdatePanel=new JPanel(new FlowLayout(FlowLayout.RIGHT));
		
		updateBtn=new JButton("Update Student");
		updateBtn.setFont(new Font("",1,18));
		updateBtn.setBackground(Color.BLUE);
		
		cancelBtn=new JButton("Cancel");
		cancelBtn.setFont(new Font("",1,18));
		cancelBtn.setBackground(Color.BLUE);
		
		buttonUpdatePanel.add(updateBtn);
		buttonUpdatePanel.add(cancelBtn);
		
		add("South",buttonUpdatePanel);
		
		searchBtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				String id=regNoTxt.getText();
				if(!studentCollection.searchID(id)){
					JOptionPane.showMessageDialog(null,"Register No is not exsits...");
					return;
				}
				int index=studentCollection.checkIndexID(id);
				System.out.println("index");
				String nic=studentCollection.get(index).getNIC();
				nicTxt.setText(nic);
				String name=studentCollection.get(index).getName();
				nameTxt.setText(name);
				int prfMark=studentCollection.get(index).getPRFMarks();
				prfTxt.setText(Integer.toString(prfMark));
				int dbmsMark=studentCollection.get(index).getDBMSMarks();
				dbmsTxt.setText(Integer.toString(dbmsMark));
			}
		});
		
		updateBtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				String id=regNoTxt.getText();
				String nic=nicTxt.getText();
				String name=nameTxt.getText();
				int prfMark=Integer.parseInt(prfTxt.getText());
				int dbmsMark=Integer.parseInt(dbmsTxt.getText());
				
				File studentFile=new File("Student.txt");
				try{
					FileWriter fw1=new FileWriter(studentFile);
					fw1.close();
					studentFile.delete();
					FileWriter fw=new FileWriter(studentFile);
					
					for(int i=0;i<studentCollection.size();i++){
						String id1=studentCollection.get(i).getRegNo();
						String name1=studentCollection.get(i).getName();
						String nic1=studentCollection.get(i).getNIC();
						String prfMark1=Integer.toString(studentCollection.get(i).getPRFMarks());
						String dbmsMark1=Integer.toString(studentCollection.get(i).getDBMSMarks());
						
						fw.write(id1+","+name1+","+nic1+","+prfMark1+","+dbmsMark1+"\n");
						
						fw.close();
					}
				}catch(IOException ex){
					
				}
				JOptionPane.showMessageDialog(null,"Update successfully...");
				
				regNoTxt.setText("");
				nicTxt.setText("");
				nameTxt.setText("");
				prfTxt.setText("");
				dbmsTxt.setText("");
			}
		});
		
		cancelBtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				dispose();
				StudentManagement s1=new StudentManagement(studentCollection);
				s1.setVisible(true);
			}
		});					
	}
}

class ViewStudent extends JFrame{
	private JLabel titleView;
	private JLabel lblStuNIC;
	private JLabel lblStuName;
	private JLabel lblStuPRF;
	private JLabel lblStuDBMS;
	
	private JTextField txtStuRegNo;
	private JTextField txtStuNIC;
	private JTextField txtStuName;
	private JTextField txtStuPRF;
	private JTextField txtStuDBMS;
	
	private JButton viewBtn;
	private JButton vCancelBtn;
	
	private StudentCollection studentCollection;
	
	ViewStudent(StudentCollection studentCollectionLocal){
		this.studentCollection=studentCollectionLocal;
		setSize(500,450);
		setTitle("View Student");
		setLocationRelativeTo(null);
		
		titleView=new JLabel("View Student");
		titleView.setFont(new Font("",1,35));
		titleView.setHorizontalAlignment(JLabel.CENTER);
		titleView.setBackground(Color.BLUE); 
		add("North",titleView);
	
		JPanel viewPanel=new JPanel(new GridLayout(5,2,10,10));
		
		txtStuRegNo=new JTextField();
		txtStuRegNo.setFont(new Font("",1,18));
		
		viewBtn=new JButton("Search");
		viewBtn.setFont(new Font("",1,18));
		viewBtn.setBackground(Color.BLUE);
		
		lblStuNIC=new JLabel("NIC : ");
		lblStuNIC.setFont(new Font("",1,18));
		
		txtStuNIC=new JTextField();
		txtStuNIC.setFont(new Font("",1,18));
		
		lblStuName=new JLabel("Name : ");
		lblStuName.setFont(new Font("",1,18));
		
		txtStuName=new JTextField();
		txtStuName.setFont(new Font("",1,18));
		
		lblStuPRF=new JLabel("PRF Marks : ");
		lblStuPRF.setFont(new Font("",1,18));
		
		txtStuPRF=new JTextField();
		txtStuPRF.setFont(new Font("",1,18));
		
		lblStuDBMS=new JLabel("DBMS Marks : ");
		lblStuDBMS.setFont(new Font("",1,18));
		
		txtStuDBMS=new JTextField();
		txtStuDBMS.setFont(new Font("",1,18));
		
		viewPanel.add(txtStuRegNo);
		viewPanel.add(viewBtn);
		viewPanel.add(lblStuNIC);
		viewPanel.add(txtStuNIC);
		viewPanel.add(lblStuName);
		viewPanel.add(txtStuName);
		viewPanel.add(lblStuPRF);
		viewPanel.add(txtStuPRF);
		viewPanel.add(lblStuDBMS);
		viewPanel.add(txtStuDBMS);
		
		add("Center",viewPanel);
		
		vCancelBtn=new JButton("Cancel");
		vCancelBtn.setFont(new Font("",1,18));
		vCancelBtn.setBackground(Color.BLUE);
		add("South",vCancelBtn);
		
		viewBtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				String regNo=txtStuRegNo.getText();
				if(!studentCollection.searchID(regNo)){
					JOptionPane.showMessageDialog(null,"Register No is not exsits...");
					return;
				}
				int index=studentCollection.checkIndexID(regNo);
				System.out.println(index);
				String name=studentCollection.get(index).getName();
				txtStuName.setText(name);
				String nic=studentCollection.get(index).getNIC();
				txtStuNIC.setText(nic);
				int prfMark=studentCollection.get(index).getPRFMarks();
				txtStuPRF.setText(Integer.toString(prfMark));
				int dbmsMark=studentCollection.get(index).getDBMSMarks();
				txtStuDBMS.setText(Integer.toString(dbmsMark));				
			}
		});
		
		vCancelBtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				dispose();
				StudentManagement s1=new StudentManagement(studentCollection);
				s1.setVisible(true);
			}
		});
	}
}

class DeleteStudent extends JFrame{
	private JLabel titleDelete;
	private JLabel stuNICLbl;
	private JLabel stuNameLbl;
	private JLabel stuPRFMarksLbl;
	private JLabel stuDBMSMarksLbl;
	
	private JTextField stuRegNoTxt;
	private JTextField stuNICTxt;
	private JTextField stuNameTxt;
	private JTextField stuPRFMarksTxt;
	private JTextField stuDBMSMarksTxt;
	
	private JButton dSearchBtn;
	private JButton deleteBtn;
	private JButton dCancelBtn;
	
	private StudentCollection studentCollection;
	
	DeleteStudent(StudentCollection studentCollectionLocal){
		this.studentCollection=studentCollectionLocal;
		setSize(500,450);
		setTitle("Delete Student");
		setLocationRelativeTo(null);
		
		titleDelete=new JLabel("View Student");
		titleDelete.setFont(new Font("",1,35));
		titleDelete.setHorizontalAlignment(JLabel.CENTER);
		titleDelete.setBackground(Color.BLUE); 
		add("North",titleDelete);
		
		JPanel deletePanel=new JPanel(new GridLayout(5,2,10,10));
		
		stuRegNoTxt=new JTextField();
		stuRegNoTxt.setFont(new Font("",1,18));
		
		dSearchBtn=new JButton("Search");
		dSearchBtn.setFont(new Font("",1,18));
		dSearchBtn.setBackground(Color.BLUE);
		
		stuNICLbl=new JLabel("NIC : ");
		stuNICLbl.setFont(new Font("",1,18));
		
		stuNICTxt=new JTextField();
		stuNICTxt.setFont(new Font("",1,18));
		
		stuNameLbl=new JLabel("Name : ");
		stuNameLbl.setFont(new Font("",1,18));
		
		stuNameTxt=new JTextField();
		stuNameTxt.setFont(new Font("",1,18));
		
		stuPRFMarksLbl=new JLabel("PRF Marks : ");
		stuPRFMarksLbl.setFont(new Font("",1,18));
		
		stuPRFMarksTxt=new JTextField();
		stuPRFMarksTxt.setFont(new Font("",1,18));
		
		stuDBMSMarksLbl=new JLabel("DBMS Marks : ");
		stuDBMSMarksLbl.setFont(new Font("",1,18));
		
		stuDBMSMarksTxt=new JTextField();
		stuDBMSMarksTxt.setFont(new Font("",1,18));
		
		deletePanel.add(stuRegNoTxt);
		deletePanel.add(dSearchBtn);
		deletePanel.add(stuNICLbl);
		deletePanel.add(stuNICTxt);
		deletePanel.add(stuNameLbl);
		deletePanel.add(stuNameTxt);
		deletePanel.add(stuPRFMarksLbl);
		deletePanel.add(stuPRFMarksTxt);
		deletePanel.add(stuDBMSMarksLbl);
		deletePanel.add(stuDBMSMarksTxt);
		
		add("Center",deletePanel);
		
		JPanel deleteButton=new JPanel(new FlowLayout(FlowLayout.RIGHT));
		
		deleteBtn=new JButton("Delete Student");
		deleteBtn.setFont(new Font("",1,18));
		deleteBtn.setBackground(Color.BLUE);
		
		dCancelBtn=new JButton("Cancel");
		dCancelBtn.setFont(new Font("",1,18));
		dCancelBtn.setBackground(Color.BLUE);
		
		deleteButton.add(deleteBtn);
		deleteButton.add(dCancelBtn);
		
		add("South",deleteButton);
		
		dSearchBtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				String regNo=stuRegNoTxt.getText();
				if(!studentCollection.searchID(regNo)){
					JOptionPane.showMessageDialog(null,"Register No is not exsits...");
					return;
				}
				int index=studentCollection.checkIndexID(regNo);
				System.out.println(index);
				String name=studentCollection.get(index).getName();
				stuNameTxt.setText(name);
				String nic=studentCollection.get(index).getNIC();
				stuNICTxt.setText(nic);
				int prfMark=studentCollection.get(index).getPRFMarks();
				stuPRFMarksTxt.setText(Integer.toString(prfMark));
				int dbmsMark=studentCollection.get(index).getDBMSMarks();
				stuDBMSMarksTxt.setText(Integer.toString(dbmsMark));
			}
		});
		
		deleteBtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				String stuRegNo=stuRegNoTxt.getText();
				int index=studentCollection.checkIndexID(stuRegNo);
				studentCollection.remove(index);
				File studentFile=new File("Student.txt");
				try{
					FileWriter fw1=new FileWriter(studentFile);
					fw1.close();
					studentFile.delete();
					FileWriter fw=new FileWriter(studentFile);
					for(int i=0;i<studentCollection.size();i++){
						String id=studentCollection.get(i).getRegNo();
						String name=studentCollection.get(i).getName();
						String nic=studentCollection.get(i).getNIC();
						String prf=Integer.toString(studentCollection.get(i).getPRFMarks());
						String dbms=Integer.toString(studentCollection.get(i).getDBMSMarks());
						
						fw.write(id+","+name+","+nic+","+prf+","+dbms+"\n");
					}
					fw.close();
				}catch(IOException ex){
					
				}
				JOptionPane.showMessageDialog(null,"Delete Successfully...");
				
				stuRegNoTxt.setText("");
				stuNICTxt.setText("");
				stuNameTxt.setText("");
				stuPRFMarksTxt.setText("");
				stuDBMSMarksTxt.setText("");
			}
		});
		
		dCancelBtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				dispose();
				StudentManagement s1=new StudentManagement(studentCollection);
				s1.setVisible(true);
			}
		});
	}
}

class StudentReport extends JFrame{
	private JLabel reportTitle;
	private JButton btnBack;
	private DefaultTableModel dtm;
	private JTable tblStuDetails;
	
	private StudentCollection studentCollection;
	
	StudentReport(StudentCollection studentCollectionLocal){
		this.studentCollection=studentCollectionLocal;
		setSize(500,450);
		setTitle("Student Report");
		setLocationRelativeTo(null);
		
		reportTitle=new JLabel("Student Report");
		reportTitle.setFont(new Font("",1,35));
		reportTitle.setHorizontalAlignment(JLabel.CENTER);
		reportTitle.setBackground(Color.BLUE); 
		add("North",reportTitle);
		
		btnBack=new JButton("Back");
		btnBack.setFont(new Font("",1,18));
		btnBack.setBackground(Color.BLUE);
		add("South",btnBack);
		
		studentCollection.sortArray();
		
		String[] tableTitles={"No","Student RegNo","Name","NIC","PRF Marks","DBMS Marks","GPA"};
		dtm=new DefaultTableModel(tableTitles,0);
		
		for(int i=0;i<studentCollection.size();i++){
			double gpaPRF=studentCollection.get(i).getPRFMarks();
			double gpaDBMS=studentCollection.get(i).getDBMSMarks();
			double gpaValue=(studentCollection.generateGPA(gpaPRF)+studentCollection.generateGPA(gpaDBMS))/2;
			
			String[] rowDetails={i+1+"",studentCollection.get(i).getRegNo(),studentCollection.get(i).getName(),studentCollection.get(i).getNIC(),studentCollection.get(i).getPRFMarks()+"",studentCollection.get(i).getDBMSMarks()+"",gpaValue+""};
			dtm.addRow(rowDetails);
		}
		
		btnBack.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
				MainForm s1=new MainForm(studentCollection);
				s1.setVisible(true);
			}
		});
		
		tblStuDetails=new JTable(dtm);
		JScrollPane tablePane=new JScrollPane(tblStuDetails);
		add("Center",tablePane);
	}
}

class Demo{
	public static void main(String args[])throws IOException{
		StudentCollection stu=new StudentCollection(100,0.25);
		
		MainForm s1=new MainForm(stu);
		s1.setVisible(true);
		
		File studentFile=new File("Student.txt");
		
		Scanner input=new Scanner(studentFile);
		while(input.hasNext()){
			String line=input.nextLine();
			String rowData[]=line.split(",");
			String regNo=rowData[0];
			String name=rowData[1];
			String nic=rowData[2];
			int prfMarks=Integer.parseInt(rowData[3]);
			int dbmsMarks=Integer.parseInt(rowData[4]);
			
			stu.add(new Student(regNo,name,nic,prfMarks,dbmsMarks));
			System.out.println(line);
		}
	}
}
