package defpackage;

/* loaded from: classes.dex */
public final class ky5 {
    public final ape a;
    public cpe d;
    public fa4 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean l;
    public final soe b = new soe(0);
    public final yze c = new yze(3, false);
    public final yze j = new yze(1);
    public final yze k = new yze(3, false);

    public ky5(ape apeVar, cpe cpeVar, fa4 fa4Var) {
        this.a = apeVar;
        this.d = cpeVar;
        this.e = fa4Var;
        this.d = cpeVar;
        this.e = fa4Var;
        apeVar.d(cpeVar.a.f);
        d();
    }

    public final qoe a() {
        if (!this.l) {
            return null;
        }
        soe soeVar = this.b;
        fa4 fa4Var = (fa4) soeVar.o;
        int i = mze.a;
        int i2 = fa4Var.a;
        qoe qoeVar = (qoe) soeVar.p;
        if (qoeVar == null) {
            qoe[] qoeVarArr = this.d.a.k;
            qoeVar = qoeVarArr == null ? null : qoeVarArr[i2];
        }
        if (qoeVar == null || !qoeVar.a) {
            return null;
        }
        return qoeVar;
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
        yze yzeVar;
        qoe qoeVarA = a();
        if (qoeVarA == null) {
            return 0;
        }
        soe soeVar = this.b;
        int length = qoeVarA.d;
        if (length != 0) {
            yzeVar = (yze) soeVar.q;
        } else {
            int i3 = mze.a;
            byte[] bArr = qoeVarA.e;
            int length2 = bArr.length;
            yze yzeVar2 = this.k;
            yzeVar2.F(length2, bArr);
            length = bArr.length;
            yzeVar = yzeVar2;
        }
        boolean z = soeVar.j && soeVar.k[this.f];
        boolean z2 = z || i2 != 0;
        yze yzeVar3 = this.j;
        yzeVar3.a[0] = (byte) ((z2 ? 128 : 0) | length);
        yzeVar3.H(0);
        ape apeVar = this.a;
        apeVar.c(1, yzeVar3);
        apeVar.c(length, yzeVar);
        if (!z2) {
            return length + 1;
        }
        yze yzeVar4 = this.c;
        if (!z) {
            yzeVar4.E(8);
            byte[] bArr2 = yzeVar4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = (byte) 0;
            bArr2[3] = (byte) (i2 & 255);
            bArr2[4] = (byte) ((i >> 24) & 255);
            bArr2[5] = (byte) ((i >> 16) & 255);
            bArr2[6] = (byte) ((i >> 8) & 255);
            bArr2[7] = (byte) (i & 255);
            apeVar.c(8, yzeVar4);
            return length + 9;
        }
        yze yzeVar5 = (yze) soeVar.q;
        int iA = yzeVar5.A();
        yzeVar5.I(-2);
        int i4 = (iA * 6) + 2;
        if (i2 != 0) {
            yzeVar4.E(i4);
            byte[] bArr3 = yzeVar4.a;
            yzeVar5.g(0, bArr3, i4);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & 255);
            bArr3[3] = (byte) (i5 & 255);
        } else {
            yzeVar4 = yzeVar5;
        }
        apeVar.c(i4, yzeVar4);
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
