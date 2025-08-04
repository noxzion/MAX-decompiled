package defpackage;

/* loaded from: classes2.dex */
public final class nn7 {
    public static final ThreadLocal h = new ThreadLocal();
    public final tn7 a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final Throwable f;
    public final t97 g;

    public nn7(tn7 tn7Var, String str, String str2, String str3, Throwable th) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = tn7Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = jCurrentTimeMillis;
        this.f = th;
        final int i = 0;
        ez3.O(2, new s16(this) { // from class: jn7
            public final /* synthetic */ nn7 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                nn7 nn7Var = this.b;
                switch (i) {
                    case 0:
                        ThreadLocal threadLocal = nn7.h;
                        return hhd.i(nn7Var.d, nn7Var.b);
                    default:
                        ThreadLocal threadLocal2 = nn7.h;
                        return hhd.j(nn7Var.d, nn7Var.b);
                }
            }
        });
        final int i2 = 1;
        this.g = ez3.O(2, new s16(this) { // from class: jn7
            public final /* synthetic */ nn7 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                nn7 nn7Var = this.b;
                switch (i2) {
                    case 0:
                        ThreadLocal threadLocal = nn7.h;
                        return hhd.i(nn7Var.d, nn7Var.b);
                    default:
                        ThreadLocal threadLocal2 = nn7.h;
                        return hhd.j(nn7Var.d, nn7Var.b);
                }
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nn7)) {
            return false;
        }
        nn7 nn7Var = (nn7) obj;
        return this.a == nn7Var.a && hhd.f(this.b, nn7Var.b) && hhd.f(this.c, nn7Var.c) && hhd.f(this.d, nn7Var.d) && this.e == nn7Var.e && hhd.f(this.f, nn7Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iM = sxe.m(me4.d((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.d), 31, this.e);
        Throwable th = this.f;
        return iM + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "LogEntry(level=" + this.a + ", tag=" + this.b + ", message=" + this.c + ", threadName=" + this.d + ", time=" + this.e + ", throwable=" + this.f + ")";
    }
}
