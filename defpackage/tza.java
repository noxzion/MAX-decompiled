package defpackage;

import android.util.Pair;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class tza extends uje {
    public final int X;
    public final int[] Y;
    public final int[] Z;
    public final int b;
    public final xed c;
    public final int o;
    public final uje[] w0;
    public final Object[] x0;
    public final HashMap y0;

    public tza(Collection collection, xed xedVar) {
        this.c = xedVar;
        this.b = xedVar.b.length;
        int size = collection.size();
        this.Y = new int[size];
        this.Z = new int[size];
        this.w0 = new uje[size];
        this.x0 = new Object[size];
        this.y0 = new HashMap();
        Iterator it = collection.iterator();
        int iP = 0;
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            df8 df8Var = (df8) it.next();
            this.w0[i2] = df8Var.b();
            this.Z[i2] = iP;
            this.Y[i2] = i;
            iP += this.w0[i2].p();
            i += this.w0[i2].i();
            this.x0[i2] = df8Var.a();
            this.y0.put(this.x0[i2], Integer.valueOf(i2));
            i2++;
        }
        this.o = iP;
        this.X = i;
    }

    @Override // defpackage.uje
    public final int a(boolean z) {
        if (this.b == 0) {
            return -1;
        }
        int iR = 0;
        if (z) {
            int[] iArr = this.c.b;
            iR = iArr.length > 0 ? iArr[0] : -1;
        }
        do {
            uje[] ujeVarArr = this.w0;
            if (!ujeVarArr[iR].q()) {
                return ujeVarArr[iR].a(z) + this.Z[iR];
            }
            iR = r(iR, z);
        } while (iR != -1);
        return -1;
    }

    @Override // defpackage.uje
    public final int b(Object obj) {
        int iB;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.y0.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        if (iIntValue == -1 || (iB = this.w0[iIntValue].b(obj3)) == -1) {
            return -1;
        }
        return this.Y[iIntValue] + iB;
    }

    @Override // defpackage.uje
    public final int c(boolean z) {
        int iS;
        int i = this.b;
        if (i == 0) {
            return -1;
        }
        if (z) {
            int[] iArr = this.c.b;
            iS = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
        } else {
            iS = i - 1;
        }
        do {
            uje[] ujeVarArr = this.w0;
            if (!ujeVarArr[iS].q()) {
                return ujeVarArr[iS].c(z) + this.Z[iS];
            }
            iS = s(iS, z);
        } while (iS != -1);
        return -1;
    }

    @Override // defpackage.uje
    public final int e(int i, int i2, boolean z) {
        int[] iArr = this.Z;
        int iC = mze.c(i + 1, iArr);
        int i3 = iArr[iC];
        uje[] ujeVarArr = this.w0;
        int iE = ujeVarArr[iC].e(i - i3, i2 == 2 ? 0 : i2, z);
        if (iE != -1) {
            return i3 + iE;
        }
        int iR = r(iC, z);
        while (iR != -1 && ujeVarArr[iR].q()) {
            iR = r(iR, z);
        }
        if (iR != -1) {
            return ujeVarArr[iR].a(z) + iArr[iR];
        }
        if (i2 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // defpackage.uje
    public final pje g(int i, pje pjeVar, boolean z) {
        int[] iArr = this.Y;
        int iC = mze.c(i + 1, iArr);
        int i2 = this.Z[iC];
        this.w0[iC].g(i - iArr[iC], pjeVar, z);
        pjeVar.c += i2;
        if (z) {
            Object obj = this.x0[iC];
            Object obj2 = pjeVar.b;
            obj2.getClass();
            pjeVar.b = Pair.create(obj, obj2);
        }
        return pjeVar;
    }

    @Override // defpackage.uje
    public final pje h(Object obj, pje pjeVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.y0.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i = this.Z[iIntValue];
        this.w0[iIntValue].h(obj3, pjeVar);
        pjeVar.c += i;
        pjeVar.b = obj;
        return pjeVar;
    }

    @Override // defpackage.uje
    public final int i() {
        return this.X;
    }

    @Override // defpackage.uje
    public final int l(int i, int i2, boolean z) {
        int[] iArr = this.Z;
        int iC = mze.c(i + 1, iArr);
        int i3 = iArr[iC];
        uje[] ujeVarArr = this.w0;
        int iL = ujeVarArr[iC].l(i - i3, i2 == 2 ? 0 : i2, z);
        if (iL != -1) {
            return i3 + iL;
        }
        int iS = s(iC, z);
        while (iS != -1 && ujeVarArr[iS].q()) {
            iS = s(iS, z);
        }
        if (iS != -1) {
            return ujeVarArr[iS].c(z) + iArr[iS];
        }
        if (i2 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // defpackage.uje
    public final Object m(int i) {
        int[] iArr = this.Y;
        int iC = mze.c(i + 1, iArr);
        return Pair.create(this.x0[iC], this.w0[iC].m(i - iArr[iC]));
    }

    @Override // defpackage.uje
    public final sje n(int i, sje sjeVar, long j) {
        int[] iArr = this.Z;
        int iC = mze.c(i + 1, iArr);
        int i2 = iArr[iC];
        int i3 = this.Y[iC];
        this.w0[iC].n(i - i2, sjeVar, j);
        Object objCreate = this.x0[iC];
        if (!sje.G0.equals(sjeVar.a)) {
            objCreate = Pair.create(objCreate, sjeVar.a);
        }
        sjeVar.a = objCreate;
        sjeVar.D0 += i3;
        sjeVar.E0 += i3;
        return sjeVar;
    }

    @Override // defpackage.uje
    public final int p() {
        return this.o;
    }

    public final int r(int i, boolean z) {
        if (!z) {
            if (i < this.b - 1) {
                return i + 1;
            }
            return -1;
        }
        xed xedVar = this.c;
        int i2 = xedVar.c[i] + 1;
        int[] iArr = xedVar.b;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    public final int s(int i, boolean z) {
        if (!z) {
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }
        xed xedVar = this.c;
        int i2 = xedVar.c[i] - 1;
        if (i2 >= 0) {
            return xedVar.b[i2];
        }
        return -1;
    }
}
