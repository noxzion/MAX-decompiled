package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class nz4 extends wza {
    public final xyc l;
    public final r7e m;

    public nz4(int i) {
        super("one.me.webapp.domain.jsbridge.SuccessResponse.Status", null, i);
        this.l = xyc.g;
        this.m = new r7e(new mz4(i, this));
    }

    @Override // defpackage.wza, defpackage.syc
    public final d8 e() {
        return this.l;
    }

    @Override // defpackage.wza
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof syc)) {
            return false;
        }
        syc sycVar = (syc) obj;
        if (sycVar.e() != xyc.g) {
            return false;
        }
        return hhd.f(this.a, sycVar.a()) && hhd.f(ete.i(this), ete.i(sycVar));
    }

    @Override // defpackage.wza
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        Iterator it = new ds(4, this).iterator();
        int iHashCode2 = 1;
        while (it.hasNext()) {
            int i = iHashCode2 * 31;
            String str = (String) it.next();
            iHashCode2 = i + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // defpackage.wza, defpackage.syc
    public final syc i(int i) {
        return ((syc[]) this.m.getValue())[i];
    }

    @Override // defpackage.wza
    public final String toString() {
        return o23.c0(new ds(4, this), ", ", me4.l(new StringBuilder(), this.a, '('), ")", null, 56);
    }
}
