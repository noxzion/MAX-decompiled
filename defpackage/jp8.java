package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class jp8 {
    public final int A;
    public final long B;
    public final int C;
    public final int D;
    public final long E;
    public final List F;
    public final yr8 G;
    public final Long H;
    public final Boolean I;
    public final int J;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final String g;
    public final bp8 h;
    public final ls8 i;
    public final long j;
    public final String k;
    public final String l;
    public final jj7 m;
    public final int n;
    public final boolean o;
    public final int p;
    public final long q;
    public final boolean r;
    public final long s;
    public final String t;
    public final String u;
    public final long v;
    public final long w;
    public final long x;
    public final int y;
    public final int z;

    public jp8(long j, long j2, long j3, long j4, long j5, long j6, String str, bp8 bp8Var, ls8 ls8Var, long j7, String str2, String str3, jj7 jj7Var, int i, boolean z, int i2, long j8, boolean z2, long j9, String str4, String str5, long j10, long j11, int i3, long j12, int i4, int i5, int i6, long j13, int i7, int i8, long j14, List list, yr8 yr8Var, Long l, Boolean bool) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = str;
        this.h = bp8Var;
        this.i = ls8Var;
        this.j = j7;
        this.k = str2;
        this.l = str3;
        this.m = jj7Var;
        this.n = i;
        this.o = z;
        this.p = i2;
        this.q = j8;
        this.r = z2;
        this.s = j9;
        this.t = str4;
        this.u = str5;
        this.v = j10;
        this.w = j11;
        this.J = i3;
        this.x = j12;
        this.y = i4;
        this.z = i5;
        this.A = i6;
        this.B = j13;
        this.C = i7;
        this.D = i8;
        this.E = j14;
        this.F = list;
        this.G = yr8Var;
        this.H = l;
        this.I = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jp8)) {
            return false;
        }
        jp8 jp8Var = (jp8) obj;
        return this.a == jp8Var.a && this.b == jp8Var.b && this.c == jp8Var.c && this.d == jp8Var.d && this.e == jp8Var.e && this.f == jp8Var.f && hhd.f(this.g, jp8Var.g) && this.h == jp8Var.h && this.i == jp8Var.i && this.j == jp8Var.j && hhd.f(this.k, jp8Var.k) && hhd.f(this.l, jp8Var.l) && hhd.f(this.m, jp8Var.m) && this.n == jp8Var.n && this.o == jp8Var.o && this.p == jp8Var.p && this.q == jp8Var.q && this.r == jp8Var.r && this.s == jp8Var.s && hhd.f(this.t, jp8Var.t) && hhd.f(this.u, jp8Var.u) && this.v == jp8Var.v && this.w == jp8Var.w && this.J == jp8Var.J && this.x == jp8Var.x && this.y == jp8Var.y && this.z == jp8Var.z && this.A == jp8Var.A && this.B == jp8Var.B && this.C == jp8Var.C && this.D == jp8Var.D && this.E == jp8Var.E && hhd.f(this.F, jp8Var.F) && hhd.f(this.G, jp8Var.G) && hhd.f(this.H, jp8Var.H) && hhd.f(this.I, jp8Var.I);
    }

    public final int hashCode() {
        int iM = sxe.m(sxe.m(sxe.m(sxe.m(sxe.m(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
        String str = this.g;
        int iM2 = sxe.m((this.i.hashCode() + ((this.h.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31, this.j);
        String str2 = this.k;
        int iHashCode = (iM2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.l;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        jj7 jj7Var = this.m;
        int iM3 = sxe.m(th2.f(sxe.m(c3d.d(this.p, th2.f(c3d.d(this.n, (iHashCode2 + (jj7Var == null ? 0 : jj7Var.hashCode())) * 31, 31), 31, this.o), 31), 31, this.q), 31, this.r), 31, this.s);
        String str4 = this.t;
        int iHashCode3 = (iM3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.u;
        int iF = c3d.f(this.F, sxe.m(c3d.d(this.D, c3d.d(this.C, sxe.m(c3d.d(this.A, c3d.d(this.z, c3d.d(this.y, sxe.m(us8.h(this.J, sxe.m(sxe.m((iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.v), 31, this.w), 31), 31, this.x), 31), 31), 31), 31, this.B), 31), 31), 31, this.E), 31);
        yr8 yr8Var = this.G;
        int iHashCode4 = (iF + (yr8Var == null ? 0 : yr8Var.hashCode())) * 31;
        Long l = this.H;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.I;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "MessageEntity(id=" + this.a + ", serverId=" + this.b + ", time=" + this.c + ", updateTime=" + this.d + ", sender=" + this.e + ", cid=" + this.f + ", text=" + this.g + ", deliveryStatus=" + this.h + ", status=" + this.i + ", timeLocal=" + this.j + ", error=" + this.k + ", localizedError=" + this.l + ", attaches=" + this.m + ", mediaType=" + this.n + ", detectShare=" + this.o + ", messagesLinkType=" + this.p + ", messagesLinkId=" + this.q + ", insertedFromMessageLink=" + this.r + ", messagesLinkChatId=" + this.s + ", messageLinkChatName=" + this.t + ", messageLinkChatLink=" + this.u + ", messageLinkOutChatId=" + this.v + ", messageLinkOutMessageId=" + this.w + ", type=" + us8.o(this.J) + ", chatId=" + this.x + ", ttl=" + this.y + ", channelViews=" + this.z + ", channelForwards=" + this.A + ", viewTime=" + this.B + ", zoom=" + this.C + ", options=" + this.D + ", liveUntil=" + this.E + ", elements=" + this.F + ", reactions=" + this.G + ", timeToFire=" + this.H + ", notifySender=" + this.I + ")";
    }
}
