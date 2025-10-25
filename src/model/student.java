/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author 2211510280 - Firdhan Happyanda
 */

public class student {
    private int id;
    private String xnama;
    private String xjrs;
    private String xaddr;
    private String xtelp;

    // Constructor
    public student() {}

    public student(int id, String xnama, String xjrs, String xaddr, String xtelp) {
        this.id = id;
        this.xnama = xnama;
        this.xjrs = xjrs;
        this.xaddr = xaddr;
        this.xtelp = xtelp;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return xnama; }
    public void setName(String xnama) { this.xnama = xnama; }

    public String getJrs() { return xjrs; }
    public void setJrs(String xjrs) { this.xjrs = xjrs; }

    public String getAddr() { return xaddr; }
    public void setAddr(String xaddr) { this.xaddr = xaddr; }
    
    public String getTelp() { return xtelp; }
    public void setTelp(String xtelp) { this.xtelp = xtelp; }
}

