package defpackage;

/* loaded from: classes2.dex */
public final class acb extends mcb {
    public final CharSequence a;

    public acb(CharSequence charSequence) {
        this.a = charSequence;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof acb) && hhd.f(this.a, ((acb) obj).a);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 32768;
    }

    public final int hashCode() {
        CharSequence charSequence = this.a;
        if (charSequence == null) {
            return 0;
        }
        return charSequence.hashCode();
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 32768;
    }

    public final String toString() {
        return "ChannelLinkItem(link=" + ((Object) this.a) + ")";
    }
}
