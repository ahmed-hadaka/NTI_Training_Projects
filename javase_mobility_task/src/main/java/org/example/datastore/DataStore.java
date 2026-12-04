package org.example.datastore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStore<K,V> {
    public Map<K, V> storageMap = new HashMap<>();

    public void add(K key, V value) {
        if (storageMap.containsKey(key)) { // can throw a custom one
            throw new RuntimeException("No value associated with this key: "+key.toString());
        } else {
            storageMap.put(key, value);
        }
    }

    public void remove(K key) {
        if (storageMap.containsKey(key)) {
            storageMap.remove(key);
        } else {
            throw new RuntimeException("No value associated with this key: "+key.toString());
        }
    }

    public V get(K key){
        if (storageMap.containsKey(key)) {
            return storageMap.get(key);
        } else {
            throw new RuntimeException("No value associated with this key: "+key.toString());
        }
    }

    public List<V> ValuesToList(){
        return new ArrayList<>(storageMap.values());
    }

}