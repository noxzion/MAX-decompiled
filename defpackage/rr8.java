package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class rr8 implements Serializable {
    public final wr8 a;
    public final String b;

    public rr8(wr8 wr8Var, String str) {
        this.a = wr8Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr8)) {
            return false;
        }
        rr8 rr8Var = (rr8) obj;
        return this.a == rr8Var.a && hhd.f(this.b, rr8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MessageReaction(reactionType=");
        sb.append(this.a);
        sb.append(", id=");
        return wn6.l(sb, this.b, ")");
    }
}
