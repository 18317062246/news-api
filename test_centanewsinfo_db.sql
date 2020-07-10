/*
 Navicat Premium Data Transfer

 Source Server         : 资讯测试库
 Source Server Type    : MySQL
 Source Server Version : 50528
 Source Host           : 10.4.18.101:3306
 Source Schema         : test_centanewsinfo_db

 Target Server Type    : MySQL
 Target Server Version : 50528
 File Encoding         : 65001

 Date: 10/07/2020 18:16:15
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for dede_addonarticle
-- ----------------------------
DROP TABLE IF EXISTS `dede_addonarticle`;
CREATE TABLE `dede_addonarticle`  (
  `aid` mediumint(8) UNSIGNED NOT NULL DEFAULT 0,
  `typeid` smallint(5) UNSIGNED NOT NULL DEFAULT 0,
  `body` mediumtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL,
  `redirecturl` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '',
  PRIMARY KEY (`aid`) USING BTREE,
  INDEX `typeid`(`typeid`) USING BTREE
) ENGINE = MyISAM CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for dede_archives
-- ----------------------------
DROP TABLE IF EXISTS `dede_archives`;
CREATE TABLE `dede_archives`  (
  `id` mediumint(8) UNSIGNED NOT NULL AUTO_INCREMENT,
  `typeid` smallint(5) UNSIGNED NOT NULL DEFAULT 0,
  `typeid2` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `sortrank` int(10) UNSIGNED NULL DEFAULT 0,
  `flag` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '',
  `click` mediumint(8) UNSIGNED NULL DEFAULT 0,
  `title` char(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '',
  `writer` char(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '',
  `source` char(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '',
  `litpic` varchar(400) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '',
  `pubdate` int(10) UNSIGNED NOT NULL DEFAULT 0,
  `senddate` int(10) UNSIGNED NULL DEFAULT 0,
  `keywords` char(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '',
  `description` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '',
  `label` varchar(300) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '',
  `Upper` int(5) NOT NULL DEFAULT 1,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `sortrank`(`sortrank`) USING BTREE,
  INDEX `mainindex`(`typeid`, `flag`) USING BTREE,
  INDEX `title`(`title`) USING BTREE,
  INDEX `typeid`(`typeid`) USING BTREE COMMENT '测试'
) ENGINE = MyISAM AUTO_INCREMENT = 18951 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for dede_arctype
-- ----------------------------
DROP TABLE IF EXISTS `dede_arctype`;
CREATE TABLE `dede_arctype`  (
  `id` smallint(5) UNSIGNED NOT NULL AUTO_INCREMENT,
  `topid` smallint(5) UNSIGNED NULL DEFAULT 0,
  `sortrank` smallint(5) UNSIGNED NULL DEFAULT 50,
  `typename` char(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '',
  `typedir` char(60) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '',
  `city` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '',
  `houseAgent` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `location` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `reid`(`topid`) USING BTREE,
  INDEX `sortrank`(`sortrank`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 1034 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for dede_newsrelated
-- ----------------------------
DROP TABLE IF EXISTS `dede_newsrelated`;
CREATE TABLE `dede_newsrelated`  (
  `id` mediumint(8) NOT NULL AUTO_INCREMENT COMMENT '流水号',
  `newsid` mediumint(8) NULL DEFAULT NULL COMMENT '文章id',
  `oid` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '楼盘id',
  `otype` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '类型',
  `pubdate` int(10) NULL DEFAULT NULL COMMENT '时间 ',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 123 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Compact;

-- ----------------------------
-- Table structure for dede_viewhistory
-- ----------------------------
DROP TABLE IF EXISTS `dede_viewhistory`;
CREATE TABLE `dede_viewhistory`  (
  `HistoryID` int(20) NOT NULL AUTO_INCREMENT,
  `HistoryValue` mediumint(8) NOT NULL,
  `CityEn` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `AppName` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `HistorytUrl` mediumtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL,
  `Referer` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `CreateTime` int(10) NOT NULL DEFAULT 1589954757,
  PRIMARY KEY (`HistoryID`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7177 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Compact;

-- ----------------------------
-- View structure for v_dede_arctype
-- ----------------------------
DROP VIEW IF EXISTS `v_dede_arctype`;
CREATE ALGORITHM = UNDEFINED SQL SECURITY DEFINER VIEW `v_dede_arctype` AS select `dede_arctype`.`id` AS `id`,`dede_arctype`.`topid` AS `topid`,`dede_arctype`.`sortrank` AS `sortrank`,`dede_arctype`.`typename` AS `typename`,concat(convert(`FUN_GETVAL`('-',(length(`FUN_GETIDNO`(`dede_arctype`.`id`,`dede_arctype`.`topid`)) - length(replace(`FUN_GETIDNO`(`dede_arctype`.`id`,`dede_arctype`.`topid`),'.','')))) using utf8),`dede_arctype`.`typename`) AS `Treetypename`,(length(`FUN_GETIDNO`(`dede_arctype`.`id`,`dede_arctype`.`topid`)) - length(replace(`FUN_GETIDNO`(`dede_arctype`.`id`,`dede_arctype`.`topid`),'.',''))) AS `Level`,`dede_arctype`.`typedir` AS `typedir`,`dede_arctype`.`city` AS `city`,`dede_arctype`.`houseAgent` AS `houseAgent`,`dede_arctype`.`location` AS `location` from `dede_arctype` where ((`dede_arctype`.`id` <> `dede_arctype`.`topid`) and (`dede_arctype`.`topid` is not null)) order by `FUN_GETIDNO`(`dede_arctype`.`id`,`dede_arctype`.`topid`);

-- ----------------------------
-- Function structure for Fun_GetIdNo
-- ----------------------------
DROP FUNCTION IF EXISTS `Fun_GetIdNo`;
delimiter ;;
CREATE FUNCTION `Fun_GetIdNo`()

;;
delimiter ;

-- ----------------------------
-- Function structure for Fun_GetVal
-- ----------------------------
DROP FUNCTION IF EXISTS `Fun_GetVal`;
delimiter ;;
CREATE FUNCTION `Fun_GetVal`()

;;
delimiter ;

SET FOREIGN_KEY_CHECKS = 1;
