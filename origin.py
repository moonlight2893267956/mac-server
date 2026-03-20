'''
Author: wuxiangyi
Date: 2026-03-20 22:22:00
LastEditors: wuxiangyi
LastEditTime: 2026-03-20 22:22:08
FilePath: /mac-server/origin.py
Description: 

'''

import requests
import json

def get_gold_price():
    url = "https://push2.eastmoney.com/api/qt/stock/get"

    params = {
        "secid": "118.AU9999",   # 上海黄金 AU9999
        "fields": "f43,f44,f45,f46,f47,f48,f49,f50,f51,f52,f60,f170"
    }

    headers = {
        "User-Agent": "Mozilla/5.0"
    }

    resp = requests.get(url, params=params, headers=headers, timeout=5)
    data = resp.json()

    if data.get("data") is None:
        print("获取失败")
        return

    d = data["data"]

    # 东方财富返回是“放大100倍”的
    price = d["f43"] / 100      # 最新价
    high = d["f44"] / 100       # 最高
    low = d["f45"] / 100        # 最低
    open_price = d["f46"] / 100 # 开盘
    volume = d["f47"]           # 成交量
    change = d["f170"] / 100    # 涨跌幅 %

    print("=== AU9999 实时金价 ===")
    print(f"当前价格: {price} 元/克")
    print(f"涨跌幅: {change}%")
    print(f"开盘价: {open_price}")
    print(f"最高价: {high}")
    print(f"最低价: {low}")
    print(f"成交量: {volume}")

    return price


if __name__ == "__main__":
    get_gold_price()