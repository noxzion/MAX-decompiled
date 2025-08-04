package defpackage;

import java.io.EOFException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class lj6 implements bpe {
    public static final xu5 g;
    public static final xu5 h;
    public final yo a = new yo(1);
    public final bpe b;
    public final xu5 c;
    public xu5 d;
    public byte[] e;
    public int f;

    static {
        uu5 uu5Var = new uu5();
        uu5Var.m = c49.l("application/id3");
        g = uu5Var.a();
        uu5 uu5Var2 = new uu5();
        uu5Var2.m = c49.l("application/x-emsg");
        h = uu5Var2.a();
    }

    public lj6(bpe bpeVar, int i) {
        this.b = bpeVar;
        if (i == 1) {
            this.c = g;
        } else {
            if (i != 3) {
                throw new IllegalArgumentException(wn6.h(i, "Unknown metadataType: "));
            }
            this.c = h;
        }
        this.e = new byte[0];
        this.f = 0;
    }

    @Override // defpackage.bpe
    public final void a(long j, int i, int i2, int i3, zoe zoeVar) {
        this.d.getClass();
        int i4 = this.f - i3;
        ija ijaVar = new ija(Arrays.copyOfRange(this.e, i4 - i2, i4));
        byte[] bArr = this.e;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.f = i3;
        String str = this.d.n;
        xu5 xu5Var = this.c;
        if (!oze.a(str, xu5Var.n)) {
            if (!"application/x-emsg".equals(this.d.n)) {
                ez3.j0("Ignoring sample for unsupported format: " + this.d.n);
                return;
            }
            this.a.getClass();
            w05 w05VarZ = yo.Z(ijaVar);
            xu5 xu5VarK = w05VarZ.k();
            String str2 = xu5Var.n;
            if (xu5VarK == null || !oze.a(str2, xu5VarK.n)) {
                ez3.j0("Ignoring EMSG. Expected it to contain wrapped " + str2 + " but actual wrapped format: " + w05VarZ.k());
                return;
            }
            byte[] bArrO = w05VarZ.o();
            bArrO.getClass();
            ijaVar = new ija(bArrO);
        }
        int iA = ijaVar.a();
        this.b.b(ijaVar, iA, 0);
        this.b.a(j, i, iA, 0, zoeVar);
    }

    @Override // defpackage.bpe
    public final void b(ija ijaVar, int i, int i2) {
        int i3 = this.f + i;
        byte[] bArr = this.e;
        if (bArr.length < i3) {
            this.e = Arrays.copyOf(bArr, (i3 / 2) + i3);
        }
        ijaVar.e(this.f, this.e, i);
        this.f += i;
    }

    @Override // defpackage.bpe
    public final int c(jz3 jz3Var, int i, boolean z) throws EOFException {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (bArr.length < i2) {
            this.e = Arrays.copyOf(bArr, (i2 / 2) + i2);
        }
        int i3 = jz3Var.read(this.e, this.f, i);
        if (i3 != -1) {
            this.f += i3;
            return i3;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.bpe
    public final void e(xu5 xu5Var) {
        this.d = xu5Var;
        this.b.e(this.c);
    }
}
