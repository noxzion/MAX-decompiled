package defpackage;

/* loaded from: classes.dex */
public final class r58 {
    public long a;
    public long b = Long.MIN_VALUE;
    public boolean c;
    public boolean d;
    public boolean e;

    public t58 a() {
        return new t58(this);
    }

    public u58 b() {
        return new u58(this);
    }

    public v58 c() {
        return new v58(this);
    }

    public void d(long j) {
        oyb.d(j == Long.MIN_VALUE || j >= 0);
        this.b = j;
    }

    public void e(long j) {
        f(oze.S(j));
    }

    public void f(long j) {
        oyb.d(j >= 0);
        this.a = j;
    }

    public void g(boolean z) {
        this.e = z;
    }
}
