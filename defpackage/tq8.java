package defpackage;

import android.text.Layout;

/* loaded from: classes2.dex */
public final class tq8 {
    public final long a;
    public final long b;
    public final Layout c;
    public final qq8 d;
    public final mq8 e;

    public tq8(long j, long j2, Layout layout, qq8 qq8Var, mq8 mq8Var) {
        this.a = j;
        this.b = j2;
        this.c = layout;
        this.d = qq8Var;
        this.e = mq8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tq8)) {
            return false;
        }
        tq8 tq8Var = (tq8) obj;
        return this.a == tq8Var.a && this.b == tq8Var.b && hhd.f(this.c, tq8Var.c) && hhd.f(this.d, tq8Var.d) && hhd.f(this.e, tq8Var.e);
    }

    public final int hashCode() {
        int iM = sxe.m(Long.hashCode(this.a) * 31, 31, this.b);
        Layout layout = this.c;
        int iHashCode = (iM + (layout == null ? 0 : layout.hashCode())) * 31;
        qq8 qq8Var = this.d;
        int iHashCode2 = (iHashCode + (qq8Var == null ? 0 : qq8Var.hashCode())) * 31;
        mq8 mq8Var = this.e;
        return iHashCode2 + (mq8Var != null ? mq8Var.hashCode() : 0);
    }

    public final String toString() {
        return "MessageLink(messageId=" + this.a + ", messageLinkId=" + this.b + ", senderLayout=" + this.c + ", replyModel=" + this.d + ", forwardModel=" + this.e + ")";
    }
}
