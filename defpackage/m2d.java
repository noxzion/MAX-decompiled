package defpackage;

/* loaded from: classes2.dex */
public final class m2d {
    public String a;
    public volatile int b;
    public long c;
    public boolean d;
    public String e;
    public long f;
    public long g;

    public final hi5 a() {
        long j = this.f;
        if (j != 0) {
            long j2 = this.g;
            if (j2 != 0 && j2 > j) {
                this.c = (int) (j2 - j);
            }
        }
        return new hi5(this.a, this.b, this.c, this.d, this.e);
    }
}
