package defpackage;

import ru.ok.android.externcalls.sdk.Conversation;

/* loaded from: classes.dex */
public final class k21 {
    public final Conversation a;
    public final ete b;
    public final boolean c;
    public final boolean d;

    public k21(Conversation conversation, ete eteVar, boolean z, boolean z2) {
        this.a = conversation;
        this.b = eteVar;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k21)) {
            return false;
        }
        k21 k21Var = (k21) obj;
        return hhd.f(this.a, k21Var.a) && hhd.f(this.b, k21Var.b) && this.c == k21Var.c && this.d == k21Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + th2.f((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "Result(conversation=" + this.a + ", callTarget=" + this.b + ", isNewCall=" + this.c + ", isIncoming=" + this.d + ")";
    }
}
