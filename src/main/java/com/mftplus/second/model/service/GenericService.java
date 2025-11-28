package com.mftplus.second.model.service;

public interface GenericService<T, ID> {
    void register(T t);
    void update(ID id);
    T get(ID id);
}
