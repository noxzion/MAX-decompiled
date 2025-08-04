package com.facebook.common.time;

import android.os.SystemClock;
import defpackage.b69;
import defpackage.lj4;
import java.util.concurrent.TimeUnit;

@lj4
/* loaded from: classes.dex */
public class RealtimeSinceBootClock implements b69 {
    public static final RealtimeSinceBootClock a = new RealtimeSinceBootClock();

    private RealtimeSinceBootClock() {
    }

    @lj4
    public static RealtimeSinceBootClock get() {
        return a;
    }

    @Override // defpackage.b69
    public final long now() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.b69
    public final long nowNanos() {
        return TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime());
    }
}
