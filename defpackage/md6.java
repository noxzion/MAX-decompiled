package defpackage;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class md6 {
    public final bpe a;
    public final boolean b;
    public final boolean c;
    public final wx1 f;
    public byte[] g;
    public int h;
    public int i;
    public long j;
    public long l;
    public long p;
    public long q;
    public boolean r;
    public boolean s;
    public final SparseArray d = new SparseArray();
    public final SparseArray e = new SparseArray();
    public kd6 m = new kd6();
    public kd6 n = new kd6();
    public boolean k = false;
    public boolean o = false;

    public md6(bpe bpeVar, boolean z, boolean z2) {
        this.a = bpeVar;
        this.b = z;
        this.c = z2;
        byte[] bArr = new byte[128];
        this.g = bArr;
        this.f = new wx1(0, 0, 4, bArr);
        kd6 kd6Var = this.n;
        kd6Var.b = false;
        kd6Var.a = false;
    }

    public final void a() {
        boolean z;
        int i;
        boolean z2 = false;
        if (this.b) {
            kd6 kd6Var = this.n;
            z = kd6Var.b && ((i = kd6Var.d) == 7 || i == 2);
        } else {
            z = this.s;
        }
        boolean z3 = this.r;
        int i2 = this.i;
        if (i2 == 5 || (z && i2 == 1)) {
            z2 = true;
        }
        this.r = z3 | z2;
    }
}
