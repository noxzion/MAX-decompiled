package defpackage;

import kotlin.coroutines.Continuation;
import one.me.startconversation.StartConversationScreen;

/* loaded from: classes2.dex */
public final class rpd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ StartConversationScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rpd(StartConversationScreen startConversationScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = startConversationScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rpd) n((bk3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        rpd rpdVar = new rpd(this.Y, continuation);
        rpdVar.X = obj;
        return rpdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0075  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r10) {
        /*
            r9 = this;
            defpackage.wx3.H(r10)
            java.lang.Object r10 = r9.X
            bk3 r10 = (defpackage.bk3) r10
            hw4 r0 = defpackage.hw4.a
            one.me.startconversation.StartConversationScreen r9 = r9.Y
            cpf r1 = r9.B0
            r1.E(r0)
            cpf r1 = r9.G0
            r1.E(r0)
            mr5 r2 = r9.C0
            r2.E(r0)
            dqd r3 = r9.m0()
            fp3 r3 = r3.x0
            t0c r3 = r3.i
            zqd r3 = r3.a
            java.lang.Object r3 = r3.getValue()
            bk3 r3 = (defpackage.bk3) r3
            boolean r3 = r3.b()
            mr5 r4 = r9.H0
            if (r3 == 0) goto L75
            k77[] r3 = one.me.startconversation.StartConversationScreen.L0
            r5 = 2
            r3 = r3[r5]
            jr r3 = r9.X
            java.lang.Object r3 = r3.a(r9)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L75
            t97 r3 = r9.z0
            java.lang.Object r3 = r3.getValue()
            qna r3 = (defpackage.qna) r3
            java.lang.String[] r5 = defpackage.qna.f
            boolean r3 = r3.b(r5)
            lo3 r5 = new lo3
            int r6 = defpackage.phc.J0
            int r7 = defpackage.q2a.r
            if (r3 == 0) goto L5e
            int r8 = defpackage.q2a.q
            goto L60
        L5e:
            int r8 = defpackage.q2a.p
        L60:
            if (r3 == 0) goto L64
            r3 = 0
            goto L6a
        L64:
            int r3 = defpackage.q2a.o
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L6a:
            r5.<init>(r6, r7, r8, r3)
            java.util.List r3 = java.util.Collections.singletonList(r5)
            r4.E(r3)
            goto L78
        L75:
            r4.E(r0)
        L78:
            java.lang.CharSequence r3 = r9.l0()
            jue r4 = defpackage.jue.a
            cpf r5 = r9.F0
            cpf r6 = r9.E0
            cpf r7 = r9.D0
            if (r3 == 0) goto L9d
            int r3 = r3.length()
            if (r3 != 0) goto L8d
            goto L9d
        L8d:
            java.util.List r9 = r10.a
            r7.E(r9)
            java.util.List r9 = r10.b
            r6.E(r9)
            java.util.List r9 = r10.c
            r5.E(r9)
            return r4
        L9d:
            dqd r10 = r9.m0()
            t0c r10 = r10.z0
            zqd r10 = r10.a
            java.lang.Object r10 = r10.getValue()
            java.util.List r10 = (java.util.List) r10
            cpf r3 = r9.B0
            r3.E(r10)
            java.util.List r10 = defpackage.ete.t()
            r1.E(r10)
            dqd r10 = r9.m0()
            t0c r10 = r10.w0
            zqd r10 = r10.a
            java.lang.Object r10 = r10.getValue()
            bk3 r10 = (defpackage.bk3) r10
            java.util.List r10 = r10.a
            r7.E(r10)
            r6.E(r0)
            dqd r10 = r9.m0()
            t0c r10 = r10.w0
            zqd r10 = r10.a
            java.lang.Object r10 = r10.getValue()
            bk3 r10 = (defpackage.bk3) r10
            java.util.List r10 = r10.c
            r5.E(r10)
            t97 r9 = r9.w0
            java.lang.Object r9 = r9.getValue()
            xf0 r9 = (defpackage.xf0) r9
            t0c r9 = r9.w0
            zqd r9 = r9.a
            java.lang.Object r9 = r9.getValue()
            java.util.List r9 = (java.util.List) r9
            r2.E(r9)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rpd.o(java.lang.Object):java.lang.Object");
    }
}
