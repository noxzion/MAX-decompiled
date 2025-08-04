package defpackage;

/* loaded from: classes2.dex */
public final class fcb extends gcb {
    public final j6b a;
    public final int b;

    public fcb(j6b j6bVar, int i) {
        this.a = j6bVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fcb)) {
            return false;
        }
        fcb fcbVar = (fcb) obj;
        return hhd.f(this.a, fcbVar.a) && kjd.p(this.b, fcbVar.b);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + us8.h(1, this.a.hashCode() * 31, 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.b;
    }

    public final String toString() {
        String strP = kjd.P(this.b);
        StringBuilder sb = new StringBuilder("Result(cellModel=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append("CHAT");
        sb.append(", itemViewType=");
        return wn6.l(sb, strP, ")");
    }
}
