package defpackage;

import java.io.EOFException;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ka9 extends d8 {
    public static final lg8 j;
    public static final byte[] k;
    public static final byte[] l;
    public static final byte[] m;
    public final lg8 f;
    public long g;
    public final uu0 h;
    public final List i;

    static {
        Pattern pattern = lg8.d;
        oyb.A("multipart/mixed");
        oyb.A("multipart/alternative");
        oyb.A("multipart/digest");
        oyb.A("multipart/parallel");
        j = oyb.A("multipart/form-data");
        k = new byte[]{(byte) 58, (byte) 32};
        l = new byte[]{(byte) 13, (byte) 10};
        byte b = (byte) 45;
        m = new byte[]{b, b};
    }

    public ka9(uu0 uu0Var, lg8 lg8Var, List list) {
        super(3);
        this.h = uu0Var;
        this.i = list;
        Pattern pattern = lg8.d;
        this.f = oyb.A(lg8Var + "; boundary=" + uu0Var.j());
        this.g = -1L;
    }

    @Override // defpackage.d8
    public final void J(zs0 zs0Var) throws EOFException {
        K(zs0Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long K(zs0 zs0Var, boolean z) throws EOFException {
        wr0 wr0Var;
        zs0 wr0Var2;
        if (z) {
            wr0Var2 = new wr0();
            wr0Var = wr0Var2;
        } else {
            wr0Var = 0;
            wr0Var2 = zs0Var;
        }
        List list = this.i;
        int size = list.size();
        long j2 = 0;
        int i = 0;
        while (true) {
            uu0 uu0Var = this.h;
            byte[] bArr = m;
            byte[] bArr2 = l;
            if (i >= size) {
                wr0Var2.write(bArr);
                wr0Var2.M(uu0Var);
                wr0Var2.write(bArr);
                wr0Var2.write(bArr2);
                if (!z) {
                    return j2;
                }
                long j3 = j2 + wr0Var.b;
                wr0Var.m();
                return j3;
            }
            ja9 ja9Var = (ja9) list.get(i);
            ye6 ye6Var = ja9Var.a;
            wr0Var2.write(bArr);
            wr0Var2.M(uu0Var);
            wr0Var2.write(bArr2);
            if (ye6Var != null) {
                int size2 = ye6Var.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    wr0Var2.L(ye6Var.b(i2)).write(k).L(ye6Var.d(i2)).write(bArr2);
                }
            }
            d8 d8Var = ja9Var.b;
            lg8 lg8VarI = d8Var.i();
            if (lg8VarI != null) {
                wr0Var2.L("Content-Type: ").L(lg8VarI.a).write(bArr2);
            }
            long jH = d8Var.h();
            if (jH != -1) {
                wr0Var2.L("Content-Length: ").i0(jH).write(bArr2);
            } else if (z) {
                wr0Var.m();
                return -1L;
            }
            wr0Var2.write(bArr2);
            if (z) {
                j2 += jH;
            } else {
                d8Var.J(wr0Var2);
            }
            wr0Var2.write(bArr2);
            i++;
        }
    }

    @Override // defpackage.d8
    public final long h() throws EOFException {
        long j2 = this.g;
        if (j2 != -1) {
            return j2;
        }
        long jK = K(null, true);
        this.g = jK;
        return jK;
    }

    @Override // defpackage.d8
    public final lg8 i() {
        return this.f;
    }
}
