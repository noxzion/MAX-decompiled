package defpackage;

import android.util.Pair;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class uza extends vje {
    public static final /* synthetic */ int n = 0;
    public final int e;
    public final yed f;
    public final int g;
    public final int h;
    public final int[] i;
    public final int[] j;
    public final vje[] k;
    public final Object[] l;
    public final HashMap m;

    public uza(vje[] vjeVarArr, Object[] objArr, yed yedVar) {
        this.f = yedVar;
        this.e = yedVar.b.length;
        int length = vjeVarArr.length;
        this.k = vjeVarArr;
        this.i = new int[length];
        this.j = new int[length];
        this.l = objArr;
        this.m = new HashMap();
        int length2 = vjeVarArr.length;
        int i = 0;
        int iP = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length2) {
            vje vjeVar = vjeVarArr[i];
            this.k[i3] = vjeVar;
            this.j[i3] = iP;
            this.i[i3] = i2;
            iP += vjeVar.p();
            i2 += this.k[i3].i();
            this.m.put(objArr[i3], Integer.valueOf(i3));
            i++;
            i3++;
        }
        this.g = iP;
        this.h = i2;
    }

    @Override // defpackage.vje
    public final int a(boolean z) {
        if (this.e == 0) {
            return -1;
        }
        int iR = 0;
        if (z) {
            int[] iArr = this.f.b;
            iR = iArr.length > 0 ? iArr[0] : -1;
        }
        do {
            vje[] vjeVarArr = this.k;
            if (!vjeVarArr[iR].q()) {
                return vjeVarArr[iR].a(z) + this.j[iR];
            }
            iR = r(iR, z);
        } while (iR != -1);
        return -1;
    }

    @Override // defpackage.vje
    public final int b(Object obj) {
        int iB;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.m.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        if (iIntValue == -1 || (iB = this.k[iIntValue].b(obj3)) == -1) {
            return -1;
        }
        return this.i[iIntValue] + iB;
    }

    @Override // defpackage.vje
    public final int c(boolean z) {
        int iS;
        int i = this.e;
        if (i == 0) {
            return -1;
        }
        if (z) {
            int[] iArr = this.f.b;
            iS = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
        } else {
            iS = i - 1;
        }
        do {
            vje[] vjeVarArr = this.k;
            if (!vjeVarArr[iS].q()) {
                return vjeVarArr[iS].c(z) + this.j[iS];
            }
            iS = s(iS, z);
        } while (iS != -1);
        return -1;
    }

    @Override // defpackage.vje
    public final int e(int i, int i2, boolean z) {
        int[] iArr = this.j;
        int iE = oze.e(iArr, i + 1, false, false);
        int i3 = iArr[iE];
        vje[] vjeVarArr = this.k;
        int iE2 = vjeVarArr[iE].e(i - i3, i2 != 2 ? i2 : 0, z);
        if (iE2 != -1) {
            return i3 + iE2;
        }
        int iR = r(iE, z);
        while (iR != -1 && vjeVarArr[iR].q()) {
            iR = r(iR, z);
        }
        if (iR != -1) {
            return vjeVarArr[iR].a(z) + iArr[iR];
        }
        if (i2 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // defpackage.vje
    public final qje g(int i, qje qjeVar, boolean z) {
        int[] iArr = this.i;
        int iE = oze.e(iArr, i + 1, false, false);
        int i2 = this.j[iE];
        this.k[iE].g(i - iArr[iE], qjeVar, z);
        qjeVar.c += i2;
        if (z) {
            Object obj = this.l[iE];
            Object obj2 = qjeVar.b;
            obj2.getClass();
            qjeVar.b = Pair.create(obj, obj2);
        }
        return qjeVar;
    }

    @Override // defpackage.vje
    public final qje h(Object obj, qje qjeVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.m.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i = this.j[iIntValue];
        this.k[iIntValue].h(obj3, qjeVar);
        qjeVar.c += i;
        qjeVar.b = obj;
        return qjeVar;
    }

    @Override // defpackage.vje
    public final int i() {
        return this.h;
    }

    @Override // defpackage.vje
    public final int l(int i, int i2, boolean z) {
        int[] iArr = this.j;
        int iE = oze.e(iArr, i + 1, false, false);
        int i3 = iArr[iE];
        vje[] vjeVarArr = this.k;
        int iL = vjeVarArr[iE].l(i - i3, i2 != 2 ? i2 : 0, z);
        if (iL != -1) {
            return i3 + iL;
        }
        int iS = s(iE, z);
        while (iS != -1 && vjeVarArr[iS].q()) {
            iS = s(iS, z);
        }
        if (iS != -1) {
            return vjeVarArr[iS].c(z) + iArr[iS];
        }
        if (i2 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // defpackage.vje
    public final Object m(int i) {
        int[] iArr = this.i;
        int iE = oze.e(iArr, i + 1, false, false);
        return Pair.create(this.l[iE], this.k[iE].m(i - iArr[iE]));
    }

    @Override // defpackage.vje
    public final tje n(int i, tje tjeVar, long j) {
        int[] iArr = this.j;
        int iE = oze.e(iArr, i + 1, false, false);
        int i2 = iArr[iE];
        int i3 = this.i[iE];
        this.k[iE].n(i - i2, tjeVar, j);
        Object objCreate = this.l[iE];
        if (!tje.q.equals(tjeVar.a)) {
            objCreate = Pair.create(objCreate, tjeVar.a);
        }
        tjeVar.a = objCreate;
        tjeVar.n += i3;
        tjeVar.o += i3;
        return tjeVar;
    }

    @Override // defpackage.vje
    public final int p() {
        return this.g;
    }

    public final int r(int i, boolean z) {
        if (!z) {
            if (i < this.e - 1) {
                return i + 1;
            }
            return -1;
        }
        yed yedVar = this.f;
        int i2 = yedVar.c[i] + 1;
        int[] iArr = yedVar.b;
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
        yed yedVar = this.f;
        int i2 = yedVar.c[i] - 1;
        if (i2 >= 0) {
            return yedVar.b[i2];
        }
        return -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public uza(Collection collection, yed yedVar) {
        vje[] vjeVarArr = new vje[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            vjeVarArr[i2] = ((ef8) it.next()).b();
            i2++;
        }
        Object[] objArr = new Object[collection.size()];
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            objArr[i] = ((ef8) it2.next()).a();
            i++;
        }
        this(vjeVarArr, objArr, yedVar);
    }
}
