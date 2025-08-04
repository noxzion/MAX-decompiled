package defpackage;

/* loaded from: classes.dex */
public final class vb6 {
    public final zb6 a;
    public final bc6 b;
    public boolean c = true;

    public vb6(zb6 zb6Var, bc6 bc6Var) {
        this.a = zb6Var;
        this.b = bc6Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(" ");
        sb.append(!this.c ? "+>" : "->");
        sb.append(" ");
        sb.append(this.b);
        return sb.toString();
    }
}
