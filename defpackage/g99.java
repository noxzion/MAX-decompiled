package defpackage;

/* loaded from: classes2.dex */
public final class g99 extends lbe {
    public final j22 X;
    public final long c;
    public final ym8 o;

    public /* synthetic */ g99() {
        this(0L, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.g99 c(defpackage.ws8 r15) {
        /*
            java.lang.String r0 = "payloadCatching catch error"
            java.lang.String r1 = "ServerPayload/PayloadCatching"
            boolean r2 = r15.m()
            if (r2 != 0) goto L11
            g99 r15 = new g99
            r15.<init>()
            goto Ld9
        L11:
            int r2 = r15.x0()
            if (r2 != 0) goto L1e
            g99 r15 = new g99
            r15.<init>()
            goto Ld9
        L1e:
            r3 = 0
            r4 = 0
            r6 = 0
            r9 = r3
            r10 = r9
            r7 = r4
        L25:
            if (r6 >= r2) goto Ld4
            r11 = 1
            java.lang.String r12 = defpackage.jjd.M(r15)     // Catch: java.lang.Throwable -> L2d
            goto L5c
        L2d:
            r12 = move-exception
            defpackage.udd.S(r1, r0, r12)
            java.util.concurrent.CopyOnWriteArraySet r13 = defpackage.uzc.a
            java.util.Iterator r13 = r13.iterator()
        L37:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L4a
            java.lang.Object r14 = r13.next()
            ny9 r14 = (defpackage.ny9) r14
            r14.getClass()
            defpackage.ny9.a(r12)
            goto L37
        L4a:
            int r13 = defpackage.m4b.a
            int r13 = defpackage.hr1.t(r13)
            if (r13 == 0) goto L5b
            if (r13 == r11) goto L5a
            kotlin.NoWhenBranchMatchedException r15 = new kotlin.NoWhenBranchMatchedException
            r15.<init>()
            throw r15
        L5a:
            throw r12
        L5b:
            r12 = r3
        L5c:
            if (r12 != 0) goto L60
            goto Ld0
        L60:
            int r13 = r12.hashCode()
            r14 = -1361631597(0xffffffffaed72693, float:-9.78392E-11)
            if (r13 == r14) goto L90
            r11 = 3052376(0x2e9358, float:4.27729E-39)
            if (r13 == r11) goto L82
            r11 = 954925063(0x38eb0007, float:1.1205678E-4)
            if (r13 == r11) goto L74
            goto L98
        L74:
            java.lang.String r11 = "message"
            boolean r11 = r12.equals(r11)
            if (r11 != 0) goto L7d
            goto L98
        L7d:
            ym8 r9 = defpackage.hhd.H(r15)
            goto Ld0
        L82:
            java.lang.String r11 = "chat"
            boolean r11 = r12.equals(r11)
            if (r11 != 0) goto L8b
            goto L98
        L8b:
            j22 r10 = defpackage.j22.a(r15)
            goto Ld0
        L90:
            java.lang.String r13 = "chatId"
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L9c
        L98:
            r15.z()
            goto Ld0
        L9c:
            long r7 = defpackage.jjd.J(r15, r4)     // Catch: java.lang.Throwable -> La1
            goto Ld0
        La1:
            r7 = move-exception
            defpackage.udd.S(r1, r0, r7)
            java.util.concurrent.CopyOnWriteArraySet r8 = defpackage.uzc.a
            java.util.Iterator r8 = r8.iterator()
        Lab:
            boolean r12 = r8.hasNext()
            if (r12 == 0) goto Lbe
            java.lang.Object r12 = r8.next()
            ny9 r12 = (defpackage.ny9) r12
            r12.getClass()
            defpackage.ny9.a(r7)
            goto Lab
        Lbe:
            int r8 = defpackage.m4b.a
            int r8 = defpackage.hr1.t(r8)
            if (r8 == 0) goto Lcf
            if (r8 == r11) goto Lce
            kotlin.NoWhenBranchMatchedException r15 = new kotlin.NoWhenBranchMatchedException
            r15.<init>()
            throw r15
        Lce:
            throw r7
        Lcf:
            r7 = r4
        Ld0:
            int r6 = r6 + 1
            goto L25
        Ld4:
            g99 r15 = new g99
            r15.<init>(r7, r9, r10)
        Ld9:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g99.c(ws8):g99");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g99)) {
            return false;
        }
        g99 g99Var = (g99) obj;
        return this.c == g99Var.c && hhd.f(this.o, g99Var.o) && hhd.f(this.X, g99Var.X);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.c) * 31;
        ym8 ym8Var = this.o;
        int iHashCode2 = (iHashCode + (ym8Var == null ? 0 : ym8Var.hashCode())) * 31;
        j22 j22Var = this.X;
        return iHashCode2 + (j22Var != null ? j22Var.hashCode() : 0);
    }

    @Override // defpackage.eae
    public final String toString() {
        return "Response(chatId=" + this.c + ", message=" + this.o + ")";
    }

    public g99(long j, ym8 ym8Var, j22 j22Var) {
        this.c = j;
        this.o = ym8Var;
        this.X = j22Var;
    }
}
