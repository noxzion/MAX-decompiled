package defpackage;

/* loaded from: classes2.dex */
public final class wt8 implements au8 {
    public final jv5 a;

    public wt8(jv5 jv5Var) {
        this.a = jv5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wt8) && hhd.f(this.a, ((wt8) obj).a);
    }

    public final int hashCode() {
        jv5 jv5Var = this.a;
        if (jv5Var == null) {
            return 0;
        }
        return jv5Var.hashCode();
    }

    public final String toString() {
        return "OnMessageSend(forwardMessagesSendData=" + this.a + ")";
    }
}
