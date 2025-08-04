package defpackage;

/* loaded from: classes.dex */
public final class dy2 {
    public final bpe a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long[] k;
    public int[] l;

    public dy2(int i, int i2, long j, int i3, bpe bpeVar) {
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        oyb.d(z);
        this.d = j;
        this.e = i3;
        this.a = bpeVar;
        int i4 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.b = (i2 == 2 ? 1667497984 : 1651965952) | i4;
        this.c = i2 == 2 ? i4 | 1650720768 : -1;
        this.k = new long[512];
        this.l = new int[512];
    }

    public final ztc a(int i) {
        return new ztc(((this.d * 1) / this.e) * this.l[i], this.k[i]);
    }

    public final ttc b(long j) {
        int i = (int) (j / ((this.d * 1) / this.e));
        int iE = oze.e(this.l, i, true, true);
        if (this.l[iE] == i) {
            ztc ztcVarA = a(iE);
            return new ttc(ztcVarA, ztcVarA);
        }
        ztc ztcVarA2 = a(iE);
        int i2 = iE + 1;
        return i2 < this.k.length ? new ttc(ztcVarA2, a(i2)) : new ttc(ztcVarA2, ztcVarA2);
    }
}
