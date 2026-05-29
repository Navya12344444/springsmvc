package Controller;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Column;

@Entity
public class Student {
	@Id
	private int s_id;
	@Column
	private String s_name;


	public int getS_id() {
		return s_id;
	}

	public void setS_id(int s_id) {
		this.s_id = s_id;
	}

	public String getS_name() {
		return s_name;
	}

	public void setS_name(String s_name) {
		this.s_name = s_name;
	}
	@ManyToOne
	Trainer t1;
	public Trainer getT1() {
		return t1;
	}
	public void setT1(Trainer t1) {
		this.t1=t1;

	}
}