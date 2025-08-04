package defpackage;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class pp implements dd {
    public static final pp a = new pp();

    public static void a(String str, long j, wia[] wiaVarArr) {
        try {
            hoe hoeVar = hoe.a;
            hoe.a(str, TimeUnit.MILLISECONDS.toNanos(j), TimeUnit.NANOSECONDS, (wia[]) Arrays.copyOf(wiaVarArr, wiaVarArr.length));
        } catch (Throwable unused) {
        }
    }
}
