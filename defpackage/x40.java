package defpackage;

/* loaded from: classes2.dex */
public final class x40 {
    public final Long a;
    public final float b;
    public final o20 c;

    public x40(Long l, float f, o20 o20Var) {
        this.a = l;
        this.b = f;
        this.c = o20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x40)) {
            return false;
        }
        x40 x40Var = (x40) obj;
        return hhd.f(this.a, x40Var.a) && Float.compare(this.b, x40Var.b) == 0 && hhd.f(this.c, x40Var.c);
    }

    public final int hashCode() {
        Long l = this.a;
        return this.c.hashCode() + th2.e((l == null ? 0 : l.hashCode()) * 31, this.b, 31);
    }

    public final String toString() {
        return "AudioMessageState(messageId=" + this.a + ", currentPosition=" + this.b + ", audioButtonState=" + this.c + ")";
    }
}
