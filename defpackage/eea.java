package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public final class eea {
    public final String a;
    public final CharSequence b;
    public final long c;
    public final Drawable d = null;

    public eea(long j, CharSequence charSequence, String str) {
        this.a = str;
        this.b = charSequence;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eea)) {
            return false;
        }
        eea eeaVar = (eea) obj;
        return hhd.f(this.a, eeaVar.a) && hhd.f(this.b, eeaVar.b) && this.c == eeaVar.c && hhd.f(this.d, eeaVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iM = sxe.m(me4.f(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.c);
        Drawable drawable = this.d;
        return iM + (drawable != null ? drawable.hashCode() : 0);
    }

    public final String toString() {
        return "AvatarParams(url=" + this.a + ", abbreviationName=" + ((Object) this.b) + ", id=" + this.c + ", placeholder=" + this.d + ")";
    }
}
