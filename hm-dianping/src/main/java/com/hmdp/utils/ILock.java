package com.hmdp.utils;

/**
 * @author ydd
 * @project IntelliJ IDEA
 */

public interface ILock {
    boolean tryLock(long timeoutSec);
    void unlock();
}
