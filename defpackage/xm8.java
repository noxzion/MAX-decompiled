package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public class xm8 implements rg6 {
    public static final /* synthetic */ int x0 = 0;
    public final o1b X;
    public final ir8 Y;
    public final os8 Z;
    public final vo8 a;
    public final tf3 b;
    public final sq8 c;
    public final xm8 o;
    public final ho2 w0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xm8(vo8 vo8Var, tf3 tf3Var, sq8 sq8Var, xm8 xm8Var, o1b o1bVar, ir8 ir8Var, os8 os8Var, ho2 ho2Var) {
        this(vo8Var, tf3Var, sq8Var, xm8Var, o1bVar, ir8Var, os8Var, ho2Var, 0);
        Collections.emptySet();
    }

    public final xm8 a() {
        sq8 sq8Var = this.c;
        if (sq8Var == null || sq8Var.a != 2) {
            return null;
        }
        return sq8Var.c;
    }

    public final CharSequence b(i22 i22Var) {
        o1b o1bVar = this.X;
        o1bVar.f = i22Var;
        w6a w6aVar = o1bVar.a;
        o1bVar.i(i22Var, w6aVar.f(), w6aVar.e());
        o1bVar.g(i22Var);
        return o1bVar.g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        if (r1 != ((defpackage.j2b) ((defpackage.g2b) r0.a.get())).a.s()) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String c(defpackage.i22 r6) {
        /*
            r5 = this;
            os8 r0 = r5.Z
            r0.getClass()
            boolean r1 = r6.G()
            vo8 r2 = r5.a
            if (r1 == 0) goto L13
            int r1 = r2.Z0
            r3 = 4
            if (r1 != r3) goto L13
            goto L3a
        L13:
            boolean r1 = r6.N()
            if (r1 == 0) goto L3f
            long r1 = r2.Y
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L3a
            k77[] r3 = defpackage.os8.b
            r4 = 0
            r3 = r3[r4]
            nj4 r0 = r0.a
            java.lang.Object r0 = r0.get()
            g2b r0 = (defpackage.g2b) r0
            j2b r0 = (defpackage.j2b) r0
            i03 r0 = r0.a
            long r3 = r0.s()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L3f
        L3a:
            java.lang.String r5 = r6.p()
            goto L47
        L3f:
            tf3 r5 = r5.b
            java.lang.String r5 = r5.d()
            if (r5 == 0) goto L48
        L47:
            return r5
        L48:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Required value was null."
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xm8.c(i22):java.lang.String");
    }

    public final boolean d() {
        return !this.b.Y;
    }

    @Override // defpackage.rg6
    /* renamed from: getId */
    public final long getA() {
        return this.a.b;
    }

    @Override // defpackage.rg6
    /* renamed from: k */
    public final long getC() {
        vo8 vo8Var = this.a;
        nd4 nd4Var = vo8Var.X0;
        return nd4Var != null ? nd4Var.a : vo8Var.o;
    }

    public final String toString() {
        return "Message{data=" + this.a + '}';
    }

    public xm8(vo8 vo8Var, tf3 tf3Var, sq8 sq8Var, xm8 xm8Var, o1b o1bVar, ir8 ir8Var, os8 os8Var, ho2 ho2Var, int i) {
        this.a = vo8Var;
        this.b = tf3Var;
        this.c = sq8Var;
        this.o = xm8Var;
        this.X = o1bVar;
        this.Y = ir8Var;
        this.Z = os8Var;
        this.w0 = ho2Var;
    }
}
