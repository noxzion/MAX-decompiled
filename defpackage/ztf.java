package defpackage;

import androidx.work.WorkRequest;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class ztf {
    public static final String u = a24.e0("WorkSpec");
    public static final sr1 v = new sr1(17);
    public final String a;
    public ctf b;
    public final String c;
    public String d;
    public zy3 e;
    public final zy3 f;
    public long g;
    public long h;
    public long i;
    public if3 j;
    public int k;
    public he0 l;
    public long m;
    public long n;
    public long o;
    public long p;
    public boolean q;
    public vga r;
    public final int s;
    public final int t;

    public ztf(String str, ctf ctfVar, String str2, String str3, zy3 zy3Var, zy3 zy3Var2, long j, long j2, long j3, if3 if3Var, int i, he0 he0Var, long j4, long j5, long j6, long j7, boolean z, vga vgaVar, int i2, int i3) {
        this.a = str;
        this.b = ctfVar;
        this.c = str2;
        this.d = str3;
        this.e = zy3Var;
        this.f = zy3Var2;
        this.g = j;
        this.h = j2;
        this.i = j3;
        this.j = if3Var;
        this.k = i;
        this.l = he0Var;
        this.m = j4;
        this.n = j5;
        this.o = j6;
        this.p = j7;
        this.q = z;
        this.r = vgaVar;
        this.s = i2;
        this.t = i3;
    }

    public static ztf b(ztf ztfVar, String str, ctf ctfVar, String str2, zy3 zy3Var, int i, long j, int i2, int i3) {
        String str3 = (i3 & 1) != 0 ? ztfVar.a : str;
        ctf ctfVar2 = (i3 & 2) != 0 ? ztfVar.b : ctfVar;
        String str4 = (i3 & 4) != 0 ? ztfVar.c : str2;
        String str5 = ztfVar.d;
        zy3 zy3Var2 = (i3 & 16) != 0 ? ztfVar.e : zy3Var;
        zy3 zy3Var3 = ztfVar.f;
        long j2 = ztfVar.g;
        long j3 = ztfVar.h;
        long j4 = ztfVar.i;
        if3 if3Var = ztfVar.j;
        int i4 = (i3 & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 ? ztfVar.k : i;
        he0 he0Var = ztfVar.l;
        long j5 = ztfVar.m;
        long j6 = (i3 & 8192) != 0 ? ztfVar.n : j;
        long j7 = ztfVar.o;
        long j8 = ztfVar.p;
        boolean z = ztfVar.q;
        vga vgaVar = ztfVar.r;
        int i5 = ztfVar.s;
        int i6 = (i3 & 524288) != 0 ? ztfVar.t : i2;
        ztfVar.getClass();
        return new ztf(str3, ctfVar2, str4, str5, zy3Var2, zy3Var3, j2, j3, j4, if3Var, i4, he0Var, j5, j6, j7, j8, z, vgaVar, i5, i6);
    }

    public final long a() {
        int i;
        if (this.b == ctf.a && (i = this.k) > 0) {
            long jScalb = this.l == he0.b ? this.m * i : (long) Math.scalb(this.m, i - 1);
            long j = this.n;
            if (jScalb > WorkRequest.MAX_BACKOFF_MILLIS) {
                jScalb = 18000000;
            }
            return jScalb + j;
        }
        if (!d()) {
            long jCurrentTimeMillis = this.n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.g;
        }
        int i2 = this.s;
        long j2 = this.n;
        if (i2 == 0) {
            j2 += this.g;
        }
        long j3 = this.i;
        long j4 = this.h;
        if (j3 != j4) {
            j = i2 == 0 ? (-1) * j3 : 0L;
            j2 += j4;
        } else if (i2 != 0) {
            j = j4;
        }
        return j + j2;
    }

    public final boolean c() {
        return !if3.i.equals(this.j);
    }

    public final boolean d() {
        return this.h != 0;
    }

    public final void e(long j) {
        String str = u;
        if (j > WorkRequest.MAX_BACKOFF_MILLIS) {
            a24.B().k0(str, "Backoff delay duration exceeds maximum value");
        }
        if (j < WorkRequest.MIN_BACKOFF_MILLIS) {
            a24.B().k0(str, "Backoff delay duration less than minimum value");
        }
        this.m = gwf.k(j, WorkRequest.MIN_BACKOFF_MILLIS, WorkRequest.MAX_BACKOFF_MILLIS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ztf)) {
            return false;
        }
        ztf ztfVar = (ztf) obj;
        return hhd.f(this.a, ztfVar.a) && this.b == ztfVar.b && hhd.f(this.c, ztfVar.c) && hhd.f(this.d, ztfVar.d) && hhd.f(this.e, ztfVar.e) && hhd.f(this.f, ztfVar.f) && this.g == ztfVar.g && this.h == ztfVar.h && this.i == ztfVar.i && hhd.f(this.j, ztfVar.j) && this.k == ztfVar.k && this.l == ztfVar.l && this.m == ztfVar.m && this.n == ztfVar.n && this.o == ztfVar.o && this.p == ztfVar.p && this.q == ztfVar.q && this.r == ztfVar.r && this.s == ztfVar.s && this.t == ztfVar.t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iD = me4.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        String str = this.d;
        int iM = sxe.m(sxe.m(sxe.m(sxe.m((this.l.hashCode() + c3d.d(this.k, (this.j.hashCode() + sxe.m(sxe.m(sxe.m((this.f.hashCode() + ((this.e.hashCode() + ((iD + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31, this.g), 31, this.h), 31, this.i)) * 31, 31)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p);
        boolean z = this.q;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return Integer.hashCode(this.t) + c3d.d(this.s, (this.r.hashCode() + ((iM + i) * 31)) * 31, 31);
    }

    public final String toString() {
        return me4.l(new StringBuilder("{WorkSpec: "), this.a, '}');
    }

    public /* synthetic */ ztf(String str, ctf ctfVar, String str2, String str3, zy3 zy3Var, zy3 zy3Var2, long j, long j2, long j3, if3 if3Var, int i, he0 he0Var, long j4, long j5, long j6, long j7, boolean z, vga vgaVar, int i2, int i3, int i4) {
        this(str, (i3 & 2) != 0 ? ctf.a : ctfVar, str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? zy3.b : zy3Var, (i3 & 32) != 0 ? zy3.b : zy3Var2, (i3 & 64) != 0 ? 0L : j, (i3 & 128) != 0 ? 0L : j2, (i3 & 256) != 0 ? 0L : j3, (i3 & 512) != 0 ? if3.i : if3Var, (i3 & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 ? 0 : i, (i3 & 2048) != 0 ? he0.a : he0Var, (i3 & 4096) != 0 ? WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS : j4, (i3 & 8192) != 0 ? 0L : j5, (i3 & 16384) != 0 ? 0L : j6, (32768 & i3) != 0 ? -1L : j7, (65536 & i3) != 0 ? false : z, (131072 & i3) != 0 ? vga.a : vgaVar, (i3 & 262144) != 0 ? 0 : i2, 0);
    }
}
