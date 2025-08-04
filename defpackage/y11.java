package defpackage;

/* loaded from: classes.dex */
public final class y11 {
    public final Long a;
    public final CharSequence b;
    public final mc0 c;
    public final oc0 d;

    public /* synthetic */ y11(Long l, CharSequence charSequence, mc0 mc0Var, int i) {
        this((i & 1) != 0 ? null : l, charSequence, mc0Var, (oc0) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y11)) {
            return false;
        }
        y11 y11Var = (y11) obj;
        return hhd.f(this.a, y11Var.a) && hhd.f(this.b, y11Var.b) && hhd.f(this.c, y11Var.c) && hhd.f(this.d, y11Var.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        CharSequence charSequence = this.b;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        mc0 mc0Var = this.c;
        int iHashCode3 = (iHashCode2 + (mc0Var == null ? 0 : mc0Var.hashCode())) * 31;
        oc0 oc0Var = this.d;
        return iHashCode3 + (oc0Var != null ? oc0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CallChatState(chatId=" + this.a + ", name=" + ((Object) this.b) + ", avatar=" + this.c + ", overlay=" + this.d + ")";
    }

    public y11(Long l, CharSequence charSequence, mc0 mc0Var, oc0 oc0Var) {
        this.a = l;
        this.b = charSequence;
        this.c = mc0Var;
        this.d = oc0Var;
    }
}
