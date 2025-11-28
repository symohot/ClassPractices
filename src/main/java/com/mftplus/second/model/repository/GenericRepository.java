package com.mftplus.second.model.repository;

public interface GenericRepository <T, ID> {
    void save(T t);
    void delete(ID id);
    T get(ID id);

}
