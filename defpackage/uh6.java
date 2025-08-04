package defpackage;

import android.net.Uri;
import android.util.Pair;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class uh6 {
    public final xh6 a;
    public final qz3 b;
    public final qz3 c;
    public final gvf d;
    public final Uri[] e;
    public final xu5[] f;
    public final f84 g;
    public final uoe h;
    public final List i;
    public final cza k;
    public final long l;
    public boolean m;
    public BehindLiveWindowException o;
    public Uri p;
    public boolean q;
    public g55 r;
    public boolean t;
    public final lv1 j = new lv1(17);
    public byte[] n = oze.f;
    public long s = -9223372036854775807L;

    public uh6(xh6 xh6Var, f84 f84Var, Uri[] uriArr, xu5[] xu5VarArr, x3a x3aVar, cqe cqeVar, gvf gvfVar, long j, List list, cza czaVar) {
        this.a = xh6Var;
        this.g = f84Var;
        this.e = uriArr;
        this.f = xu5VarArr;
        this.d = gvfVar;
        this.l = j;
        this.i = list;
        this.k = czaVar;
        qz3 qz3VarA = ((nz3) x3aVar.b).a();
        this.b = qz3VarA;
        if (cqeVar != null) {
            qz3VarA.H(cqeVar);
        }
        this.c = ((nz3) x3aVar.b).a();
        this.h = new uoe("", xu5VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uriArr.length; i++) {
            if ((xu5VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        uoe uoeVar = this.h;
        int[] iArrH = xie.H(arrayList);
        rh6 rh6Var = new rh6(uoeVar, iArrH);
        rh6Var.g = rh6Var.s(uoeVar.d[iArrH[0]]);
        this.r = rh6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.a28[] a(defpackage.ai6 r20, long r21) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh6.a(ai6, long):a28[]");
    }

    public final int b(ai6 ai6Var) {
        if (ai6Var.D0 == -1) {
            return 1;
        }
        ni6 ni6VarB = this.g.b(this.e[this.h.d(ai6Var.o)], false);
        ni6VarB.getClass();
        int i = (int) (ai6Var.y0 - ni6VarB.k);
        if (i < 0) {
            return 1;
        }
        ws6 ws6Var = ni6VarB.r;
        ws6 ws6Var2 = i < ws6Var.size() ? ((ii6) ws6Var.get(i)).B0 : ni6VarB.s;
        int size = ws6Var2.size();
        int i2 = ai6Var.D0;
        if (i2 >= size) {
            return 2;
        }
        ei6 ei6Var = (ei6) ws6Var2.get(i2);
        if (ei6Var.B0) {
            return 0;
        }
        return oze.a(Uri.parse(pa2.I(ni6VarB.a, ei6Var.a)), ai6Var.b.a) ? 1 : 2;
    }

    public final Pair c(ai6 ai6Var, boolean z, ni6 ni6Var, long j, long j2) {
        boolean z2 = true;
        if (ai6Var != null && !z) {
            boolean z3 = ai6Var.X0;
            long jB = ai6Var.y0;
            int i = ai6Var.D0;
            if (!z3) {
                return new Pair(Long.valueOf(jB), Integer.valueOf(i));
            }
            if (i == -1) {
                jB = ai6Var.b();
            }
            return new Pair(Long.valueOf(jB), Integer.valueOf(i != -1 ? i + 1 : -1));
        }
        long j3 = ni6Var.u + j;
        if (ai6Var != null && !this.q) {
            j2 = ai6Var.Z;
        }
        boolean z4 = ni6Var.o;
        long j4 = ni6Var.k;
        ws6 ws6Var = ni6Var.r;
        if (!z4 && j2 >= j3) {
            return new Pair(Long.valueOf(j4 + ws6Var.size()), -1);
        }
        long j5 = j2 - j;
        Long lValueOf = Long.valueOf(j5);
        int i2 = 0;
        if (this.g.Y && ai6Var != null) {
            z2 = false;
        }
        int iD = oze.d(lValueOf, ws6Var, z2);
        long j6 = iD + j4;
        if (iD >= 0) {
            ii6 ii6Var = (ii6) ws6Var.get(iD);
            long j7 = ii6Var.X + ii6Var.c;
            ws6 ws6Var2 = ni6Var.s;
            ws6 ws6Var3 = j5 < j7 ? ii6Var.B0 : ws6Var2;
            while (true) {
                if (i2 >= ws6Var3.size()) {
                    break;
                }
                ei6 ei6Var = (ei6) ws6Var3.get(i2);
                if (j5 >= ei6Var.X + ei6Var.c) {
                    i2++;
                } else if (ei6Var.A0) {
                    j6 += ws6Var3 == ws6Var2 ? 1L : 0L;
                    i = i2;
                }
            }
        }
        return new Pair(Long.valueOf(j6), Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final nh6 d(Uri uri, int i, boolean z) {
        if (uri == null) {
            return null;
        }
        lv1 lv1Var = this.j;
        byte[] bArr = (byte[]) ((q16) lv1Var.b).remove(uri);
        if (bArr != null) {
            return null;
        }
        yz3 yz3Var = new yz3(uri, 0L, 1, null, Collections.emptyMap(), 0L, -1L, null, 1, null);
        xu5 xu5Var = this.f[i];
        int iK = this.r.k();
        Object objM = this.r.m();
        byte[] bArr2 = this.n;
        nh6 nh6Var = new nh6(this.c, yz3Var, 3, xu5Var, iK, objM, -9223372036854775807L, -9223372036854775807L);
        if (bArr2 == null) {
            bArr2 = oze.f;
        }
        nh6Var.y0 = bArr2;
        return nh6Var;
    }
}
