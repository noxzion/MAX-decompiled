package defpackage;

/* loaded from: classes.dex */
public final class ly5 {
    public final bpe a;
    public dpe d;
    public ga4 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean l;
    public final soe b = new soe(1);
    public final ija c = new ija();
    public final ija j = new ija(1);
    public final ija k = new ija();

    public ly5(bpe bpeVar, dpe dpeVar, ga4 ga4Var) {
        this.a = bpeVar;
        this.d = dpeVar;
        this.e = ga4Var;
        this.d = dpeVar;
        this.e = ga4Var;
        bpeVar.e(dpeVar.a.f);
        d();
    }

    public final roe a() {
        if (!this.l) {
            return null;
        }
        soe soeVar = this.b;
        ga4 ga4Var = (ga4) soeVar.o;
        int i = oze.a;
        int i2 = ga4Var.a;
        roe roeVar = (roe) soeVar.p;
        if (roeVar == null) {
            roe[] roeVarArr = this.d.a.k;
            roeVar = roeVarArr == null ? null : roeVarArr[i2];
        }
        if (roeVar == null || !roeVar.a) {
            return null;
        }
        return roeVar;
    }

    public final boolean b() {
        this.f++;
        if (!this.l) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.f;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }

    public final int c(int i, int i2) {
        ija ijaVar;
        roe roeVarA = a();
        if (roeVarA == null) {
            return 0;
        }
        soe soeVar = this.b;
        int length = roeVarA.d;
        if (length != 0) {
            ijaVar = (ija) soeVar.q;
        } else {
            int i3 = oze.a;
            byte[] bArr = roeVarA.e;
            int length2 = bArr.length;
            ija ijaVar2 = this.k;
            ijaVar2.E(length2, bArr);
            length = bArr.length;
            ijaVar = ijaVar2;
        }
        boolean z = soeVar.j && soeVar.k[this.f];
        boolean z2 = z || i2 != 0;
        ija ijaVar3 = this.j;
        ijaVar3.a[0] = (byte) ((z2 ? 128 : 0) | length);
        ijaVar3.G(0);
        bpe bpeVar = this.a;
        bpeVar.b(ijaVar3, 1, 1);
        bpeVar.b(ijaVar, length, 1);
        if (!z2) {
            return length + 1;
        }
        ija ijaVar4 = this.c;
        if (!z) {
            ijaVar4.D(8);
            byte[] bArr2 = ijaVar4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = (byte) 0;
            bArr2[3] = (byte) (i2 & 255);
            bArr2[4] = (byte) ((i >> 24) & 255);
            bArr2[5] = (byte) ((i >> 16) & 255);
            bArr2[6] = (byte) ((i >> 8) & 255);
            bArr2[7] = (byte) (i & 255);
            bpeVar.b(ijaVar4, 8, 1);
            return length + 9;
        }
        ija ijaVar5 = (ija) soeVar.q;
        int iA = ijaVar5.A();
        ijaVar5.H(-2);
        int i4 = (iA * 6) + 2;
        if (i2 != 0) {
            ijaVar4.D(i4);
            byte[] bArr3 = ijaVar4.a;
            ijaVar5.e(0, bArr3, i4);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & 255);
            bArr3[3] = (byte) (i5 & 255);
        } else {
            ijaVar4 = ijaVar5;
        }
        bpeVar.b(ijaVar4, i4, 1);
        return length + 1 + i4;
    }

    public final void d() {
        soe soeVar = this.b;
        soeVar.c = 0;
        soeVar.m = 0L;
        soeVar.n = false;
        soeVar.j = false;
        soeVar.l = false;
        soeVar.p = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.l = false;
    }
}
