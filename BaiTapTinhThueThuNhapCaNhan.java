package baitapbuoi8;

import java.util.Scanner;

public class BaiTapTinhThueThuNhapCaNhan {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập Họ tên");
		String hoTen = scanner.nextLine();
		System.out.println("Nhập tổng thu nhập năm (triệu)");
		double tongThuNhapNam = scanner.nextDouble();
		System.out.println("Nhập số người phụ thuộc");
		int soNguoiPhuThuoc = scanner.nextInt();
		double thuNhapChiuThue = tongThuNhapNam - 4 - soNguoiPhuThuoc*1.6;
		if(thuNhapChiuThue <= 0) System.out.println(hoTen + " không phải trả thuế thu nhập cá nhân");
		else if(thuNhapChiuThue > 0 && thuNhapChiuThue <= 60) System.out.println(hoTen + " phải trả thuế thu nhập cá nhân là: " + thuNhapChiuThue*5/100 + " triệu");
		else if(thuNhapChiuThue > 60 && thuNhapChiuThue <= 120) System.out.println(hoTen + " phải trả thuế thu nhập cá nhân là: " + thuNhapChiuThue*10/100 + " triệu");
		else if(thuNhapChiuThue > 120 && thuNhapChiuThue <= 210) System.out.println(hoTen + " phải trả thuế thu nhập cá nhân là: " + thuNhapChiuThue*15/100 + " triệu");
		else if(thuNhapChiuThue > 210 && thuNhapChiuThue <= 384) System.out.println(hoTen + " phải trả thuế thu nhập cá nhân là: " + thuNhapChiuThue*20/100 + " triệu");
		else if(thuNhapChiuThue > 384 && thuNhapChiuThue <= 624) System.out.println(hoTen + " phải trả thuế thu nhập cá nhân là: " + thuNhapChiuThue*25/100 + " triệu");
		else if(thuNhapChiuThue > 624 && thuNhapChiuThue <= 960) System.out.println(hoTen + " phải trả thuế thu nhập cá nhân là: " + thuNhapChiuThue*30/100 + " triệu");
		else System.out.println(hoTen + " phải trả thuế thu nhập cá nhân là: " + thuNhapChiuThue*35/100 + " triệu");
		
	}
}
