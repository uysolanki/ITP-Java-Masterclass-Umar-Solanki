package com.itp.shopping.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
@Builder
public class Rating {

		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private int rid;
	 	private double rate;
	    private int count;
	    
	    public Rating(double rate,int count)
	    {
	    	this.rate=rate;
	    	this.count=count;
	    }
}
