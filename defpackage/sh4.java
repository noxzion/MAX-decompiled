package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class sh4 {
    public final int a;
    public final String b;
    public final o3e c;
    public final long d;
    public final long e;
    public final long f;
    public final gk9 g;
    public final gk9 h;
    public final hk9 i;
    public final Context j;

    public sh4(rh4 rh4Var) {
        gk9 gk9Var;
        hk9 hk9Var;
        Context context = rh4Var.g;
        this.j = context;
        o3e o3eVar = rh4Var.b;
        if (!((o3eVar == null && context == null) ? false : true)) {
            throw new IllegalStateException("Either a non-null context or a base directory path or supplier must be provided.");
        }
        if (o3eVar == null && context != null) {
            rh4Var.b = new uz3(1, this);
        }
        this.a = 1;
        String str = rh4Var.a;
        str.getClass();
        this.b = str;
        o3e o3eVar2 = rh4Var.b;
        o3eVar2.getClass();
        this.c = o3eVar2;
        this.d = rh4Var.c;
        this.e = rh4Var.d;
        this.f = rh4Var.e;
        gk9 gk9Var2 = rh4Var.f;
        gk9Var2.getClass();
        this.g = gk9Var2;
        synchronized (gk9.class) {
            try {
                if (gk9.b == null) {
                    gk9.b = new gk9(0);
                }
                gk9Var = gk9.b;
            } finally {
            }
        }
        this.h = gk9Var;
        synchronized (hk9.class) {
            try {
                if (hk9.b == null) {
                    hk9.b = new hk9(0);
                }
                hk9Var = hk9.b;
            } finally {
            }
        }
        this.i = hk9Var;
        synchronized (jk9.class) {
            if (jk9.a == null) {
                jk9.a = new jk9();
            }
        }
    }
}
