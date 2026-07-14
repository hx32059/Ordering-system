package com.example.dingcanxu.util;

import com.example.dingcanxu.model.MenuItem;
import com.example.dingcanxu.model.Shop;

import java.util.ArrayList;
import java.util.List;

public class DataHelper {

    public static List<Shop> getShops() {
        List<Shop> shops = new ArrayList<>();

        // 店铺1
        List<MenuItem> menu1 = new ArrayList<>();
        menu1.add(new MenuItem(1, "宫保鸡丁", "经典川菜，香辣可口", 28.0, ""));
        menu1.add(new MenuItem(2, "麻婆豆腐", "麻辣鲜香，嫩滑爽口", 22.0, ""));
        menu1.add(new MenuItem(3, "回锅肉", "肥而不腻，色泽红亮", 32.0, ""));
        menu1.add(new MenuItem(4, "鱼香肉丝", "酸甜微辣，开胃下饭", 26.0, ""));
        menu1.add(new MenuItem(5, "水煮鱼", "麻辣鲜香，鱼肉嫩滑", 38.0, ""));
        shops.add(new Shop(1, "川味轩", "成都市锦江区春熙路100号", "028-88881111",
                "正宗川菜馆，传承百年工艺", "", 4.8, menu1));

        // 店铺2
        List<MenuItem> menu2 = new ArrayList<>();
        menu2.add(new MenuItem(6, "北京烤鸭", "皮脆肉嫩，肥而不腻", 68.0, ""));
        menu2.add(new MenuItem(7, "炸酱面", "酱香浓郁，面条劲道", 18.0, ""));
        menu2.add(new MenuItem(8, "京酱肉丝", "甜面酱香，肉丝嫩滑", 30.0, ""));
        menu2.add(new MenuItem(9, "驴打滚", "糯米软糯，豆沙香甜", 15.0, ""));
        shops.add(new Shop(2, "京味楼", "北京市东城区王府井大街88号", "010-66662222",
                "传统京味餐厅，品味老北京", "", 4.6, menu2));

        // 店铺3
        List<MenuItem> menu3 = new ArrayList<>();
        menu3.add(new MenuItem(10, "清蒸鲈鱼", "鲜嫩清淡，营养丰富", 42.0, ""));
        menu3.add(new MenuItem(11, "白切鸡", "皮爽肉滑，原汁原味", 35.0, ""));
        menu3.add(new MenuItem(12, "虾饺", "皮薄馅大，鲜美弹牙", 28.0, ""));
        menu3.add(new MenuItem(13, "肠粉", "爽滑细腻，鲜香可口", 16.0, ""));
        menu3.add(new MenuItem(14, "叉烧包", "松软香甜，叉烧入味", 12.0, ""));
        shops.add(new Shop(3, "粤香阁", "广州市天河区天河路200号", "020-33334444",
                "地道粤菜，品味岭南风情", "", 4.9, menu3));

        // 店铺4
        List<MenuItem> menu4 = new ArrayList<>();
        menu4.add(new MenuItem(15, "兰州拉面", "汤清面劲，牛肉醇香", 20.0, ""));
        menu4.add(new MenuItem(16, "手抓羊肉", "肉质鲜嫩，原汁原味", 58.0, ""));
        menu4.add(new MenuItem(17, "酿皮子", "酸辣爽口，筋道弹牙", 14.0, ""));
        menu4.add(new MenuItem(18, "甜醅子", "香甜可口，清凉解暑", 10.0, ""));
        shops.add(new Shop(4, "西北风", "兰州市城关区张掖路150号", "0931-55556666",
                "正宗西北风味，豪爽大气", "", 4.5, menu4));

        // 店铺5
        List<MenuItem> menu5 = new ArrayList<>();
        menu5.add(new MenuItem(19, "小笼包", "皮薄汁多，鲜美无比", 22.0, ""));
        menu5.add(new MenuItem(20, "生煎包", "底脆皮薄，汤汁丰富", 18.0, ""));
        menu5.add(new MenuItem(21, "阳春面", "清淡鲜美，面条爽滑", 12.0, ""));
        menu5.add(new MenuItem(22, "红烧肉", "肥而不腻，入口即化", 36.0, ""));
        shops.add(new Shop(5, "沪上人家", "上海市黄浦区南京路300号", "021-77778888",
                "本帮菜馆，海派风味", "", 4.7, menu5));

        return shops;
    }

    public static Shop getShopById(int id) {
        for (Shop shop : getShops()) {
            if (shop.getId() == id) {
                return shop;
            }
        }
        return null;
    }
}
