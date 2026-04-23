drop database if exists `pet_management_sys`;
CREATE DATABASE pet_management_sys DEFAULT CHARACTER SET utf8 COLLATE utf8_general_ci;
use pet_management_sys;

-- -----------------------------
-- 创建用户管理--管理员
-- -----------------------------
DROP TABLE IF EXISTS `administrator`;
CREATE TABLE `administrator` (
  `userId` varchar(15) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userPassword` varchar(15) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userName` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userPhone` varchar(11) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userAddress` text(100) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userEmail` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin,
  `creationTime` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin,
  `type` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `petId` varchar(15) CHARACTER SET utf8 COLLATE utf8_bin,
  PRIMARY KEY (`userId`) 
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_bin;

insert into administrator(userId,userPassword,userName,userPhone,userAddress,userEmail,creationTime,type) values("1","12366","huang","567890","yyy","3456@","2023.2.3","管理员");
insert into administrator(userId,userPassword,userName,userPhone,userAddress,userEmail,creationTime,type) values("3","12366","jia","567890","yyy","3456@","2023.2.3","管理员");
insert into administrator(userId,userPassword,userName,userPhone,userAddress,userEmail,creationTime,type) values("2","12377","yi","567890","yyy","3456@","2023.2.3","管理员");
insert into administrator(userId,userPassword,userName,userPhone,userAddress,userEmail,creationTime,type) values("4","123456","zeng","567890","yyy","3456@","2023.2.3","管理员");

-- -----------------------------
-- 创建用户管理--宠物公司工作人员
-- -----------------------------
DROP TABLE IF EXISTS `worker`;
CREATE TABLE `worker` (
  `userId` varchar(15) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userPassword` varchar(15) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userName` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userPhone` varchar(11) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userAddress` text(100) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userEmail` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin,
  `creationTime` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin,
  `type` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `petId` varchar(15) CHARACTER SET utf8 COLLATE utf8_bin,
  PRIMARY KEY (`userId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_bin;

delete from worker where userId = "2";
insert into worker(userId,userPassword,userName,userPhone,userAddress,userEmail,creationTime,type) values("1","12344","huang","567890","yyy","3456@","2023.2.3","工作人员");
insert into worker(userId,userPassword,userName,userPhone,userAddress,userEmail,creationTime,type) values("2","12377","yi","567890","yyy","3456@","2023.2.3","工作人员");
insert into worker(userId,userPassword,userName,userPhone,userAddress,userEmail,creationTime,type) values("3","123456","yu","567890","yyy","3456@","2023.2.3","工作人员");

-- -----------------------------
-- 创建用户管理--个人用户
-- -----------------------------
DROP TABLE IF EXISTS `individual`;
CREATE TABLE `individual` (
  `userId` varchar(15) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL ,
  `userPassword` varchar(15) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userName` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userPhone` varchar(11) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userAddress` text(100) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `userEmail` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin,
  `creationTime` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin,
  `type` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `petId` varchar(15) CHARACTER SET utf8 COLLATE utf8_bin,
  PRIMARY KEY (`userId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_bin;

insert into individual(userId,userPassword,userName,userPhone,userAddress,userEmail,creationTime,type) values("1","12333","hejia","567890","yyy","3456@","2023.2.3","个人");
insert into individual(userId,userPassword,userName,userPhone,userAddress,userEmail,creationTime,type) values("2","12344","he","567890","yyy","3456@","2023.2.3","个人");
insert into individual(userId,userPassword,userName,userPhone,userAddress,userEmail,creationTime,type) values("3","12345","li","78676554","qqq","3409@","2023.6.0","个人");
insert into individual(userId,userPassword,userName,userPhone,userAddress,userEmail,creationTime,type) values("4","12399","yi","567890","yyy","3456@","2023.2.3","个人");
insert into individual(userId,userPassword,userName,userPhone,userAddress,userEmail,creationTime,type) values("5","123456","feng","78676500","qqq","3410@","2023.6.0","个人");

-- ------------------------------
-- 产品管理
-- ------------------------------
DROP TABLE IF EXISTS `product`;
CREATE TABLE `product` (
  `product_id` int NOT NULL AUTO_INCREMENT COMMENT '产品id',
  `product_name` varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT '' COMMENT '产品名',
  `product_number` int DEFAULT NULL COMMENT '产品数目',
  `product_price` int DEFAULT NULL COMMENT '产品价格',
  `product_brand` varchar(32) DEFAULT NULL COMMENT '产品品牌',
  `Create_time` datetime DEFAULT  NULL COMMENT '创建时间',
  PRIMARY KEY (`product_id`)
) ENGINE=InnoDB AUTO_INCREMENT=33 DEFAULT CHARSET=utf8mb3;

INSERT INTO `product` VALUES ('1', '猫粮1', '10', '20', '诺瑞', '2023-05-09 09:34:58');
INSERT INTO `product` VALUES ('2', '猫粮2', '10', '30', '卡比', '2023-05-09 09:41:45');
INSERT INTO `product` VALUES ('3', '猫粮3', '10', '40', '麦顿', '2023-05-09 09:44:36');
INSERT INTO `product` VALUES ('4', '狗粮1', '20', '30', '妙多乐', '2023-05-09 09:44:33');
INSERT INTO `product` VALUES ('5', '狗粮2', '10', '45', '爱卡', '2023-05-09 09:44:26');
INSERT INTO `product` VALUES ('6', '狗粮3', '20', '50', '耐威克', '2023-05-09 09:44:22');
INSERT INTO `product` VALUES ('7', '逗猫棒', '10', '10', '迈仕', '2023-05-09 09:45:23');
INSERT INTO `product` VALUES ('8', '玩具', '30', '20', '皇家', '2023-05-09 09:45:40');
INSERT INTO `product` VALUES ('9', '狗粮4', '50', '100', '桂电', '2023-05-10 10:41:23');
INSERT INTO `product` VALUES ('10', '狗粮4', '50', '100', '桂电', '2023-05-10 10:41:28');
INSERT INTO `product` VALUES ('11', '狗粮4', '50', '100', '桂电', '2023-05-10 10:41:44');
INSERT INTO `product` VALUES ('12', '狗粮5', '50', '100', '桂电', '2023-05-10 10:43:17');
INSERT INTO `product` VALUES ('13', '狗粮6', '60', '100', '桂电', '2023-05-10 10:45:04');
INSERT INTO `product` VALUES ('23', '玩具', '30', '20', '皇家', '2023-05-31 09:09:38');
INSERT INTO `product` VALUES ('28', '3', '2', '2', '11', '2023-05-31 20:58:16');


-- -------------------------------
-- 宠物管理
-- -------------------------------
DROP TABLE IF EXISTS `pet`;
CREATE TABLE `pet`(
`id` varchar(30)  CHARACTER SET utf8 COLLATE utf8_bin not null,
`pet_name` varchar(30) CHARACTER SET utf8 COLLATE utf8_bin not null,
`age` varchar(30)  CHARACTER SET utf8 COLLATE utf8_bin not null,
`gender` varchar(30)  CHARACTER SET utf8 COLLATE utf8_bin not null,
`pet_type` varchar(30)  CHARACTER SET utf8 COLLATE utf8_bin not null,
`pet_state` varchar(30)  CHARACTER SET utf8 COLLATE utf8_bin not null,
`birthday` varchar(30)  CHARACTER SET utf8 COLLATE utf8_bin not null,
`admission_time` varchar(30)  CHARACTER SET utf8 COLLATE utf8_bin not null,
`user_id` varchar(30)  CHARACTER SET utf8 COLLATE utf8_bin not null,
PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8;

INSERT INTO `pet` VALUES('1','小欢欢','8','公', '哈士奇','已领养','2022-4-17', '2023-4-3', 'huang');
INSERT INTO `pet` VALUES ('2','啊苗','16','母', '泰迪','已领养','2021-8-19', '2022-6-3', 'yi');
INSERT INTO `pet` VALUES ('3','奇奇怪','6','公', '波斯猫','已领养','2022-9-17', '2023-5-8', 'jia');
INSERT INTO `pet` VALUES ('4','八条','4','母', '豹猫','已领养','2022-9-18', '2023-9-8', 'he');
INSERT INTO `pet` VALUES ('5','佳佳','6','公', '狼犬','已领养','2022-10-17', '2023-6-8', 'lin');
INSERT INTO `pet` VALUES ('6','荔枝','3','母', '狸花猫','已领养','2023-6-8', '2023-7-8', 'feng');
INSERT INTO `pet` VALUES ('7','大橘','5','公', '边牧','已领养','2022-12-17', '2023-8-8', 'feng');
INSERT INTO `pet` VALUES ('8','樱桃','2','母', '边牧','未领养','2022-9-17', '2023-8-8', 'feng');

-- -----------------------------
-- 创建医疗诊疗管理
-- -----------------------------
DROP TABLE IF EXISTS `medical`;
CREATE TABLE `medical` (
  `medicalId` int auto_increment NOT NULL comment '序号',
  `petId` varchar(11) NOT NULL comment '宠物id',
  `clinicTime` varchar(40) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL comment '就诊时间',
  `symptom` text(200) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL comment '症状',
  `prescribe` text(200) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL comment '处方',
  `defrayment` varchar(40) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL comment '支付（元）',
  `userName` varchar(11) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL comment '用户账号',
  PRIMARY KEY (`medicalId`),
  unique(`clinicTime`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_bin;

 insert into medical(petId,clinicTime,symptom,prescribe,defrayment,userName) values('1','2023-05-09 15:50:30','食欲不振，无精打采','益生菌*1盒','80','huang');
 insert into medical(petId,clinicTime,symptom,prescribe,defrayment,userName) values('2','2023-05-09 15:51:30','腿部无力','照X光，上石膏','300','huang');
 insert into medical(petId,clinicTime,symptom,prescribe,defrayment,userName) values('3','2023-05-30 15:51:30','尾巴无力','照X光，上石膏','200','jia');
 insert into medical(petId,clinicTime,symptom,prescribe,defrayment,userName) values('4','2023-05-31 15:51:30','牙周疾病','小苏打牙膏*1盒','20','hejia');
 insert into medical(petId,clinicTime,symptom,prescribe,defrayment,userName) values('5','2023-06-01 15:51:30','上吐下泻','注射胃复安*2针','100','yu');
 insert into medical(petId,clinicTime,symptom,prescribe,defrayment,userName) values('6','2023-06-02 15:51:30','不停挠痒，脱毛','赛拉菌素滴剂*1盒','375','feng');
 insert into medical(petId,clinicTime,symptom,prescribe,defrayment,userName) values('7','2023-06-03 15:51:30','流鼻涕，流眼泪','注射疫苗*2针','180','feng');


-- -----------------------------
-- 创建社区管理
-- -----------------------------
DROP TABLE IF EXISTS `community`;
CREATE TABLE `community` (
  `shareId` int auto_increment NOT NULL comment '序号',
  `shareAddress` text(100) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL comment '分享地址',
  `contentType` text(15) CHARACTER SET utf8 COLLATE utf8_bin comment '内容类型',
  `content` text(200) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL comment '内容描述',
  `userName` varchar(15) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL comment '用户id',
  PRIMARY KEY (`shareId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_bin;

insert into community(shareAddress,contentType,content,userName) values('姑苏','缅因猫撒娇','用身体、头部去蹭我','huang');
insert into community(shareAddress,contentType,content,userName) values('北京','故宫狸花猫','趴在红色窗台上打瞌睡的','yi');
insert into community(shareAddress,contentType,content,userName) values('洛阳','黑狼犬看家护院','立耳，看上去很机警','jia');
insert into community(shareAddress,contentType,content,userName) values('长安','昆明犬的英姿','驰骋力好、咬合力强','hejia');
insert into community(shareAddress,contentType,content,userName) values('徽州','拉布拉多的旅行','肆意活泼','he');
insert into community(shareAddress,contentType,content,userName) values('巫溪','二哈的日常','晚上莫名其妙的叫','lin');
insert into community(shareAddress,contentType,content,userName) values('宁夏','豹猫去宠物展','见人就撒娇，喵喵叫','lin');