package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;

/* loaded from: classes.dex */
public final class b5b {
    public final ContentResolver a;
    public final Resources b;
    public final AssetManager c;
    public final w66 d;
    public final iq6 e;
    public final nfc f;
    public final vl4 g;
    public final boolean h;
    public final boolean i = false;
    public final h25 j;
    public final qe4 k;
    public final o3e l;
    public final el8 m;
    public final el8 n;
    public final m54 o;
    public final mxa p;
    public final lv1 q;
    public final int r;
    public final boolean s;

    public b5b(Context context, w66 w66Var, iq6 iq6Var, nfc nfcVar, vl4 vl4Var, boolean z, h25 h25Var, qe4 qe4Var, qe4 qe4Var2, qe4 qe4Var3, o3e o3eVar, m54 m54Var, mxa mxaVar, int i, lv1 lv1Var) {
        this.a = context.getApplicationContext().getContentResolver();
        this.b = context.getApplicationContext().getResources();
        this.c = context.getApplicationContext().getAssets();
        this.d = w66Var;
        this.e = iq6Var;
        this.f = nfcVar;
        this.g = vl4Var;
        this.h = z;
        this.j = h25Var;
        this.k = qe4Var;
        this.n = qe4Var2;
        this.m = qe4Var3;
        this.l = o3eVar;
        this.o = m54Var;
        this.p = mxaVar;
        new ns7();
        new ns7();
        this.r = i;
        this.q = lv1Var;
        this.s = false;
    }

    public final i24 a(y4b y4bVar) {
        return new i24(this.d, this.j.a(), this.e, this.f, this.g, this.h, this.i, y4bVar, this.r, this.q);
    }

    public final gbc b(y4b y4bVar, boolean z, wr6 wr6Var) {
        return new gbc(this.j.c(), this.k, y4bVar, z, wr6Var);
    }
}
