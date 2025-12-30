/*
SQLyog Community v13.1.7 (64 bit)
MySQL - 5.7.43-log : Database - netcafe_system
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`netcafe_system` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `netcafe_system`;

/*Table structure for table `chat_message` */

DROP TABLE IF EXISTS `chat_message`;

CREATE TABLE `chat_message` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `from_user` bigint(20) NOT NULL,
  `to_user` bigint(20) DEFAULT NULL,
  `content` text,
  `timestamp` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `from_user` (`from_user`),
  KEY `to_user` (`to_user`),
  CONSTRAINT `chat_message_ibfk_1` FOREIGN KEY (`from_user`) REFERENCES `sys_user` (`id`),
  CONSTRAINT `chat_message_ibfk_2` FOREIGN KEY (`to_user`) REFERENCES `sys_user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1938122351189368835 DEFAULT CHARSET=utf8mb4;

/*Data for the table `chat_message` */

insert  into `chat_message`(`id`,`from_user`,`to_user`,`content`,`timestamp`) values 
(1935944497733738497,1,NULL,'<p>阿萨德</p>','2025-06-20 14:15:11'),
(1935944510069186562,1,NULL,'<p>123</p>','2025-06-20 14:15:14'),
(1935972227751239681,1,NULL,'<p>dsa</p>','2025-06-20 16:05:22'),
(1935972738059644930,1,NULL,'<p>asd</p>','2025-06-20 16:07:24'),
(1935972758804672514,1,NULL,'<p>asd在</p>','2025-06-20 16:07:29'),
(1935975380219506690,1,NULL,'<p>？</p><p><br></p>','2025-06-20 16:17:54'),
(1935978032911265793,2,NULL,'<p>黑了</p>','2025-06-20 16:28:26'),
(1936082829647708162,1,NULL,'<h1>123</h1>','2025-06-20 23:24:52'),
(1937778914149789697,1,NULL,'<p>你好</p><p><br></p>','2025-06-25 15:44:30'),
(1937778950552154113,1,NULL,'<p>你好123</p>','2025-06-25 15:44:39'),
(1937790379833397250,2,NULL,'<p>我需要一个可乐在12-9</p>','2025-06-25 16:30:04'),
(1937894801712259074,1,NULL,'<p>asdasd</p>','2025-06-25 23:25:00'),
(1938122351189368834,2,NULL,'<p>可乐 送到12-9</p><p><br></p>','2025-06-26 14:29:12');

/*Table structure for table `computer` */

DROP TABLE IF EXISTS `computer`;

CREATE TABLE `computer` (
  `computer_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `usage_flag` int(11) NOT NULL DEFAULT '1' COMMENT '0为占用，1为空闲',
  `notes` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`computer_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1937794242967736323 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

/*Data for the table `computer` */

insert  into `computer`(`computer_id`,`usage_flag`,`notes`) values 
(1937048400687099905,1,'第一个测试'),
(1937779158786764802,1,'12-1'),
(1937785955098529794,1,'12-2'),
(1937785977328340994,1,'12-3'),
(1937785996626333698,1,'12-4'),
(1937786012933787650,1,'12-5'),
(1937786070043430914,1,'12-6'),
(1937786139341721601,1,'12-7'),
(1937786155816947713,1,'12-8'),
(1937786173433024513,1,'12-9'),
(1937786219264184322,1,'13-1'),
(1937786241070370818,1,'13-2'),
(1937786258673864706,1,'13-3'),
(1937786298582667265,1,'13-5'),
(1937786337392562178,1,'13-4'),
(1937794242967736322,1,'15-1');

/*Table structure for table `io_records` */

DROP TABLE IF EXISTS `io_records`;

CREATE TABLE `io_records` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `item_id` bigint(20) DEFAULT NULL,
  `storage_id` bigint(20) DEFAULT NULL,
  `quantity` int(11) DEFAULT NULL,
  `io_type` int(11) DEFAULT NULL COMMENT '1:入库, 0:出库',
  `record_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `operator_id` bigint(20) DEFAULT NULL,
  `note` text,
  PRIMARY KEY (`id`),
  KEY `item_id` (`item_id`),
  KEY `storage_id` (`storage_id`),
  KEY `operator_id` (`operator_id`),
  CONSTRAINT `io_records_ibfk_1` FOREIGN KEY (`item_id`) REFERENCES `items` (`id`),
  CONSTRAINT `io_records_ibfk_2` FOREIGN KEY (`storage_id`) REFERENCES `storages` (`id`),
  CONSTRAINT `io_records_ibfk_3` FOREIGN KEY (`operator_id`) REFERENCES `sys_user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1938121918832123906 DEFAULT CHARSET=utf8mb4;

/*Data for the table `io_records` */

insert  into `io_records`(`id`,`item_id`,`storage_id`,`quantity`,`io_type`,`record_time`,`operator_id`,`note`) values 
(1935943573200084993,1935943573078450178,1935943919901253633,10,1,'2025-06-20 14:11:30',NULL,'显示器'),
(1936070685342482434,1936073131460575234,1935943919901253633,0,1,'2025-06-20 22:36:36',NULL,'香香脆脆'),
(1936073131527684097,1936073131460575234,1935943919901253633,2000,1,'2025-06-20 22:46:19',NULL,'香香脆脆'),
(1936080929032404995,1936080929032404994,NULL,0,1,'2025-06-20 23:17:18',NULL,'可乐'),
(1936081965918879746,1936080929032404994,1935943919901253633,10,1,'2025-06-20 23:21:26',NULL,NULL),
(1936082284560154626,1936080929032404994,1936082224392863745,5,1,'2025-06-20 23:22:41',NULL,NULL),
(1937792746716893186,1937792746649784322,NULL,0,1,'2025-06-25 16:39:27',NULL,'嗯'),
(1937793002997256194,1937792746649784322,1936082224392863745,100,1,'2025-06-25 16:40:29',NULL,'好用'),
(1938121918832123905,1937792746649784322,1938121545199329281,200,1,'2025-06-26 14:27:28',NULL,'好多好多');

/*Table structure for table `item_types` */

DROP TABLE IF EXISTS `item_types`;

CREATE TABLE `item_types` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `DESCRIPTION` text,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1935944027304796162 DEFAULT CHARSET=utf8mb4;

/*Data for the table `item_types` */

insert  into `item_types`(`id`,`name`,`DESCRIPTION`) values 
(1,'电脑主机','高性能游戏主机'),
(2,'显示器','24寸显示器'),
(3,'耳机','有线头戴式耳机'),
(4,'鼠标','电竞鼠标'),
(5,'饮料','可乐、雪碧等'),
(6,'零食','泡面、薯片等'),
(7,'桌椅','电竞桌椅组合'),
(1935944027304796161,'键盘','键盘类型');

/*Table structure for table `items` */

DROP TABLE IF EXISTS `items`;

CREATE TABLE `items` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `type_id` bigint(20) DEFAULT NULL,
  `description` text,
  `last_updated` datetime DEFAULT NULL,
  `added_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `isDelete` int(11) DEFAULT '0',
  `storage_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `type_id` (`type_id`),
  CONSTRAINT `items_ibfk_1` FOREIGN KEY (`type_id`) REFERENCES `item_types` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1937792746649784323 DEFAULT CHARSET=utf8mb4;

/*Data for the table `items` */

insert  into `items`(`id`,`name`,`type_id`,`description`,`last_updated`,`added_time`,`isDelete`,`storage_id`) values 
(1935939857256538114,'雷蛇鼠标',4,'畅销游戏鼠标',NULL,'2025-06-20 13:56:44',1,NULL),
(1935942987926949890,'雷蛇鼠标V1',4,'电竞鼠标',NULL,'2025-06-20 14:09:11',1,NULL),
(1935943573078450178,'雷蛇显示器',2,'显示器',NULL,'2025-06-20 14:11:30',0,NULL),
(1936070685342482433,'薯片',6,'香香脆脆',NULL,'2025-06-20 22:36:36',1,NULL),
(1936073131460575234,'薯片',6,'香香脆脆',NULL,'2025-06-20 22:46:19',0,NULL),
(1936080929032404994,'可乐',6,'可乐',NULL,'2025-06-20 23:17:18',0,NULL),
(1937792746649784322,'鼠标',4,'嗯',NULL,'2025-06-25 16:39:27',0,NULL);

/*Table structure for table `record` */

DROP TABLE IF EXISTS `record`;

CREATE TABLE `record` (
  `id` bigint(20) NOT NULL,
  `user_id` bigint(20) NOT NULL COMMENT '关联sys_user表的id字段',
  `computer_id` bigint(20) NOT NULL COMMENT '关联computer表的computer_id字段',
  `start_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '开始时间，创建时自动记录当前时间',
  `end_time` datetime DEFAULT NULL COMMENT '结束时间',
  `fee` int(11) DEFAULT '0' COMMENT '费用金额，精确到小数点后两位',
  PRIMARY KEY (`id`),
  KEY `user_id` (`user_id`),
  KEY `computer_id` (`computer_id`),
  CONSTRAINT `record_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`id`),
  CONSTRAINT `record_ibfk_2` FOREIGN KEY (`computer_id`) REFERENCES `computer` (`computer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='记录表';

