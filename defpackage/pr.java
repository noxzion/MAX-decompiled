package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class pr implements syc {
    public final syc a;
    public final int b = 1;

    public pr(syc sycVar) {
        this.a = sycVar;
    }

    @Override // defpackage.syc
    public final String a() {
        return "kotlin.collections.ArrayList";
    }

    @Override // defpackage.syc
    public final boolean c() {
        return false;
    }

    @Override // defpackage.syc
    public final int d(String str) {
        Integer numG = o0e.G(str);
        if (numG != null) {
            return numG.intValue();
        }
        throw new IllegalArgumentException(str.concat(" is not a valid list index"));
    }

    @Override // defpackage.syc
    public final d8 e() {
        return t0e.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pr)) {
            return false;
        }
        pr prVar = (pr) obj;
        return hhd.f(this.a, prVar.a) && hhd.f(a(), prVar.a());
    }

    @Override // defpackage.syc
    public final int f() {
        return this.b;
    }

    @Override // defpackage.syc
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // defpackage.syc
    public final List getAnnotations() {
        return hw4.a;
    }

    @Override // defpackage.syc
    public final List h(int i) {
        if (i >= 0) {
            return hw4.a;
        }
        StringBuilder sbM = me4.m(i, "Illegal index ", ", ");
        sbM.append(a());
        sbM.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM.toString().toString());
    }

    public final int hashCode() {
        return a().hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.syc
    public final syc i(int i) {
        if (i >= 0) {
            return this.a;
        }
        StringBuilder sbM = me4.m(i, "Illegal index ", ", ");
        sbM.append(a());
        sbM.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM.toString().toString());
    }

    @Override // defpackage.syc
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.syc
    public final boolean j(int i) {
        if (i >= 0) {
            return false;
        }
        StringBuilder sbM = me4.m(i, "Illegal index ", ", ");
        sbM.append(a());
        sbM.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM.toString().toString());
    }

    public final String toString() {
        return a() + '(' + this.a + ')';
    }
}
