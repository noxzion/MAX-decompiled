package defpackage;

/* loaded from: classes.dex */
public final class ia2 {
    public final long a;
    public final yb9 b;

    public ia2(long j, yb9 yb9Var) {
        this.a = j;
        this.b = yb9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ia2)) {
            return false;
        }
        ia2 ia2Var = (ia2) obj;
        return this.a == ia2Var.a && hhd.f(this.b, ia2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TypingCacheKey(chatId=" + this.a + ", notifs=" + this.b + ")";
    }
}