/*Data for the table `record` */

insert  into `record`(`id`,`user_id`,`computer_id`,`start_time`,`end_time`,`fee`) values 
(1937059497922084866,1,1937048400687099905,'2025-06-23 16:05:47',NULL,12),
(1937793669627351042,1,1937048400687099905,'2025-06-25 16:43:07',NULL,12),
(1937793697683050497,2,1937048400687099905,'2025-06-25 16:43:14',NULL,10);

/*Table structure for table `storages` */

DROP TABLE IF EXISTS `storages`;

CREATE TABLE `storages` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `address` text,
  `manager_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `manager_id` (`manager_id`),
  CONSTRAINT `storages_ibfk_1` FOREIGN KEY (`manager_id`) REFERENCES `sys_user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1938121545199329282 DEFAULT CHARSET=utf8mb4;

/*Data for the table `storages` */

insert  into `storages`(`id`,`name`,`address`,`manager_id`) values 
(1935943919901253633,'邯郸学院1','软件学院',1),
(1936082224392863745,'软件学院','邯山区',NULL),
(1938121545199329281,'软件学院001','邯郸学院软件学院',1);

/*Table structure for table `sys_user` */

DROP TABLE IF EXISTS `sys_user`;

CREATE TABLE `sys_user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `avatar_url` varchar(255) DEFAULT NULL,
  `is_verified` tinyint(1) DEFAULT '0' COMMENT '0为未实名，1为已经实名',
  `added_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `is_role` int(11) DEFAULT '1' COMMENT '0为管理员，1为普通员工',
  `balance` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=1936076080152756227 DEFAULT CHARSET=utf8mb4;

