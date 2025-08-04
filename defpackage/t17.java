package defpackage;

import kotlin.coroutines.Continuation;
import one.me.inviteactions.invitebyqr.InviteByQrBottomSheet;

/* loaded from: classes.dex */
public final class t17 extends l5e implements i26 {
    public InviteByQrBottomSheet X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ InviteByQrBottomSheet w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t17(InviteByQrBottomSheet inviteByQrBottomSheet, Continuation continuation) {
        super(2, continuation);
        this.w0 = inviteByQrBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((t17) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        t17 t17Var = new t17(this.w0, continuation);
        t17Var.Z = obj;
        return t17Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0093  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r10) {
        /*
            r9 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r9.Y
            jue r2 = defpackage.jue.a
            one.me.inviteactions.invitebyqr.InviteByQrBottomSheet r3 = r9.w0
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 != r4) goto L1a
            one.me.inviteactions.invitebyqr.InviteByQrBottomSheet r0 = r9.X
            java.lang.Object r9 = r9.Z
            ou3 r9 = (defpackage.ou3) r9
            defpackage.wx3.H(r10)     // Catch: java.lang.Throwable -> L17
            goto L58
        L17:
            r10 = move-exception
            goto L88
        L1a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L22:
            defpackage.wx3.H(r10)
            java.lang.Object r10 = r9.Z
            ou3 r10 = (defpackage.ou3) r10
            k77[] r1 = one.me.inviteactions.invitebyqr.InviteByQrBottomSheet.I0     // Catch: java.lang.Throwable -> L86
            t97 r1 = r3.G0     // Catch: java.lang.Throwable -> L86
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L86
            w17 r1 = (defpackage.w17) r1     // Catch: java.lang.Throwable -> L86
            r9.Z = r10     // Catch: java.lang.Throwable -> L86
            r9.X = r3     // Catch: java.lang.Throwable -> L86
            r9.Y = r4     // Catch: java.lang.Throwable -> L86
            t97 r5 = r1.Y     // Catch: java.lang.Throwable -> L86
            java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> L86
            pae r5 = (defpackage.pae) r5     // Catch: java.lang.Throwable -> L86
            n3a r5 = (defpackage.n3a) r5     // Catch: java.lang.Throwable -> L86
            ju3 r5 = r5.b()     // Catch: java.lang.Throwable -> L86
            v17 r6 = new v17     // Catch: java.lang.Throwable -> L86
            r7 = 0
            r6.<init>(r1, r7)     // Catch: java.lang.Throwable -> L86
            java.lang.Object r9 = defpackage.xs7.U(r5, r6, r9)     // Catch: java.lang.Throwable -> L86
            if (r9 != r0) goto L54
            return r0
        L54:
            r0 = r3
            r8 = r10
            r10 = r9
            r9 = r8
        L58:
            android.net.Uri r10 = (android.net.Uri) r10     // Catch: java.lang.Throwable -> L17
            if (r10 != 0) goto L5d
            return r2
        L5d:
            stf r1 = new stf     // Catch: java.lang.Throwable -> L17
            android.content.Context r5 = r0.getContext()     // Catch: java.lang.Throwable -> L17
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L17
            java.lang.String r6 = "image/*"
            java.lang.Object r7 = r1.b     // Catch: java.lang.Throwable -> L17
            android.content.Intent r7 = (android.content.Intent) r7     // Catch: java.lang.Throwable -> L17
            r7.setType(r6)     // Catch: java.lang.Throwable -> L17
            r1.K(r10)     // Catch: java.lang.Throwable -> L17
            int r10 = defpackage.rhc.e     // Catch: java.lang.Throwable -> L17
            java.lang.CharSequence r10 = r5.getText(r10)     // Catch: java.lang.Throwable -> L17
            r1.c = r10     // Catch: java.lang.Throwable -> L17
            r1.M()     // Catch: java.lang.Throwable -> L17
            r0.r0(r4)     // Catch: java.lang.Throwable -> L17
            r0 = r2
            goto L8d
        L82:
            r8 = r10
            r10 = r9
            r9 = r8
            goto L88
        L86:
            r9 = move-exception
            goto L82
        L88:
            kcc r0 = new kcc
            r0.<init>(r10)
        L8d:
            java.lang.Throwable r10 = defpackage.mcc.a(r0)
            if (r10 == 0) goto Lab
            java.lang.Class r9 = r9.getClass()
            java.lang.String r9 = r9.getName()
            java.lang.String r0 = "shareQrCode: failed to share qr code"
            defpackage.udd.s(r9, r0, r10)
            t97 r9 = r3.F0
            java.lang.Object r9 = r9.getValue()
            hba r9 = (defpackage.hba) r9
            r9.j()
        Lab:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t17.o(java.lang.Object):java.lang.Object");
    }
}
