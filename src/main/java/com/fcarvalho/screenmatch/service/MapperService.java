package com.fcarvalho.screenmatch.service;

public interface MapperService {
    <T> T mapperJson(String json, Class<T> tClass);
}
