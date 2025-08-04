package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l65 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ m65 Z;
    public final /* synthetic */ String w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l65(m65 m65Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Z = m65Var;
        this.w0 = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((l65) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        l65 l65Var = new l65(this.Z, this.w0, continuation);
        l65Var.Y = obj;
        return l65Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050 A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:6:0x000f, B:17:0x004a, B:19:0x0050, B:20:0x0067), top: B:27:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067 A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #0 {all -> 0x0013, blocks: (B:6:0x000f, B:17:0x004a, B:19:0x0050, B:20:0x0067), top: B:27:0x000f }] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r9) {
        /*
            r8 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r8.X
            r2 = 1
            m65 r3 = r8.Z
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r8 = r8.Y
            ou3 r8 = (defpackage.ou3) r8
            defpackage.wx3.H(r9)     // Catch: java.lang.Throwable -> L13
            goto L4a
        L13:
            r9 = move-exception
            goto L73
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1d:
            defpackage.wx3.H(r9)
            java.lang.Object r9 = r8.Y
            ou3 r9 = (defpackage.ou3) r9
            j65 r1 = new j65     // Catch: java.lang.Throwable -> L6f
            java.lang.String r4 = r8.w0     // Catch: java.lang.Throwable -> L6f
            r5 = 0
            r1.<init>(r3, r4, r5)     // Catch: java.lang.Throwable -> L6f
            djc r4 = new djc     // Catch: java.lang.Throwable -> L6f
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L6f
            k65 r1 = new k65     // Catch: java.lang.Throwable -> L6f
            r1.<init>(r9, r5)     // Catch: java.lang.Throwable -> L6f
            r5 = 5
            bc r1 = defpackage.ez3.W(r4, r5, r1)     // Catch: java.lang.Throwable -> L6f
            r8.Y = r9     // Catch: java.lang.Throwable -> L6f
            r8.X = r2     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r8 = defpackage.ez3.D(r1, r8)     // Catch: java.lang.Throwable -> L6f
            if (r8 != r0) goto L47
            return r0
        L47:
            r7 = r9
            r9 = r8
            r8 = r7
        L4a:
            d65 r9 = (defpackage.d65) r9     // Catch: java.lang.Throwable -> L13
            java.lang.Long r0 = r9.c     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L67
            l05 r1 = r3.o     // Catch: java.lang.Throwable -> L13
            sr7 r2 = defpackage.sr7.c     // Catch: java.lang.Throwable -> L13
            long r4 = r0.longValue()     // Catch: java.lang.Throwable -> L13
            bff r0 = defpackage.bff.o     // Catch: java.lang.Throwable -> L13
            java.lang.String r9 = r9.o     // Catch: java.lang.Throwable -> L13
            r2.getClass()     // Catch: java.lang.Throwable -> L13
            a34 r9 = defpackage.sr7.c2(r4, r0, r9)     // Catch: java.lang.Throwable -> L13
            defpackage.taf.o(r1, r9)     // Catch: java.lang.Throwable -> L13
            goto La2
        L67:
            l05 r9 = r3.o     // Catch: java.lang.Throwable -> L13
            h65 r0 = defpackage.h65.b     // Catch: java.lang.Throwable -> L13
            defpackage.taf.o(r9, r0)     // Catch: java.lang.Throwable -> L13
            goto La2
        L6f:
            r8 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
        L73:
            java.lang.Class r8 = r8.getClass()
            java.lang.String r8 = r8.getName()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ExternalCallback request failed due to "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = "."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            defpackage.udd.s(r8, r0, r9)
            l05 r8 = r3.o
            i65 r9 = new i65
            int r0 = defpackage.cic.D
            hge r1 = new hge
            r1.<init>(r0)
            r9.<init>(r1)
            defpackage.taf.o(r8, r9)
        La2:
            jue r8 = defpackage.jue.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l65.o(java.lang.Object):java.lang.Object");
    }
}
