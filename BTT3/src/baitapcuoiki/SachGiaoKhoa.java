package baitapcuoiki;

public class SachGiaoKhoa extends Sach {
	private String tinhTrang; // "Moi" hoặc "Cu"

	public SachGiaoKhoa() {
	}

	public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, String ngayNhap,
						int namXuatBan, double donGia, int soLuong, String tinhTrang) 
	{
		super(maSach, tenSach, nhaXuatBan, ngayNhap, namXuatBan, donGia, soLuong);
		setTinhTrang(tinhTrang);
	}

	public String getTinhTrang() {
		return tinhTrang;
	}

	public void setTinhTrang(String tinhTrang) {
		if (tinhTrang == null || tinhTrang.trim().isEmpty()) {
			throw new IllegalArgumentException("Tinh trang khong duoc rong.");
		}
		this.tinhTrang = tinhTrang.trim();
	}

	@Override
	public double tinhThanhTien() {
		if ("moi".equalsIgnoreCase(tinhTrang) || "mới".equalsIgnoreCase(tinhTrang)) {
			return getSoLuong() * getDonGia();
		}
		return getSoLuong() * getDonGia() * 0.5;
	}

	@Override
	public String toFileString() {
		return "SGK|" + getMaSach() + "|" + getTenSach() + "|" + getNhaXuatBan() + "|"
				+ getNgayNhap() + "|" + getNamXuatBan() + "|" + getDonGia() + "|"
				+ getSoLuong() + "|" + tinhTrang;
	}

	@Override
	public String toString() {
		return "SachGiaoKhoa[" + super.toString()
				+ ", tinhTrang='" + tinhTrang + '\''
				+ ", thanhTien=" + tinhThanhTien() + ']';
	}
} //end class