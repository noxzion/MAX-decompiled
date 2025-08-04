package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class nja implements gj7 {
    public final lja X;
    public volatile Object Y;
    public final long a;
    public final yz3 b;
    public final int c;
    public final fsd o;

    public nja(qz3 qz3Var, Uri uri, int i, lja ljaVar) {
        Map mapEmptyMap = Collections.emptyMap();
        oyb.m(uri, "The uri must be set.");
        yz3 yz3Var = new yz3(uri, 0L, 1, null, mapEmptyMap, 0L, -1L, null, 1, null);
        this.o = new fsd(qz3Var);
        this.b = yz3Var;
        this.c = i;
        this.X = ljaVar;
        this.a = yi7.b.getAndIncrement();
    }

    @Override // defpackage.gj7
    public final void a() {
    }

    @Override // defpackage.gj7
    public final void load() throws IOException {
        this.o.b = 0L;
        tz3 tz3Var = new tz3(this.o, this.b);
        try {
            tz3Var.m();
            Uri uri = this.o.a.getUri();
            uri.getClass();
            this.Y = this.X.k(uri, tz3Var);
        } finally {
            oze.h(tz3Var);
        }
    }
}
