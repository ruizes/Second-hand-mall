package com.xianyu.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class SensitiveWordInit {
	
	@SuppressWarnings("rawtypes")
	public HashMap sensitiveWordMap;
	
	@SuppressWarnings("rawtypes")
	public Map initKeyWord() {
		try {
			Set<String> keyWordSet = readSensitiveWordFile();
			addSensitiveWordToHashMap(keyWordSet);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sensitiveWordMap;
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	private void addSensitiveWordToHashMap(Set<String> keyWordSet) {
		sensitiveWordMap = new HashMap(keyWordSet.size());
		String key = null;
		Map nowMap = null;
		Map<String, String> newWorMap = null;
		Iterator<String> iterator = keyWordSet.iterator();
		while(iterator.hasNext()) {
			key = iterator.next();
			nowMap = sensitiveWordMap;
			for(int i = 0; i < key.length(); i++) {
				char keyChar = key.charAt(i);
				Object wordMap = nowMap.get(keyChar);
				if(wordMap != null) {
					nowMap = (Map) wordMap;
				} else {
					newWorMap = new HashMap<String, String>();
					newWorMap.put("isEnd", "0");
					nowMap.put(keyChar, newWorMap);
					nowMap = newWorMap;
				}
				if(i == key.length() - 1) {
					nowMap.put("isEnd", "1");
				}
			}
		}
	}
	
	private Set<String> readSensitiveWordFile() throws Exception {
		Set<String> set = null;
		String configPath = getClass().getResource("/").getPath();
		File file = new File(configPath + "sensitiveWords.txt");
		InputStreamReader read = new InputStreamReader(new FileInputStream(file), "UTF-8");
		try {
			if(file.isFile() && file.exists()) {
				set = new HashSet<String>();
				BufferedReader bufferedReader = new BufferedReader(read);
				String txt = null;
				while((txt = bufferedReader.readLine()) != null) {
					if(txt.trim().length() > 0 && !txt.startsWith("#")) {
						set.add(txt.trim());
					}
				}
			} else {
				set = getDefaultSensitiveWords();
			}
		} catch (Exception e) {
			e.printStackTrace();
			set = getDefaultSensitiveWords();
		} finally {
			read.close();
		}
		return set;
	}
	
	private Set<String> getDefaultSensitiveWords() {
		Set<String> set = new HashSet<String>();
		set.add("赌博");
		set.add("毒品");
		set.add("色情");
		set.add("暴力");
		set.add("诈骗");
		set.add("走私");
		set.add("假币");
		set.add("假证");
		set.add("枪支");
		set.add("弹药");
		set.add("管制刀具");
		set.add("爆炸物");
		set.add("催情");
		set.add("迷药");
		set.add("窃听");
		set.add("偷拍");
		set.add("假发票");
		set.add("代开发票");
		set.add("刻章");
		set.add("办证");
		set.add("洗钱");
		set.add("套现");
		set.add("代孕");
		set.add("卖卵");
		set.add("捐精");
		set.add("助孕");
		set.add("代考");
		set.add("替考");
		set.add("答案");
		set.add("作弊");
		set.add("刷信誉");
		set.add("刷钻");
		set.add("刷好评");
		set.add("刷单");
		set.add("传销");
		set.add("直销");
		set.add("非法集资");
		set.add("高利贷");
		set.add("裸贷");
		set.add("校园贷");
		set.add("贷款");
		set.add("借款");
		set.add("信用卡套现");
		set.add("花呗套现");
		set.add("白条套现");
		set.add("卖淫");
		set.add("嫖娼");
		set.add("上门服务");
		set.add("小姐");
		set.add("外围");
		set.add("伴游");
		set.add("约炮");
		set.add("一夜情");
		set.add("包养");
		set.add("小三");
		set.add("二奶");
		set.add("情色");
		set.add("黄色");
		set.add("三级");
		set.add("AV");
		set.add("色情片");
		set.add("毛片");
		set.add("黄片");
		set.add("成人电影");
		set.add("性爱");
		set.add("性交");
		set.add("做爱");
		set.add("性行为");
		set.add("生殖器");
		set.add("阴茎");
		set.add("阴道");
		set.add("乳房");
		set.add("胸部");
		set.add("臀部");
		set.add("裸体");
		set.add("全裸");
		set.add("裸照");
		set.add("露点");
		set.add("走光");
		set.add("自慰");
		set.add("手淫");
		set.add("打飞机");
		set.add("口交");
		set.add("肛交");
		set.add("兽交");
		set.add("乱伦");
		set.add("强奸");
		set.add("轮奸");
		set.add("猥亵");
		set.add("性骚扰");
		set.add("性侵犯");
		set.add("儿童色情");
		set.add("萝莉");
		set.add("正太");
		set.add("幼交");
		set.add("血腥");
		set.add("残暴");
		set.add("残忍");
		set.add("虐杀");
		set.add("分尸");
		set.add("食人");
		set.add("自残");
		set.add("自杀");
		set.add("自杀方法");
		set.add("跳楼");
		set.add("割腕");
		set.add("烧炭");
		set.add("安眠药");
		set.add("恐怖");
		set.add("恐怖主义");
		set.add("恐怖分子");
		set.add("基地组织");
		set.add("ISIS");
		set.add("塔利班");
		set.add("东突");
		set.add("藏独");
		set.add("台独");
		set.add("法轮功");
		set.add("邪教");
		set.add("反动");
		set.add("颠覆国家");
		set.add("煽动分裂");
		set.add("破坏统一");
		set.add("恶意营销");
		set.add("虚假广告");
		set.add("夸大宣传");
		set.add("神医");
		set.add("神药");
		set.add("根治");
		set.add("疗效");
		set.add("包治");
		set.add("治愈");
		set.add("偏方");
		set.add("祖传秘方");
		set.add("老中医");
		set.add("壮阳");
		set.add("补肾");
		set.add("延时");
		set.add("增大");
		set.add("增粗");
		set.add("丰胸");
		set.add("减肥");
		set.add("瘦身");
		set.add("瘦脸");
		set.add("整容");
		set.add("整形");
		set.add("微整");
		set.add("玻尿酸");
		set.add("肉毒素");
		set.add("干细胞");
		set.add("免疫治疗");
		set.add("基因检测");
		set.add("亲子鉴定");
		set.add("私人侦探");
		set.add("调查公司");
		set.add("婚外情调查");
		set.add("婚姻调查");
		set.add("定位找人");
		set.add("追债");
		set.add("讨债");
		set.add("要账");
		set.add("收账");
		set.add("清欠");
		set.add("讨债公司");
		set.add("要债公司");
		set.add("黑钱");
		set.add("洗白");
		set.add("跑分");
		set.add("水房");
		set.add("出款");
		set.add("入款");
		set.add("地下钱庄");
		set.add("换汇");
		set.add("外汇");
		set.add("比特币");
		set.add("以太坊");
		set.add("虚拟货币");
		set.add("数字货币");
		set.add("挖矿");
		set.add("矿机");
		set.add("炒币");
		set.add("币圈");
		set.add("区块链");
		set.add("ICO");
		set.add("代币");
		set.add("私募");
		set.add("公募");
		set.add("传销币");
		set.add("空气币");
		set.add("山寨币");
		set.add("杀猪盘");
		set.add("PUA");
		set.add("情感诈骗");
		set.add("婚恋诈骗");
		set.add("酒托");
		set.add("饭托");
		set.add("茶托");
		set.add("婚托");
		set.add("仙人跳");
		set.add("网络诈骗");
		set.add("电信诈骗");
		set.add("电话诈骗");
		set.add("短信诈骗");
		set.add("中奖诈骗");
		set.add("刷单诈骗");
		set.add("贷款诈骗");
		set.add("理财诈骗");
		set.add("投资诈骗");
		set.add("假冒客服");
		set.add("假冒公检法");
		set.add("冒充领导");
		set.add("冒充熟人");
		set.add("钓鱼网站");
		set.add("木马病毒");
		set.add("黑客工具");
		set.add("盗号");
		set.add("盗刷");
		set.add("克隆卡");
		set.add("复制卡");
		set.add("POS机");
		set.add("手刷");
		set.add("大鸡");
		set.add("小鸡");
		set.add("养卡");
		set.add("提额");
		set.add("精养");
		set.add("套现");
		set.add("代还");
		set.add("垫还");
		set.add("养卡");
		set.add("空卡");
		set.add("空刷");
		set.add("跳码");
		set.add("套码");
		set.add("切机");
		set.add("解绑");
		set.add("风控");
		set.add("冻结");
		set.add("解封");
		set.add("解冻");
		set.add("提额");
		set.add("临时额度");
		set.add("固定额度");
		set.add("现金分期");
		set.add("账单分期");
		set.add("最低还款");
		set.add("全额还款");
		set.add("逾期");
		set.add("黑户");
		set.add("白户");
		set.add("纯白户");
		set.add("征信");
		set.add("征信报告");
		set.add("征信修复");
		set.add("征信洗白");
		set.add("呆账");
		set.add("坏账");
		set.add("停息挂账");
		set.add("个性化分期");
		set.add("债务重组");
		set.add("协商还款");
		set.add("停息分期");
		set.add("逾期处理");
		set.add("债务优化");
		return set;
	}
}
