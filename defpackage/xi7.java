package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class xi7 {
    public static final AtomicLong h = new AtomicLong();
    public final long a;
    public final xz3 b;
    public final Uri c;
    public final Map d;
    public final long e;
    public final long f;
    public final long g;

    public xi7(long j, xz3 xz3Var, long j2) {
        this(j, xz3Var, xz3Var.a, Collections.emptyMap(), j2, 0L, 0L);
    }

    public xi7(long j, xz3 xz3Var, Uri uri, Map map, long j2, long j3, long j4) {
        this.a = j;
        this.b = xz3Var;
        this.c = uri;
        this.d = map;
        this.e = j2;
        this.f = j3;
        this.g = j4;
    }
}
