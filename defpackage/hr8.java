package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class hr8 {
    public final long a;
    public final String b;
    public final long c;
    public final Long d;
    public final long e;
    public final String f;
    public final long g;
    public final Bitmap h;
    public final long i;
    public final ns8 j;
    public final gb5 k;
    public final wo9 l;
    public final boolean m;
    public final boolean n;
    public final boolean o;

    public hr8(long j, String str, long j2, Long l, long j3, String str2, long j4, Bitmap bitmap, long j5, ns8 ns8Var, gb5 gb5Var, wo9 wo9Var, boolean z, boolean z2, boolean z3) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = l;
        this.e = j3;
        this.f = str2;
        this.g = j4;
        this.h = bitmap;
        this.i = j5;
        this.j = ns8Var;
        this.k = gb5Var;
        this.l = wo9Var;
        this.m = z;
        this.n = z2;
        this.o = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hr8)) {
            return false;
        }
        hr8 hr8Var = (hr8) obj;
        return this.a == hr8Var.a && hhd.f(this.b, hr8Var.b) && this.c == hr8Var.c && hhd.f(this.d, hr8Var.d) && this.e == hr8Var.e && hhd.f(this.f, hr8Var.f) && this.g == hr8Var.g && hhd.f(this.h, hr8Var.h) && this.i == hr8Var.i && hhd.f(this.j, hr8Var.j) && this.k == hr8Var.k && hhd.f(this.l, hr8Var.l) && this.m == hr8Var.m && this.n == hr8Var.n && this.o == hr8Var.o;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iM = sxe.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        Long l = this.d;
        int iM2 = sxe.m(me4.d(sxe.m((iM + (l == null ? 0 : l.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g);
        Bitmap bitmap = this.h;
        int iHashCode2 = (this.k.hashCode() + ((this.j.hashCode() + sxe.m((iM2 + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31, this.i)) * 31)) * 31;
        wo9 wo9Var = this.l;
        return Boolean.hashCode(this.o) + th2.f(th2.f((iHashCode2 + (wo9Var != null ? wo9Var.hashCode() : 0)) * 31, 31, this.m), 31, this.n);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MessageNotification(pushId=");
        sb.append(this.a);
        sb.append(", eventKey=");
        sb.append(this.b);
        sb.append(", chatServerId=");
        sb.append(this.c);
        sb.append(", chatId=");
        sb.append(this.d);
        sb.append(", messageId=");
        sb.append(this.e);
        sb.append("', senderUserId=");
        sb.append(this.g);
        sb.append(", time=");
        sb.append(this.i);
        sb.append(", text=");
        sb.append(this.j);
        sb.append(", fcmNotificationType=");
        sb.append(this.k);
        sb.append(", image=");
        sb.append(this.l);
        sb.append(", fcmSource=");
        sb.append(this.m);
        sb.append(", isScheduledMessage=");
        sb.append(this.n);
        sb.append(", hasAnyError=");
        return hr1.j(sb, this.o, ")");
    }

    public /* synthetic */ hr8(long j, String str, long j2, Long l, long j3, String str2, long j4, Bitmap bitmap, long j5, ns8 ns8Var, gb5 gb5Var, wo9 wo9Var, boolean z, boolean z2, boolean z3, int i) {
        this(j, str, j2, l, j3, str2, j4, bitmap, j5, ns8Var, gb5Var, (i & 2048) != 0 ? null : wo9Var, (i & 4096) != 0 ? false : z, (i & 8192) != 0 ? false : z2, (i & 16384) != 0 ? false : z3);
    }
}
