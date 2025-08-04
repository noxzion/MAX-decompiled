package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class pk1 {
    public static final sq7 a;

    static {
        long millis = TimeUnit.SECONDS.toMillis(5L);
        a = new sq7(millis - 2000, millis + 4000);
    }
}
