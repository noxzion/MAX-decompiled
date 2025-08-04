package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class mja implements fj7 {
    public final kja X;
    public volatile Object Y;
    public final long a;
    public final xz3 b;
    public final int c;
    public final esd o;

    public mja(oz3 oz3Var, Uri uri, int i, kja kjaVar) {
        Map mapEmptyMap = Collections.emptyMap();
        if (uri == null) {
            throw new IllegalStateException("The uri must be set.");
        }
        xz3 xz3Var = new xz3(uri, 0L, 1, null, mapEmptyMap, 0L, -1L, null, 1, null);
        this.o = new esd(oz3Var);
        this.b = xz3Var;
        this.c = i;
        this.X = kjaVar;
        this.a = xi7.h.getAndIncrement();
    }

    @Override // defpackage.fj7
    public final void a() {
    }

    @Override // defpackage.fj7
    public final void load() throws IOException {
        this.o.b = 0L;
        tz3 tz3Var = new tz3(this.o, this.b);
        try {
            tz3Var.m();
            Uri uri = this.o.a.getUri();
            uri.getClass();
            this.Y = this.X.k(uri, tz3Var);
        } finally {
            mze.h(tz3Var);
        }
    }
}
