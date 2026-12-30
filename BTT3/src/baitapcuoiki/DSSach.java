package baitapcuoiki;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;







public class DSSach 
{
	private final ArrayList<Sach> danhSach = new ArrayList<>();

	public void themSach(Sach s) 
	{
		if (s == null) {
			throw new IllegalArgumentException("Doi tuong sach khong duoc null.");
		}
		for (Sach item : danhSach) {
			if (item.getMaSach().equalsIgnoreCase(s.getMaSach())) {
				throw new IllegalArgumentException("Ma sach da ton tai: " + s.getMaSach());
			}
		}
		danhSach.add(s);
	}

	
	public void themSach(String ma, String ten, String nxb, String ngay, int nam,
						 double gia, int sl, String tinhTrang) {
		themSach(new SachGiaoKhoa(ma, ten, nxb, ngay, nam, gia, sl, tinhTrang));
	}

	public void themSach(String ma, String ten, String nxb, String ngay, int nam,
						 double gia, int sl, double thue) {
		themSach(new SachThamKhao(ma, ten, nxb, ngay, nam, gia, sl, thue));
	}

	public List<Sach> getDanhSach() {
		return danhSach;
	}

	public Sach timKiemSach(String maSach) throws BookNotFoundException 
	{
		if (maSach == null || maSach.trim().isEmpty()) {
			throw new IllegalArgumentException("Ma sach tim kiem khong hop le.");
		}
		for (Sach s : danhSach) {
			if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
				return s;
			}
		}
		throw new BookNotFoundException("Khong tim thay sach co ma: " + maSach);
	}

	public void xoaSach(String maSach) throws BookNotFoundException {
		Sach s = timKiemSach(maSach);
		danhSach.remove(s);
	}

	public void capNhatSach(String maSach, String tenSach, String nhaXuatBan, String ngayNhap,
							int namXuatBan, double donGia, int soLuong, String tinhTrangMoi, Double thueMoi)
							throws BookNotFoundException 
	{
		Sach s = timKiemSach(maSach);
		s.setTenSach(tenSach);
		s.setNhaXuatBan(nhaXuatBan);
		s.setNgayNhap(ngayNhap);
		s.setNamXuatBan(namXuatBan);
		s.setDonGia(donGia);
		s.setSoLuong(soLuong);

		if (s instanceof SachGiaoKhoa && tinhTrangMoi != null) {
			((SachGiaoKhoa) s).setTinhTrang(tinhTrangMoi);
		} else if (s instanceof SachThamKhao && thueMoi != null) {
			((SachThamKhao) s).setThue(thueMoi);
		}
	}

	public double tongTienSachGiaoKhoa() 
	{
		double tong = 0;
		for (Sach s : danhSach) {
			if (s instanceof SachGiaoKhoa) {
				tong += s.tinhThanhTien();
			}
		}
		return tong;
	}

	public double tongTienSachThamKhao() 
	{
		double tong = 0;
		for (Sach s : danhSach) {
			if (s instanceof SachThamKhao) {
				tong += s.tinhThanhTien();
			}
		}
		return tong;
	}

	public double tongTienTatCa() 
	{
		double tong = 0;
		for (Sach s : danhSach) {
			tong += s.tinhThanhTien();
		}
		return tong;
	}

	public double trungBinhDonGiaSachThamKhao() 
	{
		double tong = 0;
		int dem = 0;
		for (Sach s : danhSach) {
			if (s instanceof SachThamKhao) {
				tong += s.getDonGia();
				dem++;
			}
		}
		return dem == 0 ? 0 : tong / dem;
	}

	public ArrayList<SachGiaoKhoa> laySachGiaoKhoaTheoNXB(String nxb) 
	{
		ArrayList<SachGiaoKhoa> ketQua = new ArrayList<>();
		for (Sach s : danhSach) {
			if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb.trim())) {
				ketQua.add((SachGiaoKhoa) s);
			}
		}
		return ketQua;
	}

	public void thongKeSoLuong() 
	{
		int sgk = 0;
		int stk = 0;
		for (Sach s : danhSach) {
			if (s instanceof SachGiaoKhoa) {
				sgk++;
			} else if (s instanceof SachThamKhao) {
				stk++;
			}
		}
		System.out.println("So dau sach giao khoa: " + sgk);
		System.out.println("So dau sach tham khao: " + stk);
		System.out.println("Tong so dau sach: " + danhSach.size());
	}

	
	
	
	
	
	
	
	public void ghiFile(String tenFile) throws IOException 
	{
		FileWriter fw = new FileWriter(tenFile);
		BufferedWriter bw = new BufferedWriter(fw);
		try {
			for (Sach s : danhSach) {
				bw.write(s.toFileString());
				bw.newLine();
			}
			bw.flush();
		} finally {
			bw.close();
			fw.close();
		}
	}

	
	
	public int docFile(String tenFile) throws IOException 
	{
		File file = new File(tenFile);
		if (!file.exists()) {
			throw new IOException("Khong tim thay file: " + tenFile);
		}

		ArrayList<Sach> duLieuMoi = new ArrayList<>();
		int dongLoi = 0;
		int soDong = 0;

		FileReader fr = new FileReader(file);
		BufferedReader br = new BufferedReader(fr);
		try {
			String line;
			while ((line = br.readLine()) != null) {
				soDong++;
				if (line.trim().isEmpty()) {
					continue;
				}
				String[] p = line.split("\\|");
				if (p.length != 9) {
					dongLoi++;
					System.out.println("> Dong " + soDong + " sai dinh dang, bo qua.");
					continue;
				}
				try {
					String loai = p[0].trim();
					String ma = p[1].trim();
					String ten = p[2].trim();
					String nxb = p[3].trim();
					String ngay = p[4].trim();
					int nam = Integer.parseInt(p[5].trim());
					double gia = Double.parseDouble(p[6].trim());
					int sl = Integer.parseInt(p[7].trim());

					Sach s;
					if ("SGK".equalsIgnoreCase(loai)) {
						s = new SachGiaoKhoa(ma, ten, nxb, ngay, nam, gia, sl, p[8].trim());
					} else if ("STK".equalsIgnoreCase(loai)) {
						double thue = Double.parseDouble(p[8].trim());
						s = new SachThamKhao(ma, ten, nxb, ngay, nam, gia, sl, thue);
					} else {
						dongLoi++;
						System.out.println("> Dong " + soDong + " khong ro loai sach, bo qua.");
						continue;
					}

					boolean trungMa = false;
					for (Sach daCo : duLieuMoi) {
						if (daCo.getMaSach().equalsIgnoreCase(s.getMaSach())) {
							trungMa = true;
							break;
						}
					}
					if (trungMa) {
						dongLoi++;
						System.out.println("> Dong " + soDong + " trung ma sach (" + ma + "), bo qua.");
						continue;
					}
					duLieuMoi.add(s);
				} catch (IllegalArgumentException ex) {
					dongLoi++;
					System.out.println("> Dong " + soDong + " du lieu khong hop le: " + ex.getMessage());
				}
			}
		} finally {
			br.close();
			fr.close();
		}

		danhSach.clear();
		danhSach.addAll(duLieuMoi);
		return dongLoi;
	}
} //end