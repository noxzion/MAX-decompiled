package defpackage;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zi0 implements f55 {
    public final toe a;
    public final int b;
    public final int[] c;
    public final vu5[] d;
    public final long[] e;
    public int f;

    public zi0(toe toeVar, int[] iArr) {
        int i = 0;
        swb.h(iArr.length > 0);
        toeVar.getClass();
        this.a = toeVar;
        int length = iArr.length;
        this.b = length;
        this.d = new vu5[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.d[i2] = toeVar.c[iArr[i2]];
        }
        Arrays.sort(this.d, new yz(1));
        this.c = new int[this.b];
        while (true) {
            int i3 = this.b;
            if (i >= i3) {
                this.e = new long[i3];
                return;
            } else {
                this.c[i] = toeVar.a(this.d[i]);
                i++;
            }
        }
    }

    @Override // defpackage.f55
    public final toe a() {
        return this.a;
    }

    @Override // defpackage.f55
    public final vu5 d(int i) {
        return this.d[i];
    }

    @Override // defpackage.f55
    public void e() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        zi0 zi0Var = (zi0) obj;
        return this.a == zi0Var.a && Arrays.equals(this.c, zi0Var.c);
    }

    @Override // defpackage.f55
    public final int f(int i) {
        return this.c[i];
    }

    @Override // defpackage.f55
    public int g(long j, List list) {
        return list.size();
    }

    @Override // defpackage.f55
    public void h() {
    }

    public final int hashCode() {
        if (this.f == 0) {
            this.f = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        }
        return this.f;
    }

    @Override // defpackage.f55
    public final int i() {
        return this.c[b()];
    }

    @Override // defpackage.f55
    public final vu5 j() {
        return this.d[b()];
    }

    @Override // defpackage.f55
    public void l(float f) {
    }

    @Override // defpackage.f55
    public final int length() {
        return this.c.length;
    }

    @Override // defpackage.f55
    public final int p(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.f55
    public final int q(vu5 vu5Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == vu5Var) {
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.f55
    public final boolean r(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zS = s(i, jElapsedRealtime);
        int i2 = 0;
        while (i2 < this.b && !zS) {
            zS = (i2 == i || s(i2, jElapsedRealtime)) ? false : true;
            i2++;
        }
        if (!zS) {
            return false;
        }
        long[] jArr = this.e;
        long j2 = jArr[i];
        int i3 = mze.a;
        long j3 = jElapsedRealtime + j;
        if (((j ^ j3) & (jElapsedRealtime ^ j3)) < 0) {
            j3 = Long.MAX_VALUE;
        }
        jArr[i] = Math.max(j2, j3);
        return true;
    }

    @Override // defpackage.f55
    public final boolean s(int i, long j) {
        return this.e[i] > j;
    }
}
