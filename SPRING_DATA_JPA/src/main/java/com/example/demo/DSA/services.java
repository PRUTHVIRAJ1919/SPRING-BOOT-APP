package com.example.demo.DSA;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.Repository.emp_repo;
import org.springframework.stereotype.Service;

@Service
public class services {

   
	
	private Node node;
	private  class Node{
		
		  private int data;
		  private Node next;
		  
		  public Node(int data) {
			  this.data=data;
			  this.next=null;
		  }
		 
	}
	
	public void insertNode(int data) {
		Node obj=new Node(data);
		if(node==null) {
			node=obj;
		}else {
			obj.next=node;
			node=obj;
		}
	}
	
	
	
	public List<Integer> getList(){
		List<Integer> list=new ArrayList<>();
		Node current=node;
		while(current!=null) {
			
			list.add(current.data);
			current=current.next;
		}
		return list;
	}
	
	public Node delete(int position) {
		Node current=node;
		if(position==1) {
		 node=node.next;
		 return current;
		}
		
		int count=1;
		while(position-1>count) {
			current=current.next;
			count++;
		}
		
		Node temp=current.next;
		current.next=temp.next;
		return temp;
	}
	
	
}
