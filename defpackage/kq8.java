package defpackage;

import android.text.Layout;

/* loaded from: classes2.dex */
public final class kq8 implements mq8 {
    public final long a;
    public final String b;
    public final Layout c;
    public final Layout d;

    public kq8(long j, String str, Layout layout, Layout layout2) {
        this.a = j;
        this.b = str;
        this.c = layout;
        this.d = layout2;
    }

    @Override // defpackage.mq8
    public final Layout a() {
        return this.c;
    }

    @Override // defpackage.mq8
    public final Layout b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kq8)) {
            return false;
        }
        kq8 kq8Var = (kq8) obj;
        return this.a == kq8Var.a && hhd.f(this.b, kq8Var.b) && hhd.f(this.c, kq8Var.c) && hhd.f(this.d, kq8Var.d);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        return this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "Channel(chatId=" + this.a + ", channelLink=" + this.b + ", bodyLayout=" + this.c + ", forwardedTitleLayout=" + this.d + ")";
    }
}
