package baitapcuoiki;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy_Sach 
{
	private static final String FILE_NAME = "SACH.TXT";

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		DSSach ds = new DSSach();
		int chon = -1;

		do 
		{
			System.out.println("\n=====QUAN LY SACH THU VIEN=====");
			System.out.println("1. Them sach giao khoa");
			System.out.println("2. Them sach tham khao");
			System.out.println("3. Hien thi danh sach sach");
			System.out.println("4. Tim kiem sach theo ma");
			System.out.println("5. Xoa sach theo ma");
			System.out.println("6. Cap nhat sach theo ma");
			System.out.println("7. Thong ke tong tien (SGK, STK, Tat ca) & TB don gia STK");
			System.out.println("8. Thong ke so luong theo loai");
			System.out.println("9. Xuat sach giao khoa theo NXB");
			System.out.println("10. Ghi file SACH.TXT");
			System.out.println("11. Doc file SACH.TXT");
			System.out.println("0. Thoat");
			System.out.print("Chon: ");

			try {
				chon = Integer.parseInt(scanner.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("> Vui long nhap so nguyen.");
				continue;
			}

			try 
			{
				switch (chon) 
				{
					case 1:
					case 2: {
						boolean laSgk = (chon == 1);
						System.out.print("Ma sach: ");
						String ma = scanner.nextLine().trim();
						System.out.print("Ten sach: ");
						String ten = scanner.nextLine().trim();
						System.out.print("Nha xuat ban: ");
						String nxb = scanner.nextLine().trim();
						System.out.print("Ngay nhap (dd/mm/yyyy): ");
						String ngay = scanner.nextLine().trim();
						System.out.print("Nam xuat ban: ");
						int nam = Integer.parseInt(scanner.nextLine().trim());
						System.out.print("Don gia: ");
						double gia = Double.parseDouble(scanner.nextLine().trim());
						System.out.print("So luong: ");
						int sl = Integer.parseInt(scanner.nextLine().trim());

						if (laSgk) {
							System.out.print("Tinh trang (Moi/Cu): ");
							String tt = scanner.nextLine().trim();
							ds.themSach(ma, ten, nxb, ngay, nam, gia, sl, tt);
						} else {
							System.out.print("Thue: ");
							double thue = Double.parseDouble(scanner.nextLine().trim());
							ds.themSach(ma, ten, nxb, ngay, nam, gia, sl, thue);
						}
						System.out.println("> Them sach thanh cong.");
						break;
					}
					case 3: {
						if (ds.getDanhSach().isEmpty()) {
							System.out.println("> Danh sach trong.");
						} else {
							for (Sach s : ds.getDanhSach()) {
								System.out.println(s.toString());
							}
						}
						break;
					}
					case 4: {
						System.out.print("Nhap ma sach can tim: ");
						String ma = scanner.nextLine();
						Sach s = ds.timKiemSach(ma);
						System.out.println(s.toString());
						break;
					}
					case 5: {
						System.out.print("Nhap ma sach can xoa: ");
						String ma = scanner.nextLine();
						ds.xoaSach(ma);
						System.out.println("> Da xoa sach.");
						break;
					}
					case 6: {
						System.out.print("Nhap ma sach can cap nhat: ");
						String ma = scanner.nextLine().trim();
						Sach cu = ds.timKiemSach(ma);
						System.out.print("Ten sach moi: ");
						String ten = scanner.nextLine().trim();
						System.out.print("Nha xuat ban moi: ");
						String nxb = scanner.nextLine().trim();
						System.out.print("Ngay nhap moi: ");
						String ngay = scanner.nextLine().trim();
						System.out.print("Nam xuat ban moi: ");
						int nam = Integer.parseInt(scanner.nextLine().trim());
						System.out.print("Don gia moi: ");
						double gia = Double.parseDouble(scanner.nextLine().trim());
						System.out.print("So luong moi: ");
						int sl = Integer.parseInt(scanner.nextLine().trim());

						if (cu instanceof SachGiaoKhoa) {
							System.out.print("Tinh trang moi (Moi/Cu): ");
							String tt = scanner.nextLine().trim();
							ds.capNhatSach(ma, ten, nxb, ngay, nam, gia, sl, tt, null);
						} else {
							System.out.print("Thue moi: ");
							double thue = Double.parseDouble(scanner.nextLine().trim());
							ds.capNhatSach(ma, ten, nxb, ngay, nam, gia, sl, null, thue);
						}
						System.out.println("> Cap nhat thanh cong.");
						break;
					}
					case 7: {
						System.out.println("Tong tien SGK: " + ds.tongTienSachGiaoKhoa());
						System.out.println("Tong tien STK: " + ds.tongTienSachThamKhao());
						System.out.println("Tong tien tat ca sach: " + ds.tongTienTatCa());
						System.out.println("Trung binh don gia STK: " + ds.trungBinhDonGiaSachThamKhao());
						break;
					}
					case 8: {
						ds.thongKeSoLuong();
						break;
					}
					case 9: {
						System.out.print("Nhap ten NXB: ");
						String nxb = scanner.nextLine();
						ArrayList<SachGiaoKhoa> kq = ds.laySachGiaoKhoaTheoNXB(nxb);
						if (kq.isEmpty()) {
							System.out.println("> Khong co sach giao khoa nao thuoc NXB nay.");
						} else {
							for (SachGiaoKhoa sgk : kq) {
								System.out.println(sgk.toString());
							}
						}
						break;
					}
					case 10: {
						ds.ghiFile(FILE_NAME);
						System.out.println("> Da ghi file " + FILE_NAME);
						break;
					}
					case 11: {
						int dongLoi = ds.docFile(FILE_NAME);
						System.out.println("> Da doc file " + FILE_NAME + " (so dong loi bo qua: " + dongLoi + ")");
						break;
					}
					case 0: {
						System.out.println("> Thoat chuong trinh.");
						break;
					}
					default: {
						System.out.println("> Lua chon khong hop le.");
					}
					
				} //het switch
				
				
			} catch (IllegalArgumentException | BookNotFoundException | IOException e) {
				System.out.println("> Loi: " + e.getMessage());	//het try
			}
			
			
		} while (chon != 0); //het do while

		scanner.close();
	}
} //end