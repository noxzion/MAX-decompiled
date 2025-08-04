package com.facebook.common.time;

import defpackage.c69;
import defpackage.lj4;

@lj4
/* loaded from: classes.dex */
public class AwakeTimeSinceBootClock implements c69 {

    @lj4
    private static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    private AwakeTimeSinceBootClock() {
    }

    @lj4
    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // defpackage.c69, defpackage.b69
    @lj4
    public /* bridge */ /* synthetic */ long now() {
        return super.now();
    }

    @Override // defpackage.c69, defpackage.b69
    @lj4
    public long nowNanos() {
        return System.nanoTime();
    }
}
