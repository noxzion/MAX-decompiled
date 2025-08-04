package defpackage;

import android.net.Uri;
import android.util.Pair;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class th6 {
    public final wh6 a;
    public final oz3 b;
    public final oz3 c;
    public final mod d;
    public final Uri[] e;
    public final vu5[] f;
    public final f84 g;
    public final toe h;
    public final List i;
    public final bza k;
    public boolean l;
    public BehindLiveWindowException n;
    public Uri o;
    public boolean p;
    public f55 q;
    public boolean s;
    public final nfc j = new nfc(16);
    public byte[] m = mze.f;
    public long r = -9223372036854775807L;

    public th6(wh6 wh6Var, f84 f84Var, Uri[] uriArr, vu5[] vu5VarArr, e3 e3Var, bqe bqeVar, mod modVar, List list, bza bzaVar) {
        this.a = wh6Var;
        this.g = f84Var;
        this.e = uriArr;
        this.f = vu5VarArr;
        this.d = modVar;
        this.i = list;
        this.k = bzaVar;
        oz3 oz3VarA = ((mz3) e3Var.a).a();
        this.b = oz3VarA;
        if (bqeVar != null) {
            oz3VarA.O(bqeVar);
        }
        this.c = ((mz3) e3Var.a).a();
        this.h = new toe("", vu5VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uriArr.length; i++) {
            if ((vu5VarArr[i].X & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        toe toeVar = this.h;
        int[] iArrH = xie.H(arrayList);
        qh6 qh6Var = new qh6(toeVar, iArrH);
        qh6Var.g = qh6Var.q(toeVar.c[iArrH[0]]);
        this.q = qh6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.z18[] a(defpackage.zh6 r20, long r21) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th6.a(zh6, long):z18[]");
    }

    public final int b(zh6 zh6Var) {
        if (zh6Var.D0 == -1) {
            return 1;
        }
        mi6 mi6VarA = this.g.a(this.e[this.h.a(zh6Var.o)], false);
        mi6VarA.getClass();
        int i = (int) (zh6Var.y0 - mi6VarA.k);
        if (i < 0) {
            return 1;
        }
        ws6 ws6Var = mi6VarA.r;
        ws6 ws6Var2 = i < ws6Var.size() ? ((hi6) ws6Var.get(i)).B0 : mi6VarA.s;
        int size = ws6Var2.size();
        int i2 = zh6Var.D0;
        if (i2 >= size) {
            return 2;
        }
        di6 di6Var = (di6) ws6Var2.get(i2);
        if (di6Var.B0) {
            return 0;
        }
        return mze.a(Uri.parse(mt0.D(mi6VarA.a, di6Var.a)), zh6Var.b.a) ? 1 : 2;
    }

    public final Pair c(zh6 zh6Var, boolean z, mi6 mi6Var, long j, long j2) {
        boolean z2 = true;
        if (zh6Var != null && !z) {
            boolean z3 = zh6Var.W0;
            long jB = zh6Var.y0;
            int i = zh6Var.D0;
            if (!z3) {
                return new Pair(Long.valueOf(jB), Integer.valueOf(i));
            }
            if (i == -1) {
                jB = zh6Var.b();
            }
            return new Pair(Long.valueOf(jB), Integer.valueOf(i != -1 ? i + 1 : -1));
        }
        long j3 = mi6Var.u + j;
        if (zh6Var != null && !this.p) {
            j2 = zh6Var.Z;
        }
        boolean z4 = mi6Var.o;
        long j4 = mi6Var.k;
        ws6 ws6Var = mi6Var.r;
        if (!z4 && j2 >= j3) {
            return new Pair(Long.valueOf(j4 + ws6Var.size()), -1);
        }
        long j5 = j2 - j;
        Long lValueOf = Long.valueOf(j5);
        int i2 = 0;
        if (this.g.Y && zh6Var != null) {
            z2 = false;
        }
        int iE = mze.e(lValueOf, ws6Var, z2);
        long j6 = iE + j4;
        if (iE >= 0) {
            hi6 hi6Var = (hi6) ws6Var.get(iE);
            long j7 = hi6Var.X + hi6Var.c;
            ws6 ws6Var2 = mi6Var.s;
            ws6 ws6Var3 = j5 < j7 ? hi6Var.B0 : ws6Var2;
            while (true) {
                if (i2 >= ws6Var3.size()) {
                    break;
                }
                di6 di6Var = (di6) ws6Var3.get(i2);
                if (j5 >= di6Var.X + di6Var.c) {
                    i2++;
                } else if (di6Var.A0) {
                    j6 += ws6Var3 == ws6Var2 ? 1L : 0L;
                    i = i2;
                }
            }
        }
        return new Pair(Long.valueOf(j6), Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final mh6 d(Uri uri, int i) {
        if (uri == null) {
            return null;
        }
        nfc nfcVar = this.j;
        byte[] bArr = (byte[]) ((q16) nfcVar.b).remove(uri);
        if (bArr != null) {
            return null;
        }
        xz3 xz3Var = new xz3(uri, 0L, 1, null, Collections.emptyMap(), 0L, -1L, null, 1, null);
        vu5 vu5Var = this.f[i];
        int iK = this.q.k();
        Object objM = this.q.m();
        byte[] bArr2 = this.m;
        mh6 mh6Var = new mh6(this.c, xz3Var, 3, vu5Var, iK, objM, -9223372036854775807L, -9223372036854775807L);
        if (bArr2 == null) {
            bArr2 = mze.f;
        }
        mh6Var.y0 = bArr2;
        return mh6Var;
    }
}
