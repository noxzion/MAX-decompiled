package defpackage;

import java.util.Set;

/* loaded from: classes2.dex */
public final class pt8 {
    public final Set a;
    public final Long b;
    public final boolean c;
    public final rt8 d;
    public final tt8 e;

    public pt8(Set set, Long l, boolean z, rt8 rt8Var, tt8 tt8Var) {
        this.a = set;
        this.b = l;
        this.c = z;
        this.d = rt8Var;
        this.e = tt8Var;
    }

    public final jv5 a() {
        rt8 rt8Var = this.d;
        return new jv5(this.a, this.b, this.c, rt8Var != null ? rt8Var.a : null, this.e.h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt8)) {
            return false;
        }
        pt8 pt8Var = (pt8) obj;
        return hhd.f(this.a, pt8Var.a) && hhd.f(this.b, pt8Var.b) && this.c == pt8Var.c && hhd.f(this.d, pt8Var.d) && hhd.f(this.e, pt8Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iF = th2.f((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.c);
        rt8 rt8Var = this.d;
        return this.e.hashCode() + ((iF + (rt8Var != null ? rt8Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ForwardMessagesData(messageIds=" + this.a + ", fwdAttachId=" + this.b + ", isForwardAttach=" + this.c + ", inputData=" + this.d + ", quoteData=" + this.e + ")";
    }
}
