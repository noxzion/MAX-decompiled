package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class or8 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final String h;
    public final List i;
    public final yr8 j;
    public final int k;
    public final long l;
    public final boolean m;
    public final long n;
    public final String o;
    public final String p;
    public final ls8 q;
    public final int r;
    public final int s;
    public final long t;
    public final int u;
    public final int v;
    public final long w;
    public final Long x;
    public final Boolean y;

    public or8(long j, long j2, long j3, long j4, long j5, long j6, long j7, String str, List list, yr8 yr8Var, int i, long j8, boolean z, long j9, String str2, String str3, ls8 ls8Var, int i2, int i3, long j10, int i4, int i5, long j11, Long l, Boolean bool) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = str;
        this.i = list;
        this.j = yr8Var;
        this.k = i;
        this.l = j8;
        this.m = z;
        this.n = j9;
        this.o = str2;
        this.p = str3;
        this.q = ls8Var;
        this.r = i2;
        this.s = i3;
        this.t = j10;
        this.u = i4;
        this.v = i5;
        this.w = j11;
        this.x = l;
        this.y = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof or8)) {
            return false;
        }
        or8 or8Var = (or8) obj;
        return this.a == or8Var.a && this.b == or8Var.b && this.c == or8Var.c && this.d == or8Var.d && this.e == or8Var.e && this.f == or8Var.f && this.g == or8Var.g && hhd.f(this.h, or8Var.h) && hhd.f(this.i, or8Var.i) && hhd.f(this.j, or8Var.j) && this.k == or8Var.k && this.l == or8Var.l && this.m == or8Var.m && this.n == or8Var.n && hhd.f(this.o, or8Var.o) && hhd.f(this.p, or8Var.p) && this.q == or8Var.q && this.r == or8Var.r && this.s == or8Var.s && this.t == or8Var.t && this.u == or8Var.u && this.v == or8Var.v && this.w == or8Var.w && hhd.f(this.x, or8Var.x) && hhd.f(this.y, or8Var.y);
    }

    public final int hashCode() {
        int iM = sxe.m(sxe.m(sxe.m(sxe.m(sxe.m(sxe.m(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
        String str = this.h;
        int iF = c3d.f(this.i, (iM + (str == null ? 0 : str.hashCode())) * 31, 31);
        yr8 yr8Var = this.j;
        int iM2 = sxe.m(th2.f(sxe.m(c3d.d(this.k, (iF + (yr8Var == null ? 0 : yr8Var.hashCode())) * 31, 31), 31, this.l), 31, this.m), 31, this.n);
        String str2 = this.o;
        int iHashCode = (iM2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.p;
        int iM3 = sxe.m(c3d.d(this.v, c3d.d(this.u, sxe.m(c3d.d(this.s, us8.h(this.r, (this.q.hashCode() + ((iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31, 31), 31), 31, this.t), 31), 31), 31, this.w);
        Long l = this.x;
        int iHashCode2 = (iM3 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.y;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "MessagePartEntity(id=" + this.a + ", serverId=" + this.b + ", time=" + this.c + ", chatId=" + this.d + ", updateTime=" + this.e + ", sender=" + this.f + ", cid=" + this.g + ", text=" + this.h + ", elements=" + this.i + ", reactions=" + this.j + ", messagesLinkType=" + this.k + ", messagesLinkId=" + this.l + ", insertedFromMessageLink=" + this.m + ", messagesLinkChatId=" + this.n + ", messageLinkChatName=" + this.o + ", messageLinkChatLink=" + this.p + ", status=" + this.q + ", type=" + us8.o(this.r) + ", ttl=" + this.s + ", viewTime=" + this.t + ", zoom=" + this.u + ", options=" + this.v + ", liveUntil=" + this.w + ", timeToFire=" + this.x + ", notifySender=" + this.y + ")";
    }
}
