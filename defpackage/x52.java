package defpackage;

/* loaded from: classes2.dex */
public final class x52 {
    public final long a;
    public final int b;
    public final long c;
    public final String d;

    public x52(w52 w52Var) {
        this.a = w52Var.b;
        this.b = w52Var.a;
        this.c = w52Var.c;
        this.d = (String) w52Var.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdminParticipant{id=");
        sb.append(this.a);
        sb.append(", permissions=");
        sb.append(this.b);
        sb.append(", inviterId=");
        sb.append(this.c);
        sb.append(", alias='");
        return wn6.l(sb, this.d, "'}");
    }
}
