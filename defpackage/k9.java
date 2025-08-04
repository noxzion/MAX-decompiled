package defpackage;

/* loaded from: classes2.dex */
public final class k9 {
    public final int a;
    public final int b;
    public final int c;

    public k9(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k9)) {
            return false;
        }
        k9 k9Var = (k9) obj;
        return this.a == k9Var.a && this.b == k9Var.b && this.c == k9Var.c;
    }

    public final int hashCode() {
        return hr1.t(this.c) + c3d.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AddAdminsTabState(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", type=");
        int i = this.c;
        sb.append(i != 1 ? i != 2 ? "null" : "CONTACTS" : "CHAT_MEMBERS");
        sb.append(")");
        return sb.toString();
    }
}
