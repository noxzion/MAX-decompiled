package defpackage;

import java.util.Set;

/* loaded from: classes2.dex */
public final class jv5 {
    public final Set a;
    public final Long b;
    public final boolean c;
    public final CharSequence d;
    public final boolean e;

    public jv5(Set set, Long l, boolean z, CharSequence charSequence, boolean z2) {
        this.a = set;
        this.b = l;
        this.c = z;
        this.d = charSequence;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jv5)) {
            return false;
        }
        jv5 jv5Var = (jv5) obj;
        return hhd.f(this.a, jv5Var.a) && hhd.f(this.b, jv5Var.b) && this.c == jv5Var.c && hhd.f(this.d, jv5Var.d) && this.e == jv5Var.e;
    }

    public final int hashCode() {
        Set set = this.a;
        int iHashCode = (set == null ? 0 : set.hashCode()) * 31;
        Long l = this.b;
        int iF = th2.f((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.c);
        CharSequence charSequence = this.d;
        return Boolean.hashCode(this.e) + ((iF + (charSequence != null ? charSequence.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ForwardMessagesSendData(messageIds=");
        sb.append(this.a);
        sb.append(", attachId=");
        sb.append(this.b);
        sb.append(", isForwardAttach=");
        sb.append(this.c);
        sb.append(", text=");
        sb.append((Object) this.d);
        sb.append(", shouldHideAuthor=");
        return hr1.j(sb, this.e, ")");
    }
}
