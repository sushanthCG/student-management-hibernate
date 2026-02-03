package com.kodnest.MentorProject;

import java.util.Objects;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
@Entity
public class mentor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	@Column
	String name;
	@Column
	String gender;
	@Column
	String subject;
	@Column
	String phonenumber;
	@Column
	String emailid;
	@Column
	int experience;
	@Column
	String qualification;
	@Column
	int noofbatches;
	@Column
	String address;
	@Column
	String maritalstatus;
	public mentor() {
		super();
	}
	
	public mentor(String name, String gender, String subject, String phonenumber, String emailid, int experience,
			String qualification, int noofbatches, String address, String maritalstatus) {
		super();
		this.name = name;
		this.gender = gender;
		this.subject = subject;
		this.phonenumber = phonenumber;
		this.emailid = emailid;
		this.experience = experience;
		this.qualification = qualification;
		this.noofbatches = noofbatches;
		this.address = address;
		this.maritalstatus = maritalstatus;
	}

	public mentor(int id, String name, String gender, String subject, String phonenumber, String emailid,
			int experience, String qualification, int noofbatches, String address, String maritalstatus) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.subject = subject;
		this.phonenumber = phonenumber;
		this.emailid = emailid;
		this.experience = experience;
		this.qualification = qualification;
		this.noofbatches = noofbatches;
		this.address = address;
		this.maritalstatus = maritalstatus;
	}
	

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getPhonenumber() {
		return phonenumber;
	}

	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
	}

	public String getEmailid() {
		return emailid;
	}

	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public int getNoofbatches() {
		return noofbatches;
	}

	public void setNoofbatches(int noofbatches) {
		this.noofbatches = noofbatches;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getMaritalstatus() {
		return maritalstatus;
	}

	public void setMaritalstatus(String maritalstatus) {
		this.maritalstatus = maritalstatus;
	}

	@Override
	public String toString() {
		return "mentor [id=" + id + ", name=" + name + ", gender=" + gender + ", subject=" + subject + ", phonenumber="
				+ phonenumber + ", emailid=" + emailid + ", experience=" + experience + ", qualification="
				+ qualification + ", noofbatches=" + noofbatches + ", address=" + address + ", maritalstatus="
				+ maritalstatus + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(address, emailid, experience, gender, id, maritalstatus, name, noofbatches, phonenumber,
				qualification, subject);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		mentor other = (mentor) obj;
		return Objects.equals(address, other.address) && Objects.equals(emailid, other.emailid)
				&& experience == other.experience && Objects.equals(gender, other.gender) && id == other.id
				&& maritalstatus == other.maritalstatus && Objects.equals(name, other.name)
				&& noofbatches == other.noofbatches && Objects.equals(phonenumber, other.phonenumber)
				&& Objects.equals(qualification, other.qualification) && Objects.equals(subject, other.subject);
	}
	
	
	

}
