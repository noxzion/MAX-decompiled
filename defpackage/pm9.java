package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class pm9 extends lbe {
    public final int X;
    public final List Y;
    public final long c;
    public final long o;

    public pm9(long j, long j2, int i, List list) {
        this.c = j;
        this.o = j2;
        this.X = i;
        this.Y = list;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.pm9 c(defpackage.ws8 r20) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm9.c(ws8):pm9");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pm9)) {
            return false;
        }
        pm9 pm9Var = (pm9) obj;
        return this.c == pm9Var.c && this.o == pm9Var.o && this.X == pm9Var.X && hhd.f(this.Y, pm9Var.Y);
    }

    public final int hashCode() {
        return this.Y.hashCode() + c3d.d(this.X, sxe.m(Long.hashCode(this.c) * 31, 31, this.o), 31);
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{chatId=" + this.c + ", messageId=" + this.o + ", totalCount=" + this.X + ", counters count=" + this.Y.size() + " }";
    }
}
