package defpackage;

import android.content.Context;
import android.os.Looper;

/* loaded from: classes.dex */
public final class p35 {
    public final Context a;
    public final y7e b;
    public final p3e c;
    public final p3e d;
    public p3e e;
    public p3e f;
    public final p3e g;
    public final e26 h;
    public final Looper i;
    public final j20 j;
    public final int k;
    public final boolean l;
    public final wtc m;
    public final a94 n;
    public final long o;
    public boolean p;

    public p35(Context context, hbe hbeVar) {
        k94 k94Var = new k94(5, hbeVar);
        o35 o35Var = new o35(context, 2);
        o35 o35Var2 = new o35(context, 3);
        d93 d93Var = new d93(3);
        o35 o35Var3 = new o35(context, 6);
        i74 i74Var = new i74(16);
        this.a = context;
        this.c = k94Var;
        this.d = o35Var;
        this.e = o35Var2;
        this.f = d93Var;
        this.g = o35Var3;
        this.h = i74Var;
        int i = mze.a;
        Looper looperMyLooper = Looper.myLooper();
        this.i = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.j = j20.Z;
        this.k = 1;
        this.l = true;
        this.m = wtc.c;
        this.n = new a94(0, mze.D(20L), 0.999f, mze.D(500L));
        this.b = y7e.a;
        this.o = 2000L;
    }
}
