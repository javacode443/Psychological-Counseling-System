-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: cl4954912
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `cl4954912`
--

/*!40000 DROP DATABASE IF EXISTS `cl4954912`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `cl4954912` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `cl4954912`;

--
-- Table structure for table `ceshileixing`
--

DROP TABLE IF EXISTS `ceshileixing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `ceshileixing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `ceshileixing` varchar(200) NOT NULL COMMENT '测试类型',
  PRIMARY KEY (`id`),
  UNIQUE KEY `ceshileixing` (`ceshileixing`)
) ENGINE=InnoDB AUTO_INCREMENT=107 DEFAULT CHARSET=utf8 COMMENT='测试类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ceshileixing`
--

LOCK TABLES `ceshileixing` WRITE;
/*!40000 ALTER TABLE `ceshileixing` DISABLE KEYS */;
INSERT INTO `ceshileixing` VALUES (101,'2024-03-04 13:55:02','测试类型1'),(102,'2024-03-04 13:55:02','测试类型2'),(103,'2024-03-04 13:55:02','测试类型3'),(104,'2024-03-04 13:55:02','测试类型4'),(105,'2024-03-04 13:55:02','测试类型5'),(106,'2024-03-04 13:55:02','测试类型6');
/*!40000 ALTER TABLE `ceshileixing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(100) DEFAULT NULL COMMENT '配置参数值',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'swiper1','file/swiperPicture1.jpg'),(2,'swiper2','file/swiperPicture2.jpg'),(3,'swiper3','file/swiperPicture3.jpg');
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `daxueshengxinlifenxi`
--

DROP TABLE IF EXISTS `daxueshengxinlifenxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `daxueshengxinlifenxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `leixing` varchar(200) DEFAULT NULL COMMENT '类型',
  `fenshu` int(11) DEFAULT NULL COMMENT '分数',
  `ceshishijian` datetime DEFAULT NULL COMMENT '测试时间',
  `xuehao` varchar(200) DEFAULT NULL COMMENT '学号',
  `xueshengxingming` varchar(200) DEFAULT NULL COMMENT '学生姓名',
  `yishengzhanghao` varchar(200) DEFAULT NULL COMMENT '医生账号',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1709560988498 DEFAULT CHARSET=utf8 COMMENT='大学生心理分析';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `daxueshengxinlifenxi`
--

LOCK TABLES `daxueshengxinlifenxi` WRITE;
/*!40000 ALTER TABLE `daxueshengxinlifenxi` DISABLE KEYS */;
INSERT INTO `daxueshengxinlifenxi` VALUES (161,'2024-03-04 13:55:02','心理健康',1,'2024-03-04 21:55:02','学号1','学生姓名1','医生账号1'),(162,'2024-03-04 13:55:02','心理健康',2,'2024-03-04 21:55:02','学号2','学生姓名2','医生账号2'),(163,'2024-03-04 13:55:02','心理健康',3,'2024-03-04 21:55:02','学号3','学生姓名3','医生账号3'),(164,'2024-03-04 13:55:02','应该引起关注',4,'2024-03-06 21:55:02','学号4','学生姓名4','医生账号4'),(165,'2024-03-04 13:55:02','心理健康',5,'2024-03-04 21:55:02','学号5','学生姓名5','医生账号5'),(166,'2024-03-04 13:55:02','心理健康',6,'2024-03-04 21:55:02','学号6','学生姓名6','医生账号6'),(1709560988497,'2024-03-04 14:03:07','可能心理有问题',30,'2024-03-06 22:03:07','学号1','学生姓名1','医生账号1');
/*!40000 ALTER TABLE `daxueshengxinlifenxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `exampaper`
--

DROP TABLE IF EXISTS `exampaper`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `exampaper` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `name` varchar(200) NOT NULL COMMENT '试卷名称',
  `time` int(11) NOT NULL COMMENT '考试时长(分钟)',
  `status` varchar(200) DEFAULT NULL COMMENT '试卷状态',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='心理测试';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `exampaper`
--

LOCK TABLES `exampaper` WRITE;
/*!40000 ALTER TABLE `exampaper` DISABLE KEYS */;
INSERT INTO `exampaper` VALUES (1,'2024-03-04 13:55:02','试卷1',120,'1');
/*!40000 ALTER TABLE `exampaper` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `examquestion`
--

DROP TABLE IF EXISTS `examquestion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `examquestion` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `paperid` bigint(20) NOT NULL COMMENT '试卷id（外键）',
  `papername` varchar(200) NOT NULL COMMENT '试卷名称',
  `questionname` varchar(200) NOT NULL COMMENT '试题名称',
  `options` longtext COMMENT '选项，json字符串',
  `score` bigint(20) DEFAULT NULL COMMENT '分值',
  `answer` varchar(200) DEFAULT NULL COMMENT '正确答案',
  `analysis` longtext COMMENT '答案解析',
  `type` bigint(20) DEFAULT NULL COMMENT '试题类型',
  `sequence` bigint(20) DEFAULT NULL COMMENT '试题排序，值越大排越前面',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8 COMMENT='试题管理';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `examquestion`
--

LOCK TABLES `examquestion` WRITE;
/*!40000 ALTER TABLE `examquestion` DISABLE KEYS */;
INSERT INTO `examquestion` VALUES (1,'2024-03-04 13:55:02',1,'试卷1','1+1等于多少?','[{\"text\":\"2\",\"code\":\"A\"},{\"text\":\"11\",\"code\":\"B\"},{\"text\":\"十\",\"code\":\"C\"},{\"text\":\"王\",\"code\":\"D\"}]',20,'A','2',0,1),(2,'2024-03-04 13:55:02',1,'试卷1','2-1等于1，对吗?','[{\"text\":\"对\",\"code\":\"A\"},{\"text\":\"错\",\"code\":\"B\"}]',20,'A','2-1等于1',2,2),(3,'2024-03-04 13:55:02',1,'试卷1','下面哪些数是质数？。','[{\"text\":\"2\",\"code\":\"A\"},{\"text\":\"3\",\"code\":\"B\"},{\"text\":\"4\",\"code\":\"C\"},{\"text\":\"5\",\"code\":\"D\"}]',30,'A,B,D','2,3,5属于质数',1,3),(4,'2024-03-04 13:55:02',1,'试卷1','最小的自然是( )。','[]',30,'0','最小的自然数是0',3,4);
/*!40000 ALTER TABLE `examquestion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `examrecord`
--

DROP TABLE IF EXISTS `examrecord`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `examrecord` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) NOT NULL COMMENT '用户名',
  `paperid` bigint(20) NOT NULL COMMENT '试卷id（外键）',
  `papername` varchar(200) NOT NULL COMMENT '试卷名称',
  `questionid` bigint(20) NOT NULL COMMENT '试题id（外键）',
  `questionname` varchar(200) NOT NULL COMMENT '试题名称',
  `options` longtext COMMENT '选项，json字符串',
  `score` bigint(20) DEFAULT NULL COMMENT '分值',
  `answer` varchar(200) DEFAULT NULL COMMENT '正确答案',
  `analysis` longtext COMMENT '答案解析',
  `myscore` bigint(20) DEFAULT NULL COMMENT '试题得分',
  `myanswer` varchar(200) DEFAULT NULL COMMENT '考生答案',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='测试记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `examrecord`
--

LOCK TABLES `examrecord` WRITE;
/*!40000 ALTER TABLE `examrecord` DISABLE KEYS */;
/*!40000 ALTER TABLE `examrecord` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `fudaoyuan`
--

DROP TABLE IF EXISTS `fudaoyuan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `fudaoyuan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `fudaoyuanzhanghao` varchar(200) NOT NULL COMMENT '辅导员账号',
  `mima` varchar(200) NOT NULL COMMENT '密码',
  `fudaoyuanxingming` varchar(200) NOT NULL COMMENT '辅导员姓名',
  `touxiang` longtext COMMENT '头像',
  `xingbie` varchar(200) DEFAULT NULL COMMENT '性别',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  PRIMARY KEY (`id`),
  UNIQUE KEY `fudaoyuanzhanghao` (`fudaoyuanzhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=127 DEFAULT CHARSET=utf8 COMMENT='辅导员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `fudaoyuan`
--

LOCK TABLES `fudaoyuan` WRITE;
/*!40000 ALTER TABLE `fudaoyuan` DISABLE KEYS */;
INSERT INTO `fudaoyuan` VALUES (121,'2024-03-04 13:55:02','辅导员账号1','123456','辅导员姓名1','file/fudaoyuanTouxiang1.jpg','男','19819881111'),(122,'2024-03-04 13:55:02','辅导员账号2','123456','辅导员姓名2','file/fudaoyuanTouxiang2.jpg','男','19819881112'),(123,'2024-03-04 13:55:02','辅导员账号3','123456','辅导员姓名3','file/fudaoyuanTouxiang3.jpg','男','19819881113'),(124,'2024-03-04 13:55:02','辅导员账号4','123456','辅导员姓名4','file/fudaoyuanTouxiang4.jpg','男','19819881114'),(125,'2024-03-04 13:55:02','辅导员账号5','123456','辅导员姓名5','file/fudaoyuanTouxiang5.jpg','男','19819881115'),(126,'2024-03-04 13:55:02','辅导员账号6','123456','辅导员姓名6','file/fudaoyuanTouxiang6.jpg','男','19819881116');
/*!40000 ALTER TABLE `fudaoyuan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiaolvziceliang`
--

DROP TABLE IF EXISTS `jiaolvziceliang`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiaolvziceliang` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `fenshu` int(11) DEFAULT NULL COMMENT '分数',
  `ceshishijian` datetime DEFAULT NULL COMMENT '测试时间',
  `xuehao` varchar(200) DEFAULT NULL COMMENT '学号',
  `xueshengxingming` varchar(200) DEFAULT NULL COMMENT '学生姓名',
  `yishengzhanghao` varchar(200) DEFAULT NULL COMMENT '医生账号',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1709560964116 DEFAULT CHARSET=utf8 COMMENT='焦虑自测量';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiaolvziceliang`
--

LOCK TABLES `jiaolvziceliang` WRITE;
/*!40000 ALTER TABLE `jiaolvziceliang` DISABLE KEYS */;
INSERT INTO `jiaolvziceliang` VALUES (181,'2024-03-04 13:55:02',1,'2024-03-05 21:55:02','学号1','学生姓名1','医生账号1'),(182,'2024-03-04 13:55:02',2,'2024-03-04 21:55:02','学号2','学生姓名2','医生账号2'),(183,'2024-03-04 13:55:02',3,'2024-03-04 21:55:02','学号3','学生姓名3','医生账号3'),(184,'2024-03-04 13:55:02',4,'2024-03-06 21:55:02','学号4','学生姓名4','医生账号4'),(185,'2024-03-04 13:55:02',5,'2024-03-04 21:55:02','学号5','学生姓名5','医生账号5'),(186,'2024-03-04 13:55:02',6,'2024-03-04 21:55:02','学号6','学生姓名6','医生账号6'),(1709560964115,'2024-03-04 14:02:44',20,'2024-03-04 22:02:47','学号1','学生姓名1','医生账号1');
/*!40000 ALTER TABLE `jiaolvziceliang` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiarushenqing`
--

DROP TABLE IF EXISTS `jiarushenqing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiarushenqing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shetuanbianhao` varchar(200) NOT NULL COMMENT '社团编号',
  `shetuanmingcheng` varchar(200) DEFAULT NULL COMMENT '社团名称',
  `shetuanxingzhi` varchar(200) DEFAULT NULL COMMENT '社团性质',
  `fuzeren` varchar(200) DEFAULT NULL COMMENT '负责人',
  `chenglishijian` date DEFAULT NULL COMMENT '成立时间',
  `shetuanrenshu` varchar(200) DEFAULT NULL COMMENT '社团人数',
  `shetuanjianjie` longtext COMMENT '社团简介',
  `xuehao` varchar(200) DEFAULT NULL COMMENT '学号',
  `sfsh` varchar(200) DEFAULT NULL COMMENT '是否审核',
  `shhf` longtext COMMENT '回复内容',
  `xueshengxingming` varchar(200) DEFAULT NULL COMMENT '学生姓名',
  PRIMARY KEY (`id`),
  UNIQUE KEY `shetuanbianhao` (`shetuanbianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=147 DEFAULT CHARSET=utf8 COMMENT='加入申请';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiarushenqing`
--

LOCK TABLES `jiarushenqing` WRITE;
/*!40000 ALTER TABLE `jiarushenqing` DISABLE KEYS */;
INSERT INTO `jiarushenqing` VALUES (141,'2024-03-04 13:55:02','1111111111','社团名称1','社团性质1','负责人1','2024-03-04','社团人数1','社团简介1','学号1','是','','学生姓名1'),(142,'2024-03-04 13:55:02','2222222222','社团名称2','社团性质2','负责人2','2024-03-04','社团人数2','社团简介2','学号2','是','','学生姓名2'),(143,'2024-03-04 13:55:02','3333333333','社团名称3','社团性质3','负责人3','2024-03-04','社团人数3','社团简介3','学号3','是','','学生姓名3'),(144,'2024-03-04 13:55:02','4444444444','社团名称4','社团性质4','负责人4','2024-03-04','社团人数4','社团简介4','学号4','是','','学生姓名4'),(145,'2024-03-04 13:55:02','5555555555','社团名称5','社团性质5','负责人5','2024-03-04','社团人数5','社团简介5','学号5','是','','学生姓名5'),(146,'2024-03-04 13:55:02','6666666666','社团名称6','社团性质6','负责人6','2024-03-04','社团人数6','社团简介6','学号6','是','','学生姓名6');
/*!40000 ALTER TABLE `jiarushenqing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `menu`
--

DROP TABLE IF EXISTS `menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `menu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `menujson` longtext COMMENT '菜单',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='菜单';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `menu`
--

LOCK TABLES `menu` WRITE;
/*!40000 ALTER TABLE `menu` DISABLE KEYS */;
INSERT INTO `menu` VALUES (1,'2024-03-04 13:55:02','[{\"backMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"心理测试\",\"tableName\":\"exampaper\"},{\"appFrontIcon\":\"cuIcon-album\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"打印\",\"导出\"],\"menu\":\"试题管理\",\"menuJump\":\"列表\",\"tableName\":\"examquestion\"},{\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"试卷列表\",\"menuJump\":\"12\",\"tableName\":\"exampaper\"},{\"appFrontIcon\":\"cuIcon-news\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"测试记录\",\"tableName\":\"examrecord\"}],\"fontClass\":\"icon-common44\",\"menu\":\"考试管理\",\"unicode\":\"&#xef28;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"社团招新\",\"menuJump\":\"列表\",\"tableName\":\"shetuanzhaoxin\"},{\"appFrontIcon\":\"cuIcon-addressbook\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"审核\"],\"menu\":\"加入申请\",\"menuJump\":\"列表\",\"tableName\":\"jiarushenqing\"}],\"fontClass\":\"icon-common44\",\"menu\":\"社团招新管理\",\"unicode\":\"&#xef28;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-discover\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"预约医生\",\"menuJump\":\"列表\",\"tableName\":\"yuyueyisheng\"}],\"fontClass\":\"icon-user7\",\"menu\":\"预约医生\",\"unicode\":\"&#xef9d;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-paint\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"症状自测量\"],\"menu\":\"症状自测量\",\"menuJump\":\"列表\",\"tableName\":\"zhengzhuangziceliang\"}],\"fontClass\":\"icon-common6\",\"menu\":\"症状自测量管理\",\"unicode\":\"&#xedad;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"类型统计\",\"班级类型\",\"职业兴趣类型统计\"],\"menu\":\"职业兴趣分析\",\"menuJump\":\"列表\",\"tableName\":\"zhiyexingqufenxi\"}],\"fontClass\":\"icon-common13\",\"menu\":\"职业兴趣分析管理\",\"unicode\":\"&#xedf7;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-shop\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"轮播图\",\"menuJump\":\"列表\",\"tableName\":\"config\"}],\"fontClass\":\"icon-common23\",\"menu\":\"轮播图管理\",\"unicode\":\"&#xee05;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-brand\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"职业规划\",\"menuJump\":\"列表\",\"tableName\":\"zhiyeguihua\"}],\"fontClass\":\"icon-common9\",\"menu\":\"职业规划管理\",\"unicode\":\"&#xedc9;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-form\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"焦虑自测量\"],\"menu\":\"焦虑自测量\",\"menuJump\":\"列表\",\"tableName\":\"jiaolvziceliang\"}],\"fontClass\":\"icon-common13\",\"menu\":\"焦虑自测量管理\",\"unicode\":\"&#xedf7;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-explore\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"类型统计\",\"分数分析\"],\"menu\":\"大学生心理分析\",\"menuJump\":\"列表\",\"tableName\":\"daxueshengxinlifenxi\"}],\"fontClass\":\"icon-common35\",\"menu\":\"大学生心理分析管理\",\"unicode\":\"&#xee8c;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-paint\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"抑郁自测量\"],\"menu\":\"抑郁自测量\",\"menuJump\":\"列表\",\"tableName\":\"yiyuziceliang\"}],\"fontClass\":\"icon-common1\",\"menu\":\"抑郁自测量管理\",\"unicode\":\"&#xeda3;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-news\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"数据分析\",\"menuJump\":\"列表\",\"tableName\":\"shujufenxi\"},{\"appFrontIcon\":\"cuIcon-skin\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"测试类型\",\"menuJump\":\"列表\",\"tableName\":\"ceshileixing\"}],\"fontClass\":\"icon-common30\",\"menu\":\"数据分析\",\"unicode\":\"&#xee30;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-album\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"学生\",\"menuJump\":\"列表\",\"tableName\":\"xuesheng\"},{\"appFrontIcon\":\"cuIcon-rank\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"心理医生\",\"menuJump\":\"列表\",\"tableName\":\"xinliyisheng\"},{\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"辅导员\",\"menuJump\":\"列表\",\"tableName\":\"fudaoyuan\"}],\"fontClass\":\"icon-user1\",\"menu\":\"用户管理\",\"unicode\":\"&#xef97;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-rank\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common44\",\"menu\":\"试卷列表\",\"menuJump\":\"12\",\"tableName\":\"exampaper\",\"unicode\":\"&#xef28;\"}],\"fontClass\":\"icon-common44\",\"menu\":\"考试管理\",\"unicode\":\"&#xef28;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"查看\"],\"menu\":\"内容推荐\",\"menuJump\":\"列表\",\"tableName\":\"news\"}],\"menu\":\"内容推荐\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-qrcode\",\"buttons\":[\"查看\",\"加入申请\"],\"menu\":\"社团招新\",\"menuJump\":\"列表\",\"tableName\":\"shetuanzhaoxin\"}],\"menu\":\"社团招新管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-vipcard\",\"buttons\":[\"查看\",\"预约\"],\"menu\":\"心理医生\",\"menuJump\":\"列表\",\"tableName\":\"xinliyisheng\"}],\"menu\":\"心理医生管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-pay\",\"buttons\":[\"查看\"],\"menu\":\"数据分析\",\"menuJump\":\"列表\",\"tableName\":\"shujufenxi\"}],\"menu\":\"数据分析\"}],\"hasBackLogin\":\"是\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"否\",\"hasFrontRegister\":\"否\",\"roleName\":\"管理员\",\"tableName\":\"users\"},{\"backMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-news\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"测试记录\",\"tableName\":\"examrecord\"}],\"fontClass\":\"icon-common44\",\"menu\":\"考试管理\",\"unicode\":\"&#xef28;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-addressbook\",\"buttons\":[\"查看\",\"修改\",\"删除\"],\"menu\":\"加入申请\",\"menuJump\":\"列表\",\"tableName\":\"jiarushenqing\"}],\"fontClass\":\"icon-common44\",\"menu\":\"社团招新管理\",\"unicode\":\"&#xef28;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-discover\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"预约医生\",\"menuJump\":\"列表\",\"tableName\":\"yuyueyisheng\"}],\"fontClass\":\"icon-user7\",\"menu\":\"预约医生\",\"unicode\":\"&#xef9d;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-brand\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"职业规划\",\"menuJump\":\"列表\",\"tableName\":\"zhiyeguihua\"}],\"fontClass\":\"icon-common9\",\"menu\":\"职业规划管理\",\"unicode\":\"&#xedc9;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-rank\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common44\",\"menu\":\"试卷列表\",\"menuJump\":\"12\",\"tableName\":\"exampaper\",\"unicode\":\"&#xef28;\"}],\"fontClass\":\"icon-common44\",\"menu\":\"考试管理\",\"unicode\":\"&#xef28;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"查看\"],\"menu\":\"内容推荐\",\"menuJump\":\"列表\",\"tableName\":\"news\"}],\"menu\":\"内容推荐\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-qrcode\",\"buttons\":[\"查看\",\"加入申请\"],\"menu\":\"社团招新\",\"menuJump\":\"列表\",\"tableName\":\"shetuanzhaoxin\"}],\"menu\":\"社团招新管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-vipcard\",\"buttons\":[\"查看\",\"预约\"],\"menu\":\"心理医生\",\"menuJump\":\"列表\",\"tableName\":\"xinliyisheng\"}],\"menu\":\"心理医生管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-pay\",\"buttons\":[\"查看\"],\"menu\":\"数据分析\",\"menuJump\":\"列表\",\"tableName\":\"shujufenxi\"}],\"menu\":\"数据分析\"}],\"hasBackLogin\":\"否\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"是\",\"hasFrontRegister\":\"是\",\"roleName\":\"学生\",\"tableName\":\"xuesheng\"},{\"backMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-news\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"测试记录\",\"tableName\":\"examrecord\"}],\"fontClass\":\"icon-common44\",\"menu\":\"考试管理\",\"unicode\":\"&#xef28;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-explore\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"内容推荐\",\"menuJump\":\"列表\",\"tableName\":\"news\"}],\"fontClass\":\"icon-common19\",\"menu\":\"内容推荐\",\"unicode\":\"&#xee00;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-discover\",\"buttons\":[\"查看\",\"删除\",\"审核\"],\"menu\":\"预约医生\",\"menuJump\":\"列表\",\"tableName\":\"yuyueyisheng\"}],\"fontClass\":\"icon-user7\",\"menu\":\"预约医生\",\"unicode\":\"&#xef9d;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-paint\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"症状自测量\"],\"menu\":\"症状自测量\",\"menuJump\":\"列表\",\"tableName\":\"zhengzhuangziceliang\"}],\"fontClass\":\"icon-common6\",\"menu\":\"症状自测量管理\",\"unicode\":\"&#xedad;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"类型统计\",\"班级类型\",\"职业兴趣类型统计\"],\"menu\":\"职业兴趣分析\",\"menuJump\":\"列表\",\"tableName\":\"zhiyexingqufenxi\"}],\"fontClass\":\"icon-common13\",\"menu\":\"职业兴趣分析管理\",\"unicode\":\"&#xedf7;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-form\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"焦虑自测量\"],\"menu\":\"焦虑自测量\",\"menuJump\":\"列表\",\"tableName\":\"jiaolvziceliang\"}],\"fontClass\":\"icon-common13\",\"menu\":\"焦虑自测量管理\",\"unicode\":\"&#xedf7;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-explore\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"类型统计\",\"分数分析\"],\"menu\":\"大学生心理分析\",\"menuJump\":\"列表\",\"tableName\":\"daxueshengxinlifenxi\"}],\"fontClass\":\"icon-common35\",\"menu\":\"大学生心理分析管理\",\"unicode\":\"&#xee8c;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-paint\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"抑郁自测量\"],\"menu\":\"抑郁自测量\",\"menuJump\":\"列表\",\"tableName\":\"yiyuziceliang\"}],\"fontClass\":\"icon-common1\",\"menu\":\"抑郁自测量管理\",\"unicode\":\"&#xeda3;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-rank\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common44\",\"menu\":\"试卷列表\",\"menuJump\":\"12\",\"tableName\":\"exampaper\",\"unicode\":\"&#xef28;\"}],\"fontClass\":\"icon-common44\",\"menu\":\"考试管理\",\"unicode\":\"&#xef28;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"查看\"],\"menu\":\"内容推荐\",\"menuJump\":\"列表\",\"tableName\":\"news\"}],\"menu\":\"内容推荐\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-qrcode\",\"buttons\":[\"查看\",\"加入申请\"],\"menu\":\"社团招新\",\"menuJump\":\"列表\",\"tableName\":\"shetuanzhaoxin\"}],\"menu\":\"社团招新管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-vipcard\",\"buttons\":[\"查看\",\"预约\"],\"menu\":\"心理医生\",\"menuJump\":\"列表\",\"tableName\":\"xinliyisheng\"}],\"menu\":\"心理医生管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-pay\",\"buttons\":[\"查看\"],\"menu\":\"数据分析\",\"menuJump\":\"列表\",\"tableName\":\"shujufenxi\"}],\"menu\":\"数据分析\"}],\"hasBackLogin\":\"是\",\"hasBackRegister\":\"是\",\"hasFrontLogin\":\"否\",\"hasFrontRegister\":\"否\",\"roleName\":\"心理医生\",\"tableName\":\"xinliyisheng\"},{\"backMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-news\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"测试记录\",\"tableName\":\"examrecord\"}],\"fontClass\":\"icon-common44\",\"menu\":\"考试管理\",\"unicode\":\"&#xef28;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-explore\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"内容推荐\",\"menuJump\":\"列表\",\"tableName\":\"news\"}],\"fontClass\":\"icon-common19\",\"menu\":\"内容推荐\",\"unicode\":\"&#xee00;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-explore\",\"buttons\":[\"查看\",\"删除\",\"类型统计\",\"分数分析\"],\"menu\":\"大学生心理分析\",\"menuJump\":\"列表\",\"tableName\":\"daxueshengxinlifenxi\"}],\"fontClass\":\"icon-common35\",\"menu\":\"大学生心理分析管理\",\"unicode\":\"&#xee8c;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-paint\",\"buttons\":[\"查看\",\"删除\",\"抑郁自测量\"],\"menu\":\"抑郁自测量\",\"menuJump\":\"列表\",\"tableName\":\"yiyuziceliang\"}],\"fontClass\":\"icon-common1\",\"menu\":\"抑郁自测量管理\",\"unicode\":\"&#xeda3;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-paint\",\"buttons\":[\"查看\",\"删除\",\"症状自测量\"],\"menu\":\"症状自测量\",\"menuJump\":\"列表\",\"tableName\":\"zhengzhuangziceliang\"}],\"fontClass\":\"icon-common6\",\"menu\":\"症状自测量管理\",\"unicode\":\"&#xedad;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"查看\",\"删除\",\"类型统计\",\"班级类型\",\"职业兴趣类型统计\"],\"menu\":\"职业兴趣分析\",\"menuJump\":\"列表\",\"tableName\":\"zhiyexingqufenxi\"}],\"fontClass\":\"icon-common13\",\"menu\":\"职业兴趣分析管理\",\"unicode\":\"&#xedf7;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-brand\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"职业规划\",\"menuJump\":\"列表\",\"tableName\":\"zhiyeguihua\"}],\"fontClass\":\"icon-common9\",\"menu\":\"职业规划管理\",\"unicode\":\"&#xedc9;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-form\",\"buttons\":[\"查看\",\"删除\",\"焦虑自测量\"],\"menu\":\"焦虑自测量\",\"menuJump\":\"列表\",\"tableName\":\"jiaolvziceliang\"}],\"fontClass\":\"icon-common13\",\"menu\":\"焦虑自测量管理\",\"unicode\":\"&#xedf7;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-album\",\"buttons\":[\"查看\"],\"menu\":\"学生\",\"menuJump\":\"列表\",\"tableName\":\"xuesheng\"}],\"fontClass\":\"icon-user1\",\"menu\":\"用户管理\",\"unicode\":\"&#xef97;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-rank\",\"buttons\":[\"查看\"],\"fontClass\":\"icon-common44\",\"menu\":\"试卷列表\",\"menuJump\":\"12\",\"tableName\":\"exampaper\",\"unicode\":\"&#xef28;\"}],\"fontClass\":\"icon-common44\",\"menu\":\"考试管理\",\"unicode\":\"&#xef28;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"查看\"],\"menu\":\"内容推荐\",\"menuJump\":\"列表\",\"tableName\":\"news\"}],\"menu\":\"内容推荐\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-qrcode\",\"buttons\":[\"查看\",\"加入申请\"],\"menu\":\"社团招新\",\"menuJump\":\"列表\",\"tableName\":\"shetuanzhaoxin\"}],\"menu\":\"社团招新管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-vipcard\",\"buttons\":[\"查看\",\"预约\"],\"menu\":\"心理医生\",\"menuJump\":\"列表\",\"tableName\":\"xinliyisheng\"}],\"menu\":\"心理医生管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-pay\",\"buttons\":[\"查看\"],\"menu\":\"数据分析\",\"menuJump\":\"列表\",\"tableName\":\"shujufenxi\"}],\"menu\":\"数据分析\"}],\"hasBackLogin\":\"是\",\"hasBackRegister\":\"是\",\"hasFrontLogin\":\"否\",\"hasFrontRegister\":\"否\",\"roleName\":\"辅导员\",\"tableName\":\"fudaoyuan\"}]');
/*!40000 ALTER TABLE `menu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `news`
--

DROP TABLE IF EXISTS `news`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `news` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(200) NOT NULL COMMENT '标题',
  `introduction` longtext COMMENT '简介',
  `picture` longtext NOT NULL COMMENT '图片',
  `content` longtext NOT NULL COMMENT '内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=97 DEFAULT CHARSET=utf8 COMMENT='内容推荐';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `news`
--

LOCK TABLES `news` WRITE;
/*!40000 ALTER TABLE `news` DISABLE KEYS */;
INSERT INTO `news` VALUES (91,'2024-03-04 13:55:02','青花瓷','素胚勾勒出青花笔锋浓转淡，瓶身描绘的牡丹一如你初妆，冉冉檀香透过窗心事我了然，宣上走笔至此搁一半，釉色渲染仕女图韵味被私藏，而你嫣然的一笑如含苞待放，你的美缕飘散，去到我去不了的地方，天青色等烟雨 而我在等你，炊烟袅袅升起','file/newsPicture1.jpg','素胚勾勒出青花笔锋浓转淡，瓶身描绘的牡丹一如你初妆，冉冉檀香透过窗心事我了然，宣上走笔至此搁一半，釉色渲染仕女图韵味被私藏，而你嫣然的一笑如含苞待放，你的美缕飘散，去到我去不了的地方，天青色等烟雨 而我在等你，炊烟袅袅升起， 隔江千万里，在瓶底书前朝的飘逸，就当我为遇见你伏笔，天青色等烟雨， 而我在等你，月色被打捞起， 晕开了局，如传世的青花瓷自顾自美丽，你眼带笑意，色白花青的锦鲤跃然于碗底，临摹宋体落款时却惦记着你，你隐藏在窑烧里千年的秘密，极细腻犹如绣花针落地，帘外芭蕉惹骤雨门环惹铜绿，而我路过那江南小镇惹了你，在泼墨山水画里，你从墨色深处被隐去，天青色等烟雨 ，而我在等你，炊烟袅袅升起 ，隔江千万里，在瓶底书汉隶仿前朝的飘逸，就当我为遇见你伏笔，天色等烟雨 ，而我在等你，月色被打捞起， 晕开了结局，如传世的青花瓷自顾自美丽，你眼带笑意，天青色等烟雨 ，而我在等你，炊烟袅袅升起 ，隔江千万里，在瓶底书汉隶仿前朝的飘逸，就当我为遇见你伏笔，天青色等烟雨， 而我在等你，月色被打捞起 ，晕开了结局，如传世的青花瓷自顾自美丽，你眼带笑意。'),(92,'2024-03-04 13:55:02','理想三旬','雨后有车驶来，驶过暮色苍白，旧铁皮往南开，恋人已不在，收听浓烟下的，诗歌电台，不动情的咳嗽，至少看起来，归途也还可爱，琴弦少了姿态，再不见那夜里，听歌的小孩，时光匆匆独白，将颠沛磨成卡带，已枯倦的情怀，踏碎成年代，就老去吧，孤独别醒来，你渴望的离开，只是无处停摆，就歌唱吧，眼睛眯起来，而热泪的崩坏，只是没抵达的存在','file/newsPicture2.jpg','雨后有车驶来，驶过暮色苍白，旧铁皮往南开，恋人已不在，收听浓烟下的，诗歌电台，不动情的咳嗽，至少看起来，归途也还可爱，琴弦少了姿态，再不见那夜里，听歌的小孩，时光匆匆独白，将颠沛磨成卡带，已枯倦的情怀，踏碎成年代，就老去吧，孤独别醒来，你渴望的离开，只是无处停摆，就歌唱吧，眼睛眯起来，而热泪的崩坏，只是没抵达的存在，青春又醉倒在，籍籍无名的怀，靠嬉笑来虚度，聚散得慷慨，辗转却去不到，对的站台，如果漂泊是成长，必经的路牌，你迷醒岁月中，那贫瘠的未来，像遗憾季节里，未结果的爱，弄脏了每一页诗，吻最疼痛的告白，而风声吹到这，已不需要释怀，就老去吧，孤独别醒来，渴望的离开只是无处停摆就歌唱吧，眼睛眯起来而热泪的崩坏，只是没抵达的存在，就甜蜜地忍耐，繁星润湿窗台，光影跳动着像在，困倦里说爱，再无谓的感慨，以为明白，梦倒塌的地方，今已爬满青苔。'),(93,'2024-03-04 13:55:02','七里香','窗外的麻雀在电线杆上多嘴，你说这一句很有夏天的感觉，手中的铅笔在纸上来来回回，我用几行字形容你是我的谁，秋刀鱼的滋味猫跟你都想了解，初恋的香味就这样被我们寻回，那温暖的阳光像刚摘的鲜艳草莓，你说你舍不得吃掉这一种感觉，雨下整夜我的爱溢出就像雨水，院子落叶跟我的思念厚厚一叠','file/newsPicture3.jpg','窗外的麻雀在电线杆上多嘴，你说这一句很有夏天的感觉，手中的铅笔在纸上来来回回，我用几行字形容你是我的谁，秋刀鱼的滋味猫跟你都想了解，初恋的香味就这样被我们寻回，那温暖的阳光像刚摘的鲜艳草莓，你说你舍不得吃掉这一种感觉，雨下整夜我的爱溢出就像雨水，院子落叶跟我的思念厚厚一叠，几句是非也无法将我的热情冷却，你出现在我诗的每一页，雨下整夜我的爱溢出就像雨水，窗台蝴蝶像诗里纷飞的美丽章节，我接着写，把永远爱你写进诗的结尾，你是我唯一想要的了解，雨下整夜我的爱溢出就像雨水，院子落叶跟我的思念厚厚一叠，几句是非也无法将我的热情冷却，你出现在我诗的每一页，那饱满的稻穗幸福了这个季节，而你的脸颊像田里熟透的番茄，你突然对我说七里香的名字很美，我此刻却只想亲吻你倔强的嘴，雨下整夜我的爱溢出就像雨水，院子落叶跟我的思念厚厚一叠，几句是非也无法将我的热情冷却，你出现在我诗的每一页，整夜我的爱溢出就像雨水，窗台蝴蝶像诗里纷飞的美丽章节，我接着写，把永远爱你写进诗的结尾，是我唯一想要的了解。'),(94,'2024-03-04 13:55:02','江南','风到这里就是粘，粘住过客的思念，雨到了这里缠成线，缠着我们流连人世间，你在身边就是缘，缘分写在三生石上面，爱有万分之一甜，宁愿我就葬在这一点，圈圈圆圆圈圈，天天年年天天的我，深深看你的脸，生气的温柔，埋怨的温柔的脸','file/newsPicture4.jpg','风到这里就是粘，粘住过客的思念，雨到了这里缠成线，缠着我们流连人世间，你在身边就是缘，缘分写在三生石上面，爱有万分之一甜，宁愿我就葬在这一点，圈圈圆圆圈圈，天天年年天天的我，深深看你的脸，生气的温柔，埋怨的温柔的脸，不懂爱恨情愁煎熬的我们，都以为相爱就像风云的善变，相信爱一天抵过永远，在这一刹那冻结了时间，不懂怎么表现温柔的我们，还以为殉情只是古老的传言，离愁能有多痛痛有多浓，当梦被埋在江南烟雨中，心碎了才懂，圈圈圆圆圈圈，天天年年天天的我，深深看你的脸，生气的温柔，埋怨的温柔的脸，不懂爱恨情愁煎熬的我们，都以为相爱就像风云的善变，相信爱一天 抵过永远，在这一刹那冻结了时间，不懂怎么表现温柔的我们，还以为殉情只是古老的传言，离愁能有多痛 痛有多浓，当梦被埋在江南烟雨中，心碎了才懂，相信爱一天抵过永远。在这一刹那冻结了时间，不懂怎么表现温柔的我们，还以为殉情只是古老的传言，离愁能有多痛 痛有多浓，当梦被埋在江南烟雨中，心碎了才懂。'),(95,'2024-03-04 13:55:02','那些你很冒险的梦','当两颗心开始震动，当你瞳孔学会闪躲，当爱慢慢被遮住只剩下黑，距离像影子被拉拖，当爱的故事剩听说，我找不到你单纯的面孔，当生命每分每秒都为你转动，心多执着就加倍心痛，那些你很冒险的梦， 我陪你去疯，折纸飞机碰到雨天终究会坠落','file/newsPicture5.jpg','当两颗心开始震动，当你瞳孔学会闪躲，当爱慢慢被遮住只剩下黑，距离像影子被拉拖，当爱的故事剩听说，我找不到你单纯的面孔，当生命每分每秒都为你转动，心多执着就加倍心痛，那些你很冒险的梦， 我陪你去疯，折纸飞机碰到雨天终究会坠落，太残忍的话我直说 因为爱很重，你却不想懂 只往反方向走，当爱的故事剩听说，我找不到你单纯的面孔，当生命每分每秒都为你转动，心有多执着就加倍心痛，那些你很冒险的梦 我陪你去疯，折纸飞机 碰到雨天 终究会坠落，太残忍的话我直说 因为爱很重，你却不想懂 只往反方向走，我不想放手 你松开的左手，你爱的放纵 我白不回天空，我输了 累了，但你再也 不回头，那些你很冒险的梦 我陪你去疯，折纸飞机 碰到雨天 终究会坠落，太残忍的话我直说 因为爱很重，你却不想懂 只往反方向走，你真的不懂 我的爱已降落。'),(96,'2024-03-04 13:55:02','孤勇者','都，是勇敢的，你额头的伤口 你的 不同 你犯的错，都 不必隐藏，你破旧的玩偶 你的 面具 你的自我，他们说 要带着光 驯服每一头怪兽，他们说 要缝好你的伤，没有人爱小丑 为何孤独 不可 光荣，人只有不完美 值得歌颂，谁说污泥满身的不算英雄，爱你孤身走暗巷，爱你不跪的模样，爱你对峙过绝望','file/newsPicture6.jpg','都，是勇敢的，你额头的伤口 你的 不同 你犯的错，都 不必隐藏，你破旧的玩偶 你的 面具 你的自我，他们说 要带着光 驯服每一头怪兽，他们说 要缝好你的伤，没有人爱小丑 为何孤独 不可 光荣，人只有不完美 值得歌颂，谁说污泥满身的不算英雄，爱你孤身走暗巷，爱你不跪的模样，爱你对峙过绝望，不肯哭一场，爱你破烂的衣裳，却敢堵命运的枪，爱你和我那么像，缺口都一样，去吗 配吗 这褴褛的披风，战吗 战啊 以最卑微的梦，致那黑夜中的呜咽与怒吼，谁说站在光里的才算英雄，他们说 要戒了你的狂，就像擦掉了污垢，他们说 要顺台阶而上，而代价是低头，那就让我 不可 乘风，你一样骄傲着 那种孤勇，谁说对弈平凡的不算英雄，爱你孤身走暗巷 爱你不跪的模样，爱你对峙过绝望 不肯哭一场，爱你破烂的衣裳 却敢堵命运的枪，爱你和我那么像 缺口都一样，去吗 配吗 这褴褛的披风，战吗 战啊 以最卑微的梦，致那黑夜中的呜咽与怒吼，谁说站在光里的才算英雄，你的斑驳 与众不同 与众不同，你的沉默 震耳欲聋 震耳欲聋，You Are The Hero，爱你孤身走暗巷 爱你不跪的模样，爱你对峙过绝望 不肯哭一场，爱你来自于蛮荒 一生不借谁的光，你将造你的城邦 在废墟之上，去吗 去啊 以最卑微的梦，战吗 战啊 以最孤高的梦，致那黑夜中的呜咽与怒吼，谁说站在光里的才算英雄。');
/*!40000 ALTER TABLE `news` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shetuanzhaoxin`
--

DROP TABLE IF EXISTS `shetuanzhaoxin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shetuanzhaoxin` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shetuanbianhao` varchar(200) NOT NULL COMMENT '社团编号',
  `shetuanmingcheng` varchar(200) DEFAULT NULL COMMENT '社团名称',
  `tupian` longtext COMMENT '图片',
  `shetuanxingzhi` varchar(200) DEFAULT NULL COMMENT '社团性质',
  `fuzeren` varchar(200) DEFAULT NULL COMMENT '负责人',
  `chenglishijian` date DEFAULT NULL COMMENT '成立时间',
  `shetuanrenshu` varchar(200) DEFAULT NULL COMMENT '社团人数',
  `shetuanjianjie` longtext COMMENT '社团简介',
  PRIMARY KEY (`id`),
  UNIQUE KEY `shetuanbianhao` (`shetuanbianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=137 DEFAULT CHARSET=utf8 COMMENT='社团招新';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shetuanzhaoxin`
--

LOCK TABLES `shetuanzhaoxin` WRITE;
/*!40000 ALTER TABLE `shetuanzhaoxin` DISABLE KEYS */;
INSERT INTO `shetuanzhaoxin` VALUES (131,'2024-03-04 13:55:02','1111111111','社团名称1','file/shetuanzhaoxinTupian1.jpg,file/shetuanzhaoxinTupian2.jpg,file/shetuanzhaoxinTupian3.jpg','社团性质1','负责人1','2024-03-04','社团人数1','社团简介1'),(132,'2024-03-04 13:55:02','2222222222','社团名称2','file/shetuanzhaoxinTupian2.jpg,file/shetuanzhaoxinTupian3.jpg,file/shetuanzhaoxinTupian4.jpg','社团性质2','负责人2','2024-03-04','社团人数2','社团简介2'),(133,'2024-03-04 13:55:02','3333333333','社团名称3','file/shetuanzhaoxinTupian3.jpg,file/shetuanzhaoxinTupian4.jpg,file/shetuanzhaoxinTupian5.jpg','社团性质3','负责人3','2024-03-04','社团人数3','社团简介3'),(134,'2024-03-04 13:55:02','4444444444','社团名称4','file/shetuanzhaoxinTupian4.jpg,file/shetuanzhaoxinTupian5.jpg,file/shetuanzhaoxinTupian6.jpg','社团性质4','负责人4','2024-03-04','社团人数4','社团简介4'),(135,'2024-03-04 13:55:02','5555555555','社团名称5','file/shetuanzhaoxinTupian5.jpg,file/shetuanzhaoxinTupian6.jpg,file/shetuanzhaoxinTupian7.jpg','社团性质5','负责人5','2024-03-04','社团人数5','社团简介5'),(136,'2024-03-04 13:55:02','6666666666','社团名称6','file/shetuanzhaoxinTupian6.jpg,file/shetuanzhaoxinTupian7.jpg,file/shetuanzhaoxinTupian8.jpg','社团性质6','负责人6','2024-03-04','社团人数6','社团简介6');
/*!40000 ALTER TABLE `shetuanzhaoxin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shujufenxi`
--

DROP TABLE IF EXISTS `shujufenxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shujufenxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `ceshileixing` varchar(200) DEFAULT NULL COMMENT '测试类型',
  `fengmian` longtext COMMENT '封面',
  `fenshuduan1` varchar(200) DEFAULT NULL COMMENT '分数段1',
  `zhengzhuang1` varchar(200) DEFAULT NULL COMMENT '症状1',
  `fenshuduan2` varchar(200) DEFAULT NULL COMMENT '分数段2',
  `zhengzhuang2` varchar(200) DEFAULT NULL COMMENT '症状2',
  `fenshuduan3` varchar(200) DEFAULT NULL COMMENT '分数段3',
  `zhengzhuang3` varchar(200) DEFAULT NULL COMMENT '症状3',
  `fenshuduan4` varchar(200) DEFAULT NULL COMMENT '分数段4',
  `zhengzhuang4` varchar(200) DEFAULT NULL COMMENT '症状4',
  `fenshuduan5` varchar(200) DEFAULT NULL COMMENT '分数段5',
  `zhengzhuang5` varchar(200) DEFAULT NULL COMMENT '症状5',
  `fenshuduan6` varchar(200) DEFAULT NULL COMMENT '分数段6',
  `zhengzhuang6` varchar(200) DEFAULT NULL COMMENT '症状6',
  `fenshuduan7` varchar(200) DEFAULT NULL COMMENT '分数段7',
  `zhengzhuang7` varchar(200) DEFAULT NULL COMMENT '症状7',
  `fenshuduan8` varchar(200) DEFAULT NULL COMMENT '分数段8',
  `zhengzhuang8` varchar(200) DEFAULT NULL COMMENT '症状8',
  `fenshuduan9` varchar(200) DEFAULT NULL COMMENT '分数段9',
  `zhengzhuang9` varchar(200) DEFAULT NULL COMMENT '症状9',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=117 DEFAULT CHARSET=utf8 COMMENT='数据分析';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shujufenxi`
--

LOCK TABLES `shujufenxi` WRITE;
/*!40000 ALTER TABLE `shujufenxi` DISABLE KEYS */;
INSERT INTO `shujufenxi` VALUES (111,'2024-03-04 13:55:02','测试类型1','file/shujufenxiFengmian1.jpg,file/shujufenxiFengmian2.jpg,file/shujufenxiFengmian3.jpg','分数段11','症状11','分数段21','症状21','分数段31','症状31','分数段41','症状41','分数段51','症状51','分数段61','症状61','分数段71','症状71','分数段81','症状81','分数段91','症状91'),(112,'2024-03-04 13:55:02','测试类型2','file/shujufenxiFengmian2.jpg,file/shujufenxiFengmian3.jpg,file/shujufenxiFengmian4.jpg','分数段12','症状12','分数段22','症状22','分数段32','症状32','分数段42','症状42','分数段52','症状52','分数段62','症状62','分数段72','症状72','分数段82','症状82','分数段92','症状92'),(113,'2024-03-04 13:55:02','测试类型3','file/shujufenxiFengmian3.jpg,file/shujufenxiFengmian4.jpg,file/shujufenxiFengmian5.jpg','分数段13','症状13','分数段23','症状23','分数段33','症状33','分数段43','症状43','分数段53','症状53','分数段63','症状63','分数段73','症状73','分数段83','症状83','分数段93','症状93'),(114,'2024-03-04 13:55:02','测试类型4','file/shujufenxiFengmian4.jpg,file/shujufenxiFengmian5.jpg,file/shujufenxiFengmian6.jpg','分数段14','症状14','分数段24','症状24','分数段34','症状34','分数段44','症状44','分数段54','症状54','分数段64','症状64','分数段74','症状74','分数段84','症状84','分数段94','症状94'),(115,'2024-03-04 13:55:02','测试类型5','file/shujufenxiFengmian5.jpg,file/shujufenxiFengmian6.jpg,file/shujufenxiFengmian7.jpg','分数段15','症状15','分数段25','症状25','分数段35','症状35','分数段45','症状45','分数段55','症状55','分数段65','症状65','分数段75','症状75','分数段85','症状85','分数段95','症状95'),(116,'2024-03-04 13:55:02','测试类型6','file/shujufenxiFengmian6.jpg,file/shujufenxiFengmian7.jpg,file/shujufenxiFengmian8.jpg','分数段16','症状16','分数段26','症状26','分数段36','症状36','分数段46','症状46','分数段56','症状56','分数段66','症状66','分数段76','症状76','分数段86','症状86','分数段96','症状96');
/*!40000 ALTER TABLE `shujufenxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(200) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,1,'admin','users','管理员','na21xq475vxj50cpen88x4gh0w6tgsrq','2024-03-04 13:58:08','2024-03-04 14:58:08'),(2,41,'医生账号1','xinliyisheng','管理员','92h7nrzy5wehkpxvssp2ezslb1ugj7be','2024-03-04 14:01:58','2024-03-04 15:01:58');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) NOT NULL COMMENT '用户名',
  `password` varchar(200) NOT NULL COMMENT '密码',
  `role` varchar(200) DEFAULT NULL COMMENT '角色',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2024-03-04 13:55:02','admin','admin','管理员');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xinliyisheng`
--

DROP TABLE IF EXISTS `xinliyisheng`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xinliyisheng` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yishengzhanghao` varchar(200) NOT NULL COMMENT '医生账号',
  `yishengmima` varchar(200) NOT NULL COMMENT '医生密码',
  `yishengxingming` varchar(200) NOT NULL COMMENT '医生姓名',
  `zhaopian` longtext COMMENT '照片',
  `xingbie` varchar(200) DEFAULT NULL COMMENT '性别',
  `lianxidianhua` varchar(200) DEFAULT NULL COMMENT '联系电话',
  `zhuanyezizhi` varchar(200) DEFAULT NULL COMMENT '专业资质',
  `gerenjianjie` longtext COMMENT '个人简介',
  `keyueshijian` varchar(200) DEFAULT NULL COMMENT '可约时间',
  `jingyan` varchar(200) DEFAULT NULL COMMENT '经验',
  PRIMARY KEY (`id`),
  UNIQUE KEY `yishengzhanghao` (`yishengzhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=47 DEFAULT CHARSET=utf8 COMMENT='心理医生';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xinliyisheng`
--

LOCK TABLES `xinliyisheng` WRITE;
/*!40000 ALTER TABLE `xinliyisheng` DISABLE KEYS */;
INSERT INTO `xinliyisheng` VALUES (41,'2024-03-04 13:55:02','医生账号1','123456','医生姓名1','file/xinliyishengZhaopian1.jpg','男','19819881111','专业资质1','个人简介1','可约时间1','经验1'),(42,'2024-03-04 13:55:02','医生账号2','123456','医生姓名2','file/xinliyishengZhaopian2.jpg','男','19819881112','专业资质2','个人简介2','可约时间2','经验2'),(43,'2024-03-04 13:55:02','医生账号3','123456','医生姓名3','file/xinliyishengZhaopian3.jpg','男','19819881113','专业资质3','个人简介3','可约时间3','经验3'),(44,'2024-03-04 13:55:02','医生账号4','123456','医生姓名4','file/xinliyishengZhaopian4.jpg','男','19819881114','专业资质4','个人简介4','可约时间4','经验4'),(45,'2024-03-04 13:55:02','医生账号5','123456','医生姓名5','file/xinliyishengZhaopian5.jpg','男','19819881115','专业资质5','个人简介5','可约时间5','经验5'),(46,'2024-03-04 13:55:02','医生账号6','123456','医生姓名6','file/xinliyishengZhaopian6.jpg','男','19819881116','专业资质6','个人简介6','可约时间6','经验6');
/*!40000 ALTER TABLE `xinliyisheng` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xuesheng`
--

DROP TABLE IF EXISTS `xuesheng`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xuesheng` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xuehao` varchar(200) NOT NULL COMMENT '学号',
  `mima` varchar(200) NOT NULL COMMENT '密码',
  `xueshengxingming` varchar(200) NOT NULL COMMENT '学生姓名',
  `touxiang` longtext COMMENT '头像',
  `xingbie` varchar(200) DEFAULT NULL COMMENT '性别',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  `banji` varchar(200) DEFAULT NULL COMMENT '班级',
  `fudaoyuanzhanghao` varchar(200) DEFAULT NULL COMMENT '辅导员账号',
  PRIMARY KEY (`id`),
  UNIQUE KEY `xuehao` (`xuehao`)
) ENGINE=InnoDB AUTO_INCREMENT=37 DEFAULT CHARSET=utf8 COMMENT='学生';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xuesheng`
--

LOCK TABLES `xuesheng` WRITE;
/*!40000 ALTER TABLE `xuesheng` DISABLE KEYS */;
INSERT INTO `xuesheng` VALUES (31,'2024-03-04 13:55:02','学号1','123456','学生姓名1','file/xueshengTouxiang1.jpg','男','19819881111','班级1','辅导员账号1'),(32,'2024-03-04 13:55:02','学号2','123456','学生姓名2','file/xueshengTouxiang2.jpg','男','19819881112','班级2','辅导员账号2'),(33,'2024-03-04 13:55:02','学号3','123456','学生姓名3','file/xueshengTouxiang3.jpg','男','19819881113','班级3','辅导员账号3'),(34,'2024-03-04 13:55:02','学号4','123456','学生姓名4','file/xueshengTouxiang4.jpg','男','19819881114','班级4','辅导员账号4'),(35,'2024-03-04 13:55:02','学号5','123456','学生姓名5','file/xueshengTouxiang5.jpg','男','19819881115','班级5','辅导员账号5'),(36,'2024-03-04 13:55:02','学号6','123456','学生姓名6','file/xueshengTouxiang6.jpg','男','19819881116','班级6','辅导员账号6');
/*!40000 ALTER TABLE `xuesheng` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yiyuziceliang`
--

DROP TABLE IF EXISTS `yiyuziceliang`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yiyuziceliang` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `fenshu` int(11) DEFAULT NULL COMMENT '分数',
  `ceshishijian` datetime DEFAULT NULL COMMENT '测试时间',
  `xuehao` varchar(200) DEFAULT NULL COMMENT '学号',
  `xueshengxingming` varchar(200) DEFAULT NULL COMMENT '学生姓名',
  `yishengzhanghao` varchar(200) DEFAULT NULL COMMENT '医生账号',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1709561006091 DEFAULT CHARSET=utf8 COMMENT='抑郁自测量';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yiyuziceliang`
--

LOCK TABLES `yiyuziceliang` WRITE;
/*!40000 ALTER TABLE `yiyuziceliang` DISABLE KEYS */;
INSERT INTO `yiyuziceliang` VALUES (191,'2024-03-04 13:55:02',1,'2024-03-04 21:55:02','学号1','学生姓名1','医生账号1'),(192,'2024-03-04 13:55:02',2,'2024-03-04 21:55:02','学号2','学生姓名2','医生账号2'),(193,'2024-03-04 13:55:02',3,'2024-03-05 21:55:02','学号3','学生姓名3','医生账号3'),(194,'2024-03-04 13:55:02',4,'2024-03-04 21:55:02','学号4','学生姓名4','医生账号4'),(195,'2024-03-04 13:55:02',5,'2024-03-04 21:55:02','学号5','学生姓名5','医生账号5'),(196,'2024-03-04 13:55:02',6,'2024-03-04 21:55:02','学号6','学生姓名6','医生账号6'),(1709561006090,'2024-03-04 14:03:25',12,'2024-03-05 22:03:26','学号1','学生姓名1','医生账号1');
/*!40000 ALTER TABLE `yiyuziceliang` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yuyueyisheng`
--

DROP TABLE IF EXISTS `yuyueyisheng`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yuyueyisheng` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yishengzhanghao` varchar(200) NOT NULL COMMENT '医生账号',
  `yishengxingming` varchar(200) NOT NULL COMMENT '医生姓名',
  `xingbie` varchar(200) DEFAULT NULL COMMENT '性别',
  `lianxidianhua` varchar(200) DEFAULT NULL COMMENT '联系电话',
  `zhuanyezizhi` varchar(200) DEFAULT NULL COMMENT '专业资质',
  `keyueshijian` varchar(200) DEFAULT NULL COMMENT '可约时间',
  `yuyueshijian` datetime DEFAULT NULL COMMENT '预约时间',
  `xuehao` varchar(200) DEFAULT NULL COMMENT '学号',
  `xueshengxingming` varchar(200) DEFAULT NULL COMMENT '学生姓名',
  `sfsh` varchar(200) DEFAULT NULL COMMENT '是否审核',
  `shhf` longtext COMMENT '回复内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=57 DEFAULT CHARSET=utf8 COMMENT='预约医生';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yuyueyisheng`
--

LOCK TABLES `yuyueyisheng` WRITE;
/*!40000 ALTER TABLE `yuyueyisheng` DISABLE KEYS */;
INSERT INTO `yuyueyisheng` VALUES (51,'2024-03-04 13:55:02','医生账号1','医生姓名1','性别1','19819881111','专业资质1','可约时间1','2024-03-04 21:55:02','学号1','学生姓名1','是',''),(52,'2024-03-04 13:55:02','医生账号2','医生姓名2','性别2','19819881112','专业资质2','可约时间2','2024-03-04 21:55:02','学号2','学生姓名2','是',''),(53,'2024-03-04 13:55:02','医生账号3','医生姓名3','性别3','19819881113','专业资质3','可约时间3','2024-03-04 21:55:02','学号3','学生姓名3','是',''),(54,'2024-03-04 13:55:02','医生账号4','医生姓名4','性别4','19819881114','专业资质4','可约时间4','2024-03-04 21:55:02','学号4','学生姓名4','是',''),(55,'2024-03-04 13:55:02','医生账号5','医生姓名5','性别5','19819881115','专业资质5','可约时间5','2024-03-04 21:55:02','学号5','学生姓名5','是',''),(56,'2024-03-04 13:55:02','医生账号6','医生姓名6','性别6','19819881116','专业资质6','可约时间6','2024-03-04 21:55:02','学号6','学生姓名6','是','');
/*!40000 ALTER TABLE `yuyueyisheng` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zhengzhuangziceliang`
--

DROP TABLE IF EXISTS `zhengzhuangziceliang`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zhengzhuangziceliang` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `fenshu` int(11) DEFAULT NULL COMMENT '分数',
  `ceshishijian` datetime DEFAULT NULL COMMENT '测试时间',
  `xuehao` varchar(200) DEFAULT NULL COMMENT '学号',
  `xueshengxingming` varchar(200) DEFAULT NULL COMMENT '学生姓名',
  `yishengzhanghao` varchar(200) DEFAULT NULL COMMENT '医生账号',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1709560927941 DEFAULT CHARSET=utf8 COMMENT='症状自测量';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zhengzhuangziceliang`
--

LOCK TABLES `zhengzhuangziceliang` WRITE;
/*!40000 ALTER TABLE `zhengzhuangziceliang` DISABLE KEYS */;
INSERT INTO `zhengzhuangziceliang` VALUES (171,'2024-03-04 13:55:02',1,'2024-03-05 21:55:02','学号1','学生姓名1','医生账号1'),(172,'2024-03-04 13:55:02',2,'2024-03-04 21:55:02','学号2','学生姓名2','医生账号2'),(173,'2024-03-04 13:55:02',3,'2024-03-04 21:55:02','学号3','学生姓名3','医生账号3'),(174,'2024-03-04 13:55:02',4,'2024-03-05 21:55:02','学号4','学生姓名4','医生账号4'),(175,'2024-03-04 13:55:02',5,'2024-03-04 21:55:02','学号5','学生姓名5','医生账号5'),(176,'2024-03-04 13:55:02',6,'2024-03-04 21:55:02','学号6','学生姓名6','医生账号6'),(1709560927940,'2024-03-04 14:02:07',10,'2024-03-04 22:02:09','学号1','学生姓名1','医生账号1');
/*!40000 ALTER TABLE `zhengzhuangziceliang` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zhiyeguihua`
--

DROP TABLE IF EXISTS `zhiyeguihua`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zhiyeguihua` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `guihuabianhao` varchar(200) DEFAULT NULL COMMENT '规划编号',
  `zhiyemingcheng` varchar(200) DEFAULT NULL COMMENT '职业名称',
  `zhiyeleixing` varchar(200) DEFAULT NULL COMMENT '职业类型',
  `guihuaneirong` longtext COMMENT '规划内容',
  `xuehao` varchar(200) DEFAULT NULL COMMENT '学号',
  `xueshengxingming` varchar(200) DEFAULT NULL COMMENT '学生姓名',
  `guihuashijian` datetime DEFAULT NULL COMMENT '规划时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `zhiyeleixing` (`zhiyeleixing`)
) ENGINE=InnoDB AUTO_INCREMENT=157 DEFAULT CHARSET=utf8 COMMENT='职业规划';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zhiyeguihua`
--

LOCK TABLES `zhiyeguihua` WRITE;
/*!40000 ALTER TABLE `zhiyeguihua` DISABLE KEYS */;
INSERT INTO `zhiyeguihua` VALUES (151,'2024-03-04 13:55:02','规划编号1','职业名称1','1111111111','规划内容1','学号1','学生姓名1','2024-03-04 21:55:02'),(152,'2024-03-04 13:55:02','规划编号2','职业名称2','2222222222','规划内容2','学号2','学生姓名2','2024-03-04 21:55:02'),(153,'2024-03-04 13:55:02','规划编号3','职业名称3','3333333333','规划内容3','学号3','学生姓名3','2024-03-04 21:55:02'),(154,'2024-03-04 13:55:02','规划编号4','职业名称4','4444444444','规划内容4','学号4','学生姓名4','2024-03-04 21:55:02'),(155,'2024-03-04 13:55:02','规划编号5','职业名称5','5555555555','规划内容5','学号5','学生姓名5','2024-03-04 21:55:02'),(156,'2024-03-04 13:55:02','规划编号6','职业名称6','6666666666','规划内容6','学号6','学生姓名6','2024-03-04 21:55:02');
/*!40000 ALTER TABLE `zhiyeguihua` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zhiyexingqufenxi`
--

DROP TABLE IF EXISTS `zhiyexingqufenxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zhiyexingqufenxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `leixing` varchar(200) DEFAULT NULL COMMENT '类型',
  `fenshu` int(11) DEFAULT NULL COMMENT '分数',
  `ceshishijian` datetime DEFAULT NULL COMMENT '测试时间',
  `xuehao` varchar(200) DEFAULT NULL COMMENT '学号',
  `xueshengxingming` varchar(200) DEFAULT NULL COMMENT '学生姓名',
  `banji` varchar(200) DEFAULT NULL COMMENT '班级',
  `yishengzhanghao` varchar(200) DEFAULT NULL COMMENT '医生账号',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1709560949271 DEFAULT CHARSET=utf8 COMMENT='职业兴趣分析';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zhiyexingqufenxi`
--

LOCK TABLES `zhiyexingqufenxi` WRITE;
/*!40000 ALTER TABLE `zhiyexingqufenxi` DISABLE KEYS */;
INSERT INTO `zhiyexingqufenxi` VALUES (201,'2024-03-04 13:55:02','企业型',1,'2024-03-04 21:55:02','学号1','学生姓名1','班级1','医生账号1'),(202,'2024-03-04 13:55:02','企业型',2,'2024-03-04 21:55:02','学号2','学生姓名2','班级2','医生账号2'),(203,'2024-03-04 13:55:02','企业型',3,'2024-03-04 21:55:02','学号3','学生姓名3','班级3','医生账号3'),(204,'2024-03-04 13:55:02','企业型',4,'2024-03-04 21:55:02','学号4','学生姓名4','班级4','医生账号4'),(205,'2024-03-04 13:55:02','研究型',5,'2024-03-04 21:55:02','学号5','学生姓名5','班级5','医生账号5'),(206,'2024-03-04 13:55:02','企业型',6,'2024-03-04 21:55:02','学号6','学生姓名6','班级6','医生账号6'),(1709560949270,'2024-03-04 14:02:29','研究型',20,'2024-03-04 22:02:31','学号1','学生姓名1','班级1','医生账号1');
/*!40000 ALTER TABLE `zhiyexingqufenxi` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-03-05 14:46:09
