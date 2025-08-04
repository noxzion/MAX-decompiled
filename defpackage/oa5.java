package defpackage;

/* loaded from: classes2.dex */
public final class oa5 {
    public final long a;
    public final long b;
    public final long c;
    public final int d;
    public final Long e;
    public final long f;
    public final Long g;
    public final String h;
    public final long i;
    public final long j;
    public final String k;
    public final long l;
    public final long m;

    public oa5(long j, long j2, long j3, int i, Long l, long j4, Long l2, String str, long j5, long j6, String str2, long j7, long j8) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = i;
        this.e = l;
        this.f = j4;
        this.g = l2;
        this.h = str;
        this.i = j5;
        this.j = j6;
        this.k = str2;
        this.l = j7;
        this.m = j8;
    }

    public static oa5 a(oa5 oa5Var) {
        return new oa5(oa5Var.a, oa5Var.b, oa5Var.c, 3, oa5Var.e, oa5Var.f, oa5Var.g, oa5Var.h, oa5Var.i, oa5Var.j, oa5Var.k, oa5Var.l, oa5Var.m);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oa5)) {
            return false;
        }
        oa5 oa5Var = (oa5) obj;
        return this.a == oa5Var.a && this.b == oa5Var.b && this.c == oa5Var.c && this.d == oa5Var.d && hhd.f(this.e, oa5Var.e) && this.f == oa5Var.f && hhd.f(this.g, oa5Var.g) && hhd.f(this.h, oa5Var.h) && this.i == oa5Var.i && this.j == oa5Var.j && hhd.f(this.k, oa5Var.k) && this.l == oa5Var.l && this.m == oa5Var.m;
    }

    public final int hashCode() {
        int iH = us8.h(this.d, sxe.m(sxe.m(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31);
        Long l = this.e;
        int iM = sxe.m((iH + (l == null ? 0 : l.hashCode())) * 31, 31, this.f);
        Long l2 = this.g;
        int iHashCode = (iM + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.h;
        return Long.hashCode(this.m) + sxe.m(me4.d(sxe.m(sxe.m((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.i), 31, this.j), 31, this.k), 31, this.l);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FcmAnalyticsEntryDb(pushId=");
        sb.append(this.a);
        sb.append(", chatId=");
        sb.append(this.b);
        sb.append(", messageId=");
        sb.append(this.c);
        sb.append(", analyticsStatus=");
        int i = this.d;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "SENT" : "NOT_SENT" : "UNDEFINED");
        sb.append(", senderUserId=");
        sb.append(this.e);
        sb.append(", contentLength=");
        sb.append(this.f);
        sb.append(", sentTime=");
        sb.append(this.g);
        sb.append(", eventKey=");
        sb.append(this.h);
        sb.append(", fcmSentTime=");
        sb.append(this.i);
        sb.append(", receivedTime=");
        sb.append(this.j);
        sb.append(", pushType=");
        sb.append(this.k);
        sb.append(", time=");
        sb.append(this.l);
        sb.append(", createdTime=");
        return wn6.k(sb, this.m, ")");
    }
}
