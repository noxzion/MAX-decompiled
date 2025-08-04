package defpackage;

import java.util.Collection;

/* loaded from: classes2.dex */
public final class ri8 implements si8 {
    public final long a;
    public final ch2 b;
    public final Collection c;

    public ri8(long j, ch2 ch2Var, Collection collection) {
        this.a = j;
        this.b = ch2Var;
        this.c = collection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ri8)) {
            return false;
        }
        ri8 ri8Var = (ri8) obj;
        return this.a == ri8Var.a && this.b == ri8Var.b && hhd.f(this.c, ri8Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "Remove(chatId=" + this.a + ", chatMemberType=" + this.b + ", ids=" + this.c + ")";
    }
}
