package com.encap;

public class Mahasiswa {
	private String nama;
	private double ipk;
	private String NIM;
	
	public Mahasiswa(String nama, double d, String NIM) {
		this.nama = nama;
		this.ipk = d;
		this.NIM = NIM;
	}

	public String getNama() {
		return nama;
	}

	public void setNama(String nama) {
		this.nama = nama;
	}

	public double getIpk() {
		return ipk;
	}

	public void setIpk(Float ipk) {
		if (ipk > 0) {
			this.ipk = ipk;
		} else {
			System.out.println("Tidak valid!");
		}
	}

	public String getNIM() {
		return NIM;
	}

	public void setNIM(String nIM) {
		NIM = nIM;
	}
	
	
	
}
