package defpackage;

/* loaded from: classes.dex */
public final class yv4 implements jv6 {
    public final boolean a;

    public yv4(boolean z) {
        this.a = z;
    }

    @Override // defpackage.jv6
    public final ok9 b() {
        return null;
    }

    @Override // defpackage.jv6
    public final boolean isActive() {
        return this.a;
    }

    public final String toString() {
        return me4.l(new StringBuilder("Empty{"), this.a ? "Active" : "New", '}');
    }
}
