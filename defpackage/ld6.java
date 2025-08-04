package defpackage;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class ld6 {
    public final ape a;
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
    public final SparseArray d = new SparseArray();
    public final SparseArray e = new SparseArray();
    public kd6 m = new kd6();
    public kd6 n = new kd6();
    public boolean k = false;
    public boolean o = false;

    public ld6(ape apeVar, boolean z, boolean z2) {
        this.a = apeVar;
        this.b = z;
        this.c = z2;
        byte[] bArr = new byte[128];
        this.g = bArr;
        this.f = new wx1(0, 0, 3, bArr);
        kd6 kd6Var = this.n;
        kd6Var.b = false;
        kd6Var.a = false;
    }
}
