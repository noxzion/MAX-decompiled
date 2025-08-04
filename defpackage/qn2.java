package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class qn2 extends lbe {
    public final Long X;
    public final List c;
    public final boolean o;

    public qn2(Long l, List list, boolean z) {
        this.c = list;
        this.o = z;
        this.X = l;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.qn2 c(defpackage.ws8 r14) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn2.c(ws8):qn2");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qn2)) {
            return false;
        }
        qn2 qn2Var = (qn2) obj;
        return hhd.f(this.c, qn2Var.c) && this.o == qn2Var.o && hhd.f(this.X, qn2Var.X);
    }

    public final int hashCode() {
        int iF = th2.f(this.c.hashCode() * 31, 31, this.o);
        Long l = this.X;
        return iF + (l == null ? 0 : l.hashCode());
    }

    @Override // defpackage.eae
    public final String toString() {
        return "Response(commonChats=" + this.c + ", hasMore=" + this.o + ", marker=" + this.X + ")";
    }
}
