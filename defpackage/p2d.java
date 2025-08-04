package defpackage;

import android.os.Bundle;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class p2d {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final f2d d;

    static {
        int i = oze.a;
        e = Integer.toString(0, 36);
        f = Integer.toString(1, 36);
        g = Integer.toString(2, 36);
        h = Integer.toString(3, 36);
    }

    public p2d(int i) {
        this(i, Bundle.EMPTY);
    }

    public static p2d a(Bundle bundle) {
        int i = bundle.getInt(e, -1);
        Bundle bundle2 = bundle.getBundle(f);
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle3 = bundle.getBundle(h);
        f2d f2dVarA = bundle3 != null ? f2d.a(bundle3) : i != 0 ? new f2d(i) : null;
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new p2d(i, bundle2, j, f2dVarA);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(e, this.a);
        bundle.putBundle(f, this.b);
        bundle.putLong(g, this.c);
        f2d f2dVar = this.d;
        if (f2dVar != null) {
            bundle.putBundle(h, f2dVar.b());
        }
        return bundle;
    }

    public p2d(int i, Bundle bundle) {
        this(i, bundle, SystemClock.elapsedRealtime(), null);
    }

    public p2d(int i, Bundle bundle, long j, f2d f2dVar) {
        oyb.d(f2dVar == null || i < 0);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (f2dVar == null && i < 0) {
            f2dVar = new f2d(i);
        }
        this.d = f2dVar;
    }
}
