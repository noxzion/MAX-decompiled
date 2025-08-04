package defpackage;

import java.io.EOFException;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class kj6 implements ape {
    public static final vu5 g;
    public static final vu5 h;
    public final xo a = new xo(1);
    public final ape b;
    public final vu5 c;
    public vu5 d;
    public byte[] e;
    public int f;

    static {
        tu5 tu5Var = new tu5();
        tu5Var.k = "application/id3";
        g = tu5Var.a();
        tu5 tu5Var2 = new tu5();
        tu5Var2.k = "application/x-emsg";
        h = tu5Var2.a();
    }

    public kj6(ape apeVar, int i) {
        this.b = apeVar;
        if (i == 1) {
            this.c = g;
        } else {
            if (i != 3) {
                throw new IllegalArgumentException(m4b.h(33, i, "Unknown metadataType: "));
            }
            this.c = h;
        }
        this.e = new byte[0];
        this.f = 0;
    }

    @Override // defpackage.ape
    public final int a(iz3 iz3Var, int i, boolean z) throws EOFException {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (bArr.length < i2) {
            this.e = Arrays.copyOf(bArr, (i2 / 2) + i2);
        }
        int i3 = iz3Var.read(this.e, this.f, i);
        if (i3 != -1) {
            this.f += i3;
            return i3;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.ape
    public final void b(long j, int i, int i2, int i3, yoe yoeVar) {
        this.d.getClass();
        int i4 = this.f - i3;
        yze yzeVar = new yze(Arrays.copyOfRange(this.e, i4 - i2, i4));
        byte[] bArr = this.e;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.f = i3;
        String str = this.d.A0;
        vu5 vu5Var = this.c;
        if (!mze.a(str, vu5Var.A0)) {
            if (!"application/x-emsg".equals(this.d.A0)) {
                String strValueOf = String.valueOf(this.d.A0);
                if (strValueOf.length() != 0) {
                    "Ignoring sample for unsupported format: ".concat(strValueOf);
                    return;
                }
                return;
            }
            this.a.getClass();
            v05 v05VarV = xo.V(yzeVar);
            vu5 vu5VarK = v05VarV.k();
            if (vu5VarK == null || !mze.a(vu5Var.A0, vu5VarK.A0)) {
                Objects.toString(v05VarV.k());
                return;
            } else {
                byte[] bArrO = v05VarV.o();
                bArrO.getClass();
                yzeVar = new yze(bArrO);
            }
        }
        int iC = yzeVar.c();
        this.b.c(iC, yzeVar);
        this.b.b(j, i, iC, i3, yoeVar);
    }

    @Override // defpackage.ape
    public final void c(int i, yze yzeVar) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (bArr.length < i2) {
            this.e = Arrays.copyOf(bArr, (i2 / 2) + i2);
        }
        yzeVar.g(this.f, this.e, i);
        this.f += i;
    }

    @Override // defpackage.ape
    public final void d(vu5 vu5Var) {
        this.d = vu5Var;
        this.b.d(this.c);
    }
}
