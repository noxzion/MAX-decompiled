package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public interface b69 {
    @lj4
    default long now() {
        return TimeUnit.NANOSECONDS.toMillis(nowNanos());
    }

    @lj4
    long nowNanos();
}
