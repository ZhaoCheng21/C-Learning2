package com.xiaoxin.day4.repository;

import com.xiaoxin.day2.VisaApplication;

public interface VisaRepository {
    // 这是一个标准：任何想当“仓库”的类，都必须实现 save 方法
    void save(VisaApplication application);
    int getCount();
}