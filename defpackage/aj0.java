package defpackage;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public abstract class aj0 implements g55 {
    public final uoe a;
    public final int b;
    public final int[] c;
    public final xu5[] d;
    public final long[] e;
    public int f;

    public aj0(uoe uoeVar, int[] iArr) {
        int i = 0;
        oyb.k(iArr.length > 0);
        uoeVar.getClass();
        this.a = uoeVar;
        int length = iArr.length;
        this.b = length;
        this.d = new xu5[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.d[i2] = uoeVar.d[iArr[i2]];
        }
        Arrays.sort(this.d, new yz(2));
        this.c = new int[this.b];
        while (true) {
            int i3 = this.b;
            if (i >= i3) {
                this.e = new long[i3];
                return;
            } else {
                this.c[i] = uoeVar.d(this.d[i]);
                i++;
            }
        }
    }

    @Override // defpackage.g55
    public final uoe a() {
        return this.a;
    }

    @Override // defpackage.g55
    public final xu5 d(int i) {
        return this.d[i];
    }

    @Override // defpackage.g55
    public void e() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        aj0 aj0Var = (aj0) obj;
        return this.a.equals(aj0Var.a) && Arrays.equals(this.c, aj0Var.c);
    }

    @Override // defpackage.g55
    public final int f(int i) {
        return this.c[i];
    }

    @Override // defpackage.g55
    public int g(long j, List list) {
        return list.size();
    }

    @Override // defpackage.g55
    public void h() {
    }

    public final int hashCode() {
        if (this.f == 0) {
            this.f = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        }
        return this.f;
    }

    @Override // defpackage.g55
    public final int i() {
        return this.c[b()];
    }

    @Override // defpackage.g55
    public final xu5 j() {
        return this.d[b()];
    }

    @Override // defpackage.g55
    public void l(float f) {
    }

    @Override // defpackage.g55
    public final int length() {
        return this.c.length;
    }

    @Override // defpackage.g55
    public final int p(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.g55
    public final boolean q(int i, long j) {
        return this.e[i] > j;
    }

    @Override // defpackage.g55
    public final int s(xu5 xu5Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == xu5Var) {
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.g55
    public final boolean u(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zQ = q(i, jElapsedRealtime);
        int i2 = 0;
        while (i2 < this.b && !zQ) {
            zQ = (i2 == i || q(i2, jElapsedRealtime)) ? false : true;
            i2++;
        }
        if (!zQ) {
            return false;
        }
        long[] jArr = this.e;
        long j2 = jArr[i];
        int i3 = oze.a;
        long j3 = jElapsedRealtime + j;
        if (((j ^ j3) & (jElapsedRealtime ^ j3)) < 0) {
            j3 = Long.MAX_VALUE;
        }
        jArr[i] = Math.max(j2, j3);
        return true;
    }
}
