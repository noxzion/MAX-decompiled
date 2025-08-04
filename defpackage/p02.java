package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public abstract class p02 implements g36 {
    public final hu3 a;
    public final int b;
    public final int c;

    public p02(hu3 hu3Var, int i, int i2) {
        this.a = hu3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.pj5
    public Object c(rj5 rj5Var, Continuation continuation) {
        Object objF = n1g.f(new n02(rj5Var, this, null), continuation);
        return objF == pu3.a ? objF : jue.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    @Override // defpackage.g36
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.pj5 d(defpackage.hu3 r5, int r6, int r7) {
        /*
            r4 = this;
            hu3 r0 = r4.a
            hu3 r5 = r5.plus(r0)
            r1 = 1
            int r2 = r4.c
            int r3 = r4.b
            if (r7 == r1) goto Le
            goto L25
        Le:
            r7 = -3
            if (r3 != r7) goto L12
            goto L24
        L12:
            if (r6 != r7) goto L16
        L14:
            r6 = r3
            goto L24
        L16:
            r7 = -2
            if (r3 != r7) goto L1a
            goto L24
        L1a:
            if (r6 != r7) goto L1d
            goto L14
        L1d:
            int r6 = r6 + r3
            if (r6 < 0) goto L21
            goto L24
        L21:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L24:
            r7 = r2
        L25:
            boolean r0 = defpackage.hhd.f(r5, r0)
            if (r0 == 0) goto L30
            if (r6 != r3) goto L30
            if (r7 != r2) goto L30
            return r4
        L30:
            p02 r4 = r4.j(r5, r6, r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p02.d(hu3, int, int):pj5");
    }

    public String e() {
        return null;
    }

    public abstract Object h(d5b d5bVar, Continuation continuation);

    public abstract p02 j(hu3 hu3Var, int i, int i2);

    public pj5 k() {
        return null;
    }

    public n1c l(ou3 ou3Var) {
        int i = this.b;
        if (i == -3) {
            i = -2;
        }
        ru3 ru3Var = ru3.c;
        o02 o02Var = new o02(this, null);
        a5b a5bVar = new a5b(xie.x(ou3Var, this.a), xs7.a(i, this.c, 4));
        a5bVar.start(ru3Var, a5bVar, o02Var);
        return a5bVar;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strE = e();
        if (strE != null) {
            arrayList.add(strE);
        }
        bw4 bw4Var = bw4.a;
        hu3 hu3Var = this.a;
        if (hu3Var != bw4Var) {
            arrayList.add("context=" + hu3Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        int i2 = this.c;
        if (i2 != 1) {
            arrayList.add("onBufferOverflow=".concat(rf0.o(i2)));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return me4.l(sb, o23.c0(arrayList, ", ", null, null, null, 62), ']');
    }
}
