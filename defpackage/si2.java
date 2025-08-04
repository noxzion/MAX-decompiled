package defpackage;

import android.graphics.Bitmap;
import java.util.List;

/* loaded from: classes2.dex */
public final class si2 {
    public final long a;
    public final String b;
    public final long c;
    public final String d;
    public final ti2 e;
    public final List f;
    public final List g;
    public final Bitmap h;
    public final int i;
    public final boolean j;
    public final boolean k;
    public final long l;
    public final long m;
    public final String n;
    public final long o;

    public si2(long j, String str, long j2, String str2, ti2 ti2Var, List list, List list2, Bitmap bitmap, int i, boolean z, boolean z2, long j3, long j4, String str3, long j5) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = str2;
        this.e = ti2Var;
        this.f = list;
        this.g = list2;
        this.h = bitmap;
        this.i = i;
        this.j = z;
        this.k = z2;
        this.l = j3;
        this.m = j4;
        this.n = str3;
        this.o = j5;
    }

    public static si2 a(si2 si2Var, List list, List list2, boolean z, int i) {
        long j = si2Var.a;
        String str = si2Var.b;
        long j2 = si2Var.c;
        String str2 = si2Var.d;
        ti2 ti2Var = si2Var.e;
        List list3 = (i & 32) != 0 ? si2Var.f : list;
        List list4 = (i & 64) != 0 ? si2Var.g : list2;
        Bitmap bitmap = si2Var.h;
        int i2 = (i & 256) != 0 ? si2Var.i : 0;
        boolean z2 = (i & 512) != 0 ? si2Var.j : z;
        boolean z3 = si2Var.k;
        long j3 = si2Var.l;
        long j4 = si2Var.m;
        String str3 = si2Var.n;
        long j5 = si2Var.o;
        si2Var.getClass();
        return new si2(j, str, j2, str2, ti2Var, list3, list4, bitmap, i2, z2, z3, j3, j4, str3, j5);
    }

    public final boolean b() {
        hr8 hr8Var = (hr8) o23.f0(this.f);
        return hr8Var != null && hr8Var.n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof si2)) {
            return false;
        }
        si2 si2Var = (si2) obj;
        return this.a == si2Var.a && hhd.f(this.b, si2Var.b) && this.c == si2Var.c && hhd.f(this.d, si2Var.d) && this.e == si2Var.e && hhd.f(this.f, si2Var.f) && hhd.f(this.g, si2Var.g) && hhd.f(this.h, si2Var.h) && this.i == si2Var.i && this.j == si2Var.j && this.k == si2Var.k && this.l == si2Var.l && this.m == si2Var.m && hhd.f(this.n, si2Var.n) && this.o == si2Var.o;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iF = c3d.f(this.g, c3d.f(this.f, (this.e.hashCode() + me4.d(sxe.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c), 31, this.d)) * 31, 31), 31);
        Bitmap bitmap = this.h;
        int iM = sxe.m(sxe.m(th2.f(th2.f(c3d.d(this.i, (iF + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31), 31, this.j), 31, this.k), 31, this.l), 31, this.m);
        String str2 = this.n;
        return Long.hashCode(this.o) + ((iM + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ChatNotification(pushId=" + this.a + ", eventKey=" + this.b + ", chatServerId=" + this.c + "', chatNotificationType=" + this.e + ", displayMessages=" + o23.c0(this.f, ",", "[", "]", new hd1(17), 24) + ", droppedMessages=" + this.g.size() + ", totalUnreadMessagesCount=" + this.i + ", needNotify=" + this.j + ", showNotificationText=" + this.k + ", lastMessageId=" + this.l + ", lastMessageDate=" + this.m + ", pushType=" + this.n + ", createdTime=" + this.o + ", isScheduled=" + b() + ")";
    }
}
