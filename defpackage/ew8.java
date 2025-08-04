package defpackage;

import java.util.Collections;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class ew8 {
    public final tt0 a;
    public final long b;
    public final hcd c;
    public final ContextScope d;
    public final s0c e;

    public ew8(long j, tt0 tt0Var, pae paeVar) {
        this.a = tt0Var;
        this.b = j;
        hcd hcdVarB = icd.b(0, 0, 0, 7);
        this.c = hcdVarB;
        this.d = n1g.a(((n3a) paeVar).c().getImmediate());
        tt0Var.d(this);
        this.e = new s0c(hcdVarB);
    }

    @a1e
    public final void onEvent(yga ygaVar) {
        if (ygaVar.b != this.b) {
            return;
        }
        xs7.E(this.d, null, null, new dw8(this, new kp8(Collections.singleton(Long.valueOf(ygaVar.o)), true), null), 3);
    }

    @a1e
    public final void onEvent(gv6 gv6Var) {
        if (gv6Var.b != this.b) {
            return;
        }
        xs7.E(this.d, null, null, new dw8(this, new kp8(Collections.singleton(Long.valueOf(gv6Var.c)), false), null), 3);
    }

    @a1e
    public final void onEvent(ove oveVar) {
        if (oveVar.b != this.b) {
            return;
        }
        xs7.E(this.d, null, null, new dw8(this, new pp8(Collections.singleton(Long.valueOf(oveVar.c))), null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    @defpackage.a1e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onEvent(defpackage.l89 r7) {
        /*
            r6 = this;
            long r0 = r7.b
            long r2 = r6.b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L9
            return
        L9:
            long r0 = r7.c
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = 0
            if (r2 < 0) goto L1e
            long r4 = r7.o
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 >= 0) goto L1e
            op8 r7 = new op8
            r7.<init>(r0, r4)
            goto L30
        L1e:
            java.util.List r7 = r7.X
            boolean r0 = r7.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L2f
            np8 r0 = new np8
            r0.<init>(r7)
            r7 = r0
            goto L30
        L2f:
            r7 = r3
        L30:
            if (r7 == 0) goto L3d
            dw8 r0 = new dw8
            r0.<init>(r6, r7, r3)
            r7 = 3
            kotlinx.coroutines.internal.ContextScope r6 = r6.d
            defpackage.xs7.E(r6, r3, r3, r0, r7)
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew8.onEvent(l89):void");
    }

    @a1e
    public final void onEvent(to7 to7Var) {
        if (to7Var.X.d(this.b)) {
            xs7.E(this.d, null, null, new dw8(this, mp8.a, null), 3);
        }
    }

    @a1e
    public final void onEvent(mw2 mw2Var) {
        if (mw2Var.b.contains(Long.valueOf(this.b))) {
            xs7.E(this.d, null, null, new dw8(this, new lp8(), null), 3);
        }
    }
}
