package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class iga extends lzd {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};

    public static boolean g(yze yzeVar, byte[] bArr) {
        if (yzeVar.c() < bArr.length) {
            return false;
        }
        int i = yzeVar.b;
        byte[] bArr2 = new byte[bArr.length];
        yzeVar.g(0, bArr2, bArr.length);
        yzeVar.H(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // defpackage.lzd
    public final long c(yze yzeVar) {
        int i;
        byte[] bArr = yzeVar.a;
        byte b = bArr[0];
        int i2 = b & 255;
        int i3 = b & 3;
        if (i3 != 0) {
            i = 2;
            if (i3 != 1 && i3 != 2) {
                i = bArr[1] & 63;
            }
        } else {
            i = 1;
        }
        int i4 = i2 >> 3;
        return (this.f * (i * (i4 >= 16 ? 2500 << r0 : i4 >= 12 ? 10000 << (i4 & 1) : (i4 & 3) == 3 ? 60000 : 10000 << r0))) / 1000000;
    }

    @Override // defpackage.lzd
    public final boolean e(yze yzeVar, long j, v2b v2bVar) {
        if (g(yzeVar, o)) {
            byte[] bArrCopyOf = Arrays.copyOf(yzeVar.a, yzeVar.c);
            int i = bArrCopyOf[9] & 255;
            ArrayList arrayListG = xie.g(bArrCopyOf);
            swb.h(((vu5) v2bVar.b) == null);
            tu5 tu5Var = new tu5();
            tu5Var.k = "audio/opus";
            tu5Var.x = i;
            tu5Var.y = 48000;
            tu5Var.m = arrayListG;
            v2bVar.b = new vu5(tu5Var);
            return true;
        }
        if (!g(yzeVar, p)) {
            swb.i((vu5) v2bVar.b);
            return false;
        }
        swb.i((vu5) v2bVar.b);
        yzeVar.I(8);
        y29 y29VarZ = r1g.z(ws6.k((String[]) r1g.C(yzeVar, false, false).a));
        if (y29VarZ == null) {
            return true;
        }
        tu5 tu5VarA = ((vu5) v2bVar.b).a();
        y29 y29Var = ((vu5) v2bVar.b).y0;
        if (y29Var != null) {
            w29[] w29VarArr = y29Var.a;
            if (w29VarArr.length != 0) {
                int i2 = mze.a;
                w29[] w29VarArr2 = y29VarZ.a;
                Object[] objArrCopyOf = Arrays.copyOf(w29VarArr2, w29VarArr2.length + w29VarArr.length);
                System.arraycopy(w29VarArr, 0, objArrCopyOf, w29VarArr2.length, w29VarArr.length);
                y29VarZ = new y29((w29[]) objArrCopyOf);
            }
        }
        tu5VarA.i = y29VarZ;
        v2bVar.b = new vu5(tu5VarA);
        return true;
    }
}
