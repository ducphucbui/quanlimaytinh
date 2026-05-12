-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jul 22, 2025 at 05:33 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `quanlimaytinh`
--

-- --------------------------------------------------------

--
-- Table structure for table `account`
--

CREATE TABLE `account` (
  `fullName` varchar(50) DEFAULT NULL,
  `userName` varchar(50) NOT NULL,
  `password` varchar(60) DEFAULT NULL,
  `role` varchar(50) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `account`
--

INSERT INTO `account` (`fullName`, `userName`, `password`, `role`, `status`, `email`) VALUES
('Admin', 'admin', '$2a$12$Y87zSnx.tpFvieylSeXuo.agjb7swi3UVnoo6KVMY9xP5STj4zJhm', 'Admin', 1, 'khomaytinh@gmail.com'),
('Bùi Đức Phúc', 'bdphuc', '$2a$12$PhiTGBbHjHoB3dbS6BmCC.rzdMCBqDrdK9Y8Ae8GPcKe1RpHiWARO', 'Nhân viên nhập', 1, 'ducphuc04@gmail.com'),
('Nguyễn Thị Hoài', 'nthoai', '$2a$12$89As1J0AB0yrqGjnQUHtpevc6voGyvzAd8OvzkS1vGDo3YPO2P.Ia', 'Nhân viên xuất', 1, 'ngthihoai04@gmail.com'),
('Phạm Quang Huy', 'pqhuy', '$2a$12$myOaq0kATMzNkbxgzQEkPu8ht2K0pXOGzZMZo6nSBowq6EyoLo7tS', 'Quản lý kho', 1, 'pqhuy04@gmail.com');

-- --------------------------------------------------------

--
-- Table structure for table `chitietphieunhap`
--

CREATE TABLE `chitietphieunhap` (
  `maPhieuNhap` varchar(50) NOT NULL,
  `maMay` varchar(50) NOT NULL,
  `soLuong` int(11) DEFAULT NULL,
  `donGia` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `chitietphieunhap`
--

INSERT INTO `chitietphieunhap` (`maPhieuNhap`, `maMay`, `soLuong`, `donGia`) VALUES
('PN1', 'LP10', 4, 8790000),
('PN1', 'LP11', 1, 32990000),
('PN10', 'LP12', 1, 8990000),
('PN10', 'LP3', 1, 20390000),
('PN10', 'LP5', 1, 16690000),
('PN11', 'LP16', 1, 28990000),
('PN12', 'LP10', 1, 8790000),
('PN12', 'LP19', 1, 14990000),
('PN13', 'PC7', 3, 17680000),
('PN14', 'PC10', 1, 198980000),
('PN14', 'PC9', 1, 65980000),
('PN2', 'LP12', 3, 8990000),
('PN2', 'LP13', 2, 14690000),
('PN3', 'LP14', 5, 21990000),
('PN3', 'LP15', 6, 15990000),
('PN4', 'LP16', 1, 28990000),
('PN4', 'LP17', 1, 18990000),
('PN4', 'LP18', 1, 15990000),
('PN5', 'LP19', 2, 14990000),
('PN5', 'LP20', 3, 11990000),
('PN5', 'LP6', 4, 15690000),
('PN6', 'LP4', 1, 20390000),
('PN7', 'PC2', 4, 15990000),
('PN7', 'PC3', 3, 17689000),
('PN8', 'PC5', 3, 17999000),
('PN9', 'LP18', 1, 15990000),
('PN9', 'LP20', 1, 11990000),
('PN9', 'LP7', 1, 23990000);

-- --------------------------------------------------------

--
-- Table structure for table `chitietphieuxuat`
--

CREATE TABLE `chitietphieuxuat` (
  `maPhieuXuat` varchar(50) NOT NULL,
  `maMay` varchar(50) NOT NULL,
  `soLuong` int(11) DEFAULT NULL,
  `donGia` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `chitietphieuxuat`
--

INSERT INTO `chitietphieuxuat` (`maPhieuXuat`, `maMay`, `soLuong`, `donGia`) VALUES
('PX1', 'LP10', 1, 8790000),
('PX1', 'LP11', 1, 32990000),
('PX1', 'LP12', 1, 8990000),
('PX2', 'LP13', 1, 14690000),
('PX2', 'LP14', 1, 21990000),
('PX2', 'LP15', 1, 15990000),
('PX3', 'LP16', 1, 28990000),
('PX3', 'LP17', 1, 18990000),
('PX3', 'LP18', 1, 15990000),
('PX4', 'LP2', 1, 22990000),
('PX4', 'LP20', 1, 11990000),
('PX4', 'LP3', 1, 20390000),
('PX5', 'LP4', 1, 20390000),
('PX5', 'LP5', 1, 16690000),
('PX5', 'LP7', 1, 23990000),
('PX6', 'LP6', 1, 15690000),
('PX6', 'LP9', 1, 43990000),
('PX6', 'PC1', 1, 12699000),
('PX7', 'PC10', 1, 198980000),
('PX7', 'PC2', 1, 15990000),
('PX7', 'PC3', 1, 17689000),
('PX8', 'PC4', 1, 14799000),
('PX8', 'PC5', 1, 17999000),
('PX8', 'PC6', 1, 19899000),
('PX9', 'PC7', 1, 17680000),
('PX9', 'PC8', 1, 47680000),
('PX9', 'PC9', 1, 65980000);

-- --------------------------------------------------------

--
-- Table structure for table `cuahang`
--

CREATE TABLE `cuahang` (
  `maCuaHang` varchar(50) NOT NULL,
  `tenCuaHang` varchar(50) DEFAULT NULL,
  `Sdt` varchar(50) DEFAULT NULL,
  `diaChi` varchar(150) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `cuahang`
--

INSERT INTO `cuahang` (`maCuaHang`, `tenCuaHang`, `Sdt`, `diaChi`) VALUES
('CH01', 'Cửa hàng 1', '0978.999.999', 'N4-4 khu đô thị Sống Hoàng - Lĩnh Nam - Hoàng Mai - Hà Nội'),
('CH02', 'Cửa hàng 2', '0978.888.899', '13 Lĩnh Nam - Hoàng Mai - Hà Nội'),
('CH03', 'Cửa Hàng 3', '0903.333.999', '132 Vĩnh Hưng - Hoàng Mai - Hà Nội');

-- --------------------------------------------------------

--
-- Table structure for table `maytinh`
--

CREATE TABLE `maytinh` (
  `maMay` varchar(50) NOT NULL,
  `tenMay` varchar(100) DEFAULT NULL,
  `soLuong` int(11) NOT NULL DEFAULT 0,
  `tenCpu` varchar(50) NOT NULL DEFAULT '0',
  `ram` varchar(50) NOT NULL DEFAULT '0',
  `cardManHInh` varchar(50) DEFAULT NULL,
  `gia` double NOT NULL DEFAULT 0,
  `mainBoard` varchar(50) DEFAULT NULL,
  `congSuatNguon` int(11) DEFAULT NULL,
  `loaiMay` varchar(50) DEFAULT NULL,
  `rom` varchar(50) DEFAULT NULL,
  `kichThuocMan` double DEFAULT NULL,
  `dungLuongPin` varchar(50) DEFAULT NULL,
  `xuatXu` varchar(50) DEFAULT NULL,
  `trangThai` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `maytinh`
--

INSERT INTO `maytinh` (`maMay`, `tenMay`, `soLuong`, `tenCpu`, `ram`, `cardManHInh`, `gia`, `mainBoard`, `congSuatNguon`, `loaiMay`, `rom`, `kichThuocMan`, `dungLuongPin`, `xuatXu`, `trangThai`) VALUES
('LP1', 'MacBook Air M2 2024 ', 1, 'M2', '16GB ', '10 nhân GPU ', 23590000, NULL, NULL, 'Laptop', '256GB ', 13.6, '52,6 Wh ', 'Việt Nam', 0),
('LP10', 'Laptop Asus Vivobook Go 15 E1504GA-BQ1141W', 36, 'Intel i3-N305', '8GB', 'Intel UHD Graphics ', 8790000, NULL, NULL, 'Laptop', '256GB', 15.6, '42 Wh ', 'Trung Quốc ', 1),
('LP11', 'Laptop Asus Gaming V16 V3607VM-RP044W', 7, 'Intel Core 7 240H', '16GB', 'RTX 5060 ', 32990000, NULL, NULL, 'Laptop', '1TB', 16, '52.6 Wh ', 'Trung Quốc ', 1),
('LP12', 'Acer Chromebook 516 GE - CBG516-1H-53TY NX.KCWAA.001', 20, 'Intel Core I5 1240P', '8GB', 'Intel Iris Xe Graphics ', 8990000, NULL, NULL, 'Laptop', '256GB', 16, '52.5Wh ', 'Trung Quốc ', 1),
('LP13', 'HP 15-fd0235TU 9Q970PA', 6, 'Intel Core i5-1334U', '16GB', 'Intel Iris Xe Graphics ', 14690000, NULL, NULL, 'Laptop', '512GB', 15.6, '52.6 Wh ', 'Trung Quốc ', 1),
('LP14', 'Laptop HP 15 FD1060TU 9Z2X8PA', 12, 'Intel Core Ultra 7 155H', '16GB', 'Intel Arc Graphics ', 21990000, NULL, NULL, 'Laptop', '512GB', 15.6, '52.6 Wh ', 'Trung Quốc ', 1),
('LP15', 'Laptop Dell Inspiron 5440 5463BLK', 12, 'Intel Core i5 1334U', '8GB', 'Intel Iris Xe Graphics ', 15990000, NULL, NULL, 'Laptop', '512GB', 14, '48 Wh ', 'Trung Quốc ', 1),
('LP16', 'Lenovo Legion R7000 2025', 8, 'Ryzen 7 H 255', '16GB', 'RTX 5060 ', 28990000, NULL, NULL, 'Laptop', '512GB', 15.3, '60wh ', 'Trung Quốc ', 1),
('LP17', 'Lenovo LOQ 2024 15IAX9', 5, 'Intel i5-12450HX', '12GB', 'RTX 3050 ', 18990000, NULL, NULL, 'Laptop', '512GB', 15.6, '60Wh ', 'Trung Quốc ', 1),
('LP18', 'Acer Nitro 5 Tiger AN515-58', 9, 'Core i5 - 12500H', '16GB', 'RTX 3050 ', 15990000, NULL, NULL, 'Laptop', '512GB', 15.6, '57Wh ', 'Trung Quốc ', 1),
('LP19', 'Asus Zenbook 14 OLED Q415MA 2024', 8, 'Core Ultra 5 125H', '8GB', 'Intel Iris Xe Graphics ', 14990000, NULL, NULL, 'Laptop', '512GB', 14, '75Wh ', 'Trung Quốc ', 1),
('LP2', 'MacBook Air M2 2024', 3, 'M2', '8GB', '10 nhân GPU ', 22990000, NULL, NULL, 'Laptop', '512GB', 13.6, '52,6 Wh ', 'Trung Quốc ', 1),
('LP20', 'Asus TUF Gaming F15 FX506', 15, 'Core i5 - 10300H', '16GB', 'GTX 1650 ', 11990000, NULL, NULL, 'Laptop', '512GB', 15.6, '60Wh ', 'Trung Quốc ', 1),
('LP3', 'Laptop Lenovo LOQ 15IRX9 83DV012LVN', 7, 'Intel i7-13650HX', '12GB', 'RTX 3050  ', 20390000, NULL, NULL, 'Laptop', '512GB', 15.6, '60Wh ', 'Trung Quốc ', 1),
('LP4', 'Laptop Lenovo LOQ 15IRX9 83DV012LVN', 12, 'Intel i5-13450HX', '16GB', 'RTX 4050 ', 20390000, NULL, NULL, 'Laptop', '512GB', 15.6, '60Wh ', 'Trung Quốc ', 1),
('LP5', 'Laptop HP Gaming Victus 15-FA1139TX 8Y6W3PA', 22, 'Intel i5-12450H', '16GB', 'RTX 2050 ', 16690000, NULL, NULL, 'Laptop', '512GB', 15.6, '52.5Wh ', 'Trung Quốc ', 1),
('LP6', 'Laptop Dell Inspiron 15 3520', 25, 'Intel i5-1235U', '16GB', 'Intel Iris Xe Graphics ', 15690000, NULL, NULL, 'Laptop', '512GB', 15.6, '52.5Wh ', 'Trung Quốc ', 1),
('LP7', 'Laptop Lenovo ThinkPad E16 Gen 3', 12, ' Intel Core Ultra 5', '16GB', 'Intel Arc 130T ', 23990000, NULL, NULL, 'Laptop', '512GB', 16, '48 Wh ', 'Trung Quốc ', 1),
('LP8', 'Laptop MSI Venture A16 AI+ A3HMG-017VN', 12, 'Ryzen AI 7', '16GB', 'AMD Radeon 860M Graphics ', 27490000, NULL, NULL, 'Laptop', '512GB', 16, '75 Wh ', 'Trung Quốc ', 1),
('LP9', 'MacBook Pro 14 M4 2024', 5, 'M4', '16GB', '10GPU ', 43990000, NULL, NULL, 'Laptop', '512GB', 14.2, '52.6 Wh ', 'Trung Quốc ', 1),
('PC1', 'PC HACOM GOLD 020', 2, 'Intel i5-12400F', '16GB', 'RTX 3050 ', 12699000, 'H610 ', 500, 'PC - Lắp ráp', '512GB', NULL, NULL, 'Trung Quốc ', 1),
('PC10', 'PC AMD GAMING SUPER LUXURY', 3, 'Ryzen 9 9950X3D', '64GB', 'RTX 5090', 198980000, 'X870-E', 1200, 'PC - Lắp ráp', '2TB', NULL, NULL, 'Việt Nam ', 1),
('PC2', 'PC HACOM 051 MONSTER HUNTER', 7, 'Intel i5-12400F', '8GB', 'RTX 3060 ', 15990000, 'B760 ', 650, 'PC - Lắp ráp', '500GB', NULL, NULL, 'Việt Nam ', 1),
('PC3', 'PC HACOM 013', 7, 'Intel i5-12400F', '16GB', 'RTX 4060 ', 17689000, 'B760 ', 650, 'PC - Lắp ráp', '500GB', NULL, NULL, 'Việt Nam ', 1),
('PC4', 'PCAP ASUS Game Master 4', 5, 'Intel i5-12400F', '16GB', 'RTX 3050 ', 14799000, 'B760M ', 650, 'PC - Lắp ráp', '500GB', NULL, NULL, 'Việt Nam ', 1),
('PC5', 'PCAP ASUS ROG AI TUF Gaming 5', 9, 'Intel i5-12400F', '16GB', 'RTX 3060 ', 17999000, 'B760M ', 650, 'PC - Lắp ráp', '500GB', NULL, NULL, 'Việt Nam ', 1),
('PC6', 'PCAP MSI RED DRAGON 4', 11, 'Intel i5-14400F', '16GB', 'RTX 4060 ', 19899000, 'B760M ', 650, 'PC - Lắp ráp', '500GB', NULL, NULL, 'Việt Nam ', 1),
('PC7', 'PC MAXIMUM GAMING', 24, 'Intel i5-12400F', '8GB', 'RTX 3070 ', 17680000, 'B760M ', 750, 'PC - Lắp ráp', '512GB', NULL, NULL, 'Việt Nam ', 1),
('PC8', 'PC WORKSTATION - GAMING PROFESSIONAL', 4, 'Intel i7-14700K', '32GB', 'RTX 4070 Ti ', 47680000, 'Z790M ', 750, 'PC - Lắp ráp', '500GB', NULL, NULL, 'Việt Nam ', 1),
('PC9', 'PC TTG DESIGNER -3D RENDER - EDIT VIDEO', 4, 'RYZEN 9-9950X', '32GB', 'RTX 5080 ', 65980000, 'X870 ', 1000, 'PC - Lắp ráp', '500GB', NULL, NULL, 'Việt Nam ', 1);

-- --------------------------------------------------------

--
-- Table structure for table `nhacungcap`
--

CREATE TABLE `nhacungcap` (
  `maNhaCungCap` varchar(50) NOT NULL,
  `tenNhaCungCap` varchar(50) DEFAULT NULL,
  `Sdt` varchar(50) DEFAULT NULL,
  `diaChi` varchar(150) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `nhacungcap`
--

INSERT INTO `nhacungcap` (`maNhaCungCap`, `tenNhaCungCap`, `Sdt`, `diaChi`) VALUES
('ANPHAT', 'CÔNG TY CỔ PHẦN THƯƠNG MẠI MÁY TÍNH AN PHÁT', '0983.949.987', '151 Lê Thanh Nghị - Q.Hai Bà Trưng - Hà Nội'),
('CELLPHONES', 'CÔNG TY TNHH THƯƠNG MẠI TỔNG HỢP HTV', '0247.1066.119', '21 Thái Hà, P. Trung Liệt, Q. Đống Đa'),
('FPT', 'Công ty Cổ phần FPT', '0243.2686.555', '1 P. Vĩnh Hưng, Vĩnh Hưng, Hoàng Mai, Hà Nội'),
('HACOM', 'Công ty Cổ phần đầu tư công nghệ HACOM', '0247.3020.386', 'Số 131 Lê Thanh Nghị - Bạch Mai - Hà Nội'),
('LAPTOP88', 'CÔNG TY CỔ PHẦN 88 GROUP VIỆT NAM', '0904.583.588', '125 Trần Đại Nghĩa - Quận Hai Bà Trưng'),
('LAPTOPAZ', 'CÔNG TY TNHH LAPTOP AZ VIỆT NAM', '0825.233.233', 'Số 18, ngõ 121, Thái Hà, Đống Đa, Hà Nội'),
('TTGSHOP', 'TTG Shop', '0879.979.997', '83 - 85 Thái Hà - Đống Đa - HN');

-- --------------------------------------------------------

--
-- Table structure for table `phieunhap`
--

CREATE TABLE `phieunhap` (
  `maPhieuNhap` varchar(50) NOT NULL,
  `thoiGianTao` timestamp NULL DEFAULT NULL,
  `nguoiTao` varchar(50) DEFAULT NULL,
  `maNhaCungCap` varchar(50) DEFAULT NULL,
  `tongTien` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `phieunhap`
--

INSERT INTO `phieunhap` (`maPhieuNhap`, `thoiGianTao`, `nguoiTao`, `maNhaCungCap`, `tongTien`) VALUES
('PN1', '2025-07-22 03:26:54', 'admin', 'ANPHAT', 68150000),
('PN10', '2025-07-22 03:29:09', 'admin', 'LAPTOP88', 46070000),
('PN11', '2025-07-22 03:29:15', 'admin', 'LAPTOPAZ', 28990000),
('PN12', '2025-07-22 03:29:21', 'admin', 'LAPTOPAZ', 23780000),
('PN13', '2025-07-22 03:29:30', 'admin', 'TTGSHOP', 53040000),
('PN14', '2025-07-22 03:29:39', 'admin', 'TTGSHOP', 264960000),
('PN2', '2025-07-22 03:27:16', 'admin', 'ANPHAT', 56350000),
('PN3', '2025-07-22 03:27:35', 'admin', 'CELLPHONES', 205890000),
('PN4', '2025-07-22 03:27:47', 'admin', 'CELLPHONES', 63970000),
('PN5', '2025-07-22 03:28:02', 'admin', 'FPT', 128710000),
('PN6', '2025-07-22 03:28:07', 'admin', 'FPT', 20390000),
('PN7', '2025-07-22 03:28:24', 'admin', 'HACOM', 117027000),
('PN8', '2025-07-22 03:28:36', 'admin', 'HACOM', 53997000),
('PN9', '2025-07-22 03:28:46', 'admin', 'LAPTOP88', 51970000);

-- --------------------------------------------------------

--
-- Table structure for table `phieuxuat`
--

CREATE TABLE `phieuxuat` (
  `maPhieuXuat` varchar(50) NOT NULL,
  `thoiGianTao` timestamp NULL DEFAULT NULL,
  `nguoiTao` varchar(50) DEFAULT NULL,
  `maCuaHang` varchar(50) DEFAULT NULL,
  `tongTien` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `phieuxuat`
--

INSERT INTO `phieuxuat` (`maPhieuXuat`, `thoiGianTao`, `nguoiTao`, `maCuaHang`, `tongTien`) VALUES
('PX1', '2025-07-22 03:30:08', 'Admin', 'CH01', 50770000),
('PX2', '2025-07-22 03:30:16', 'Admin', 'CH01', 52670000),
('PX3', '2025-07-22 03:30:25', 'Admin', 'CH01', 63970000),
('PX4', '2025-07-22 03:30:35', 'Admin', 'CH02', 55370000),
('PX5', '2025-07-22 03:30:43', 'Admin', 'CH02', 61070000),
('PX6', '2025-07-22 03:30:51', 'Admin', 'CH02', 72379000),
('PX7', '2025-07-22 03:31:01', 'Admin', 'CH03', 232659000),
('PX8', '2025-07-22 03:31:07', 'Admin', 'CH03', 52697000),
('PX9', '2025-07-22 03:31:12', 'Admin', 'CH03', 131340000);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `account`
--
ALTER TABLE `account`
  ADD PRIMARY KEY (`userName`) USING BTREE;

--
-- Indexes for table `chitietphieunhap`
--
ALTER TABLE `chitietphieunhap`
  ADD PRIMARY KEY (`maPhieuNhap`,`maMay`),
  ADD KEY `FK_ChiTietPhieuNhap_MayTinh` (`maMay`),
  ADD KEY `FK_ChiTietPhieuNhap_PhieuNhap` (`maPhieuNhap`) USING BTREE;

--
-- Indexes for table `chitietphieuxuat`
--
ALTER TABLE `chitietphieuxuat`
  ADD PRIMARY KEY (`maPhieuXuat`,`maMay`),
  ADD KEY `FK_ChiTietPhieuXuat_MayTinh` (`maMay`),
  ADD KEY `FK_ChiTietPhieuXuat_PhieuXuat` (`maPhieuXuat`) USING BTREE;

--
-- Indexes for table `cuahang`
--
ALTER TABLE `cuahang`
  ADD PRIMARY KEY (`maCuaHang`);

--
-- Indexes for table `maytinh`
--
ALTER TABLE `maytinh`
  ADD PRIMARY KEY (`maMay`);

--
-- Indexes for table `nhacungcap`
--
ALTER TABLE `nhacungcap`
  ADD PRIMARY KEY (`maNhaCungCap`);

--
-- Indexes for table `phieunhap`
--
ALTER TABLE `phieunhap`
  ADD PRIMARY KEY (`maPhieuNhap`),
  ADD KEY `FK_PhieuNhap_NhaCungCap` (`maNhaCungCap`),
  ADD KEY `FK_PhieuNhap_Account` (`nguoiTao`);

--
-- Indexes for table `phieuxuat`
--
ALTER TABLE `phieuxuat`
  ADD PRIMARY KEY (`maPhieuXuat`),
  ADD KEY `FK_PhieuXuat_Account` (`nguoiTao`),
  ADD KEY `FK_PhieuXuat_CuaHang` (`maCuaHang`) USING BTREE;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `chitietphieunhap`
--
ALTER TABLE `chitietphieunhap`
  ADD CONSTRAINT `FK_ChiTietPhieuNhap_MayTinh` FOREIGN KEY (`maMay`) REFERENCES `maytinh` (`maMay`) ON DELETE NO ACTION ON UPDATE NO ACTION,
  ADD CONSTRAINT `FK_ChiTietPhieuNhap_PhieuNhap` FOREIGN KEY (`maPhieuNhap`) REFERENCES `phieunhap` (`maPhieuNhap`) ON DELETE NO ACTION ON UPDATE NO ACTION;

--
-- Constraints for table `chitietphieuxuat`
--
ALTER TABLE `chitietphieuxuat`
  ADD CONSTRAINT `FK_ChiTietPhieuXuat_MayTinh` FOREIGN KEY (`maMay`) REFERENCES `maytinh` (`maMay`) ON DELETE NO ACTION ON UPDATE NO ACTION,
  ADD CONSTRAINT `FK_ChiTietPhieuXuat_PhieuXuat` FOREIGN KEY (`maPhieuXuat`) REFERENCES `phieuxuat` (`maPhieuXuat`) ON DELETE NO ACTION ON UPDATE NO ACTION;

--
-- Constraints for table `phieunhap`
--
ALTER TABLE `phieunhap`
  ADD CONSTRAINT `FK_PhieuNhap_Account` FOREIGN KEY (`nguoiTao`) REFERENCES `account` (`userName`) ON DELETE NO ACTION ON UPDATE NO ACTION,
  ADD CONSTRAINT `FK_PhieuNhap_NhaCungCap` FOREIGN KEY (`maNhaCungCap`) REFERENCES `nhacungcap` (`maNhaCungCap`) ON DELETE NO ACTION ON UPDATE NO ACTION;

--
-- Constraints for table `phieuxuat`
--
ALTER TABLE `phieuxuat`
  ADD CONSTRAINT `FK_PhieuXuat_Account` FOREIGN KEY (`nguoiTao`) REFERENCES `account` (`userName`) ON DELETE NO ACTION ON UPDATE NO ACTION;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
