package defpackage;

/* loaded from: classes2.dex */
public final class kcb extends mcb {
    public final int a;

    public kcb(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kcb) {
            return this.a == ((kcb) obj).a && kjd.p(-2147483520, -2147483520);
        }
        return false;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 128;
    }

    public final int hashCode() {
        return Integer.hashCode(-2147483520) + (Integer.hashCode(this.a) * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return -2147483520;
    }

    public final String toString() {
        return "ParticipantsCount(count=" + this.a + ", itemViewType=" + kjd.P(-2147483520) + ")";
    }
}
