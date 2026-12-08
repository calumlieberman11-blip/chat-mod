package com.matrixcore.modules.base;

import com.matrixcore.module.Category;
import com.matrixcore.module.Module;

public class BaseFinder extends Module {
    public static final BaseFinder INSTANCE = new BaseFinder();
    
    private BaseFinder() { super("BaseFinder", Category.BASE); }
    
    public void syncDatabase() { /* Placeholder */ }
    public void queueChunk(int pos) { /* Placeholder */ }
    public void saveDatabase() { /* Placeholder */ }
}