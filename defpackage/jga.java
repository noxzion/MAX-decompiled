package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class jga extends lzd {
    public static final byte[] p = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] q = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean o;

    public static boolean g(ija ijaVar, byte[] bArr) {
        if (ijaVar.a() < bArr.length) {
            return false;
        }
        int i = ijaVar.b;
        byte[] bArr2 = new byte[bArr.length];
        ijaVar.e(0, bArr2, bArr.length);
        ijaVar.G(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // defpackage.lzd
    public final long b(ija ijaVar) {
        byte[] bArr = ijaVar.a;
        return (this.f * ete.D(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // defpackage.lzd
    public final boolean d(ija ijaVar, long j, j1c j1cVar) {
        if (g(ijaVar, p)) {
            byte[] bArrCopyOf = Arrays.copyOf(ijaVar.a, ijaVar.c);
            int i = bArrCopyOf[9] & 255;
            ArrayList arrayListH = ete.h(bArrCopyOf);
            if (((xu5) j1cVar.b) != null) {
                return true;
            }
            uu5 uu5Var = new uu5();
            uu5Var.m = c49.l("audio/opus");
            uu5Var.A = i;
            uu5Var.B = 48000;
            uu5Var.p = arrayListH;
            j1cVar.b = new xu5(uu5Var);
            return true;
        }
        if (!g(ijaVar, q)) {
            oyb.l((xu5) j1cVar.b);
            return false;
        }
        oyb.l((xu5) j1cVar.b);
        if (this.o) {
            return true;
        }
        this.o = true;
        ijaVar.H(8);
        a39 a39VarV = h2g.v(ws6.k((String[]) h2g.x(ijaVar, false, false).b));
        if (a39VarV == null) {
            return true;
        }
        uu5 uu5VarA = ((xu5) j1cVar.b).a();
        uu5VarA.j = a39VarV.b(((xu5) j1cVar.b).k);
        j1cVar.b = new xu5(uu5VarA);
        return true;
    }

    @Override // defpackage.lzd
    public final void f(boolean z) {
        super.f(z);
        if (z) {
            this.o = false;
        }
    }
}