/*Data for the table `sys_user` */

insert  into `sys_user`(`id`,`username`,`password`,`phone`,`email`,`avatar_url`,`is_verified`,`added_time`,`is_role`,`balance`) values 
(1,'admin','e10adc3949ba59abbe56e057f20f883e','15630114566','123456@qq.com','https://aszxc1.oss-cn-beijing.aliyuncs.com/1750919314956_屏幕截图 2024-03-02 221848.png',1,'2025-06-20 13:55:20',0,200),
(2,'zhangsan','e10adc3949ba59abbe56e057f20f883e','15630114566','123456@qq.com','https://aszxc1.oss-cn-beijing.aliyuncs.com/1750408080035_微信图片_20250407121354.jpg',1,'2025-06-20 13:55:25',1,12),
(1935955636358144001,'aszxc','e10adc3949ba59abbe56e057f20f883e',NULL,NULL,NULL,0,'2025-06-20 14:59:27',1,50),
(1935974491937222658,'YEYI00505','202cb962ac59075b964b07152d234b70',NULL,NULL,NULL,0,'2025-06-20 16:14:22',1,50),
(1936076080152756226,'aszxc1','e10adc3949ba59abbe56e057f20f883e',NULL,NULL,NULL,0,'2025-06-20 22:58:02',1,50);

/*Table structure for table `user_auth` */

DROP TABLE IF EXISTS `user_auth`;

CREATE TABLE `user_auth` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL,
  `id_card_name` varchar(50) DEFAULT NULL,
  `id_card_number` varchar(18) DEFAULT NULL,
  `verified_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `user_auth_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1937790640513585155 DEFAULT CHARSET=utf8mb4;

/*Data for the table `user_auth` */

insert  into `user_auth`(`id`,`user_id`,`id_card_name`,`id_card_number`,`verified_at`) values 
(1937787978132983810,2,'李佳鑫','130802200305191429',NULL),
(1937790640513585154,1,'李佳鑫','130802200305161429',NULL);

/*Table structure for table `vendors` */

DROP TABLE IF EXISTS `vendors`;

CREATE TABLE `vendors` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `phone` varchar(100) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `notes` text,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1938121786149511170 DEFAULT CHARSET=utf8mb4;

/*Data for the table `vendors` */

insert  into `vendors`(`id`,`name`,`phone`,`address`,`notes`) values 
(1935944155629527042,'上海雷蛇公司','166xxx1111','上海','进货商'),
(1936082181938118658,'可口可乐公司','11111','背景',NULL),
(1938121786149511169,'百事可乐公司','13245678912','百事可乐公司','好吃美味');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
