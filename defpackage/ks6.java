package defpackage;

/* loaded from: classes2.dex */
public final class ks6 extends n1 implements ot6, uze {
    public static final ks6 b = new ks6(true);
    public static final ks6 c = new ks6(false);
    public final boolean a;

    public ks6(boolean z) {
        this.a = z;
    }

    @Override // defpackage.uze
    public final String a() {
        return Boolean.toString(this.a);
    }

    @Override // defpackage.uze
    public final int e() {
        return 2;
    }

    @Override // defpackage.uze
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uze)) {
            return false;
        }
        uze uzeVar = (uze) obj;
        int iE = ((n1) uzeVar).e();
        if (iE == 0) {
            throw null;
        }
        if (iE == 2) {
            return this.a == uzeVar.q().a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a ? 1231 : 1237;
    }

    @Override // defpackage.n1, defpackage.uze
    public final ks6 q() {
        return this;
    }

    @Override // defpackage.n1
    /* renamed from: t */
    public final ks6 q() {
        return this;
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }
}
