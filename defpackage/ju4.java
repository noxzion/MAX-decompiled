package defpackage;

/* loaded from: classes2.dex */
public final class ju4 {
    public final String a;
    public final iu4 b;
    public final iu4 c;

    public ju4(String str, iu4 iu4Var, iu4 iu4Var2) {
        this.a = str;
        this.b = iu4Var;
        this.c = iu4Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ju4)) {
            return false;
        }
        ju4 ju4Var = (ju4) obj;
        return hhd.f(this.a, ju4Var.a) && hhd.f(this.b, ju4Var.b) && hhd.f(this.c, ju4Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        iu4 iu4Var = this.b;
        int iHashCode2 = (iHashCode + (iu4Var == null ? 0 : iu4Var.hashCode())) * 31;
        iu4 iu4Var2 = this.c;
        return iHashCode2 + (iu4Var2 != null ? iu4Var2.hashCode() : 0);
    }

    public final String toString() {
        return "EmojiLottie(emoji=" + this.a + ", emojiAnimation=" + this.b + ", reactionAnimation=" + this.c + ")";
    }
}
