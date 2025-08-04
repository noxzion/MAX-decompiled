package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.MediaBarWidget;

/* loaded from: classes.dex */
public final class x08 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaBarWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x08(Continuation continuation, MediaBarWidget mediaBarWidget) {
        super(2, continuation);
        this.Y = mediaBarWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        x08 x08Var = (x08) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        x08Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        x08 x08Var = new x08(continuation, this.Y);
        x08Var.X = obj;
        return x08Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            defpackage.wx3.H(r7)
            java.lang.Object r7 = r6.X
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r1 = 0
            one.me.chatscreen.mediabar.MediaBarWidget r6 = r6.Y
            if (r7 != 0) goto L20
            k77[] r7 = one.me.chatscreen.mediabar.MediaBarWidget.h1
            i08 r7 = r6.A0()
            boolean r7 = r7.s()
            if (r7 == 0) goto L1e
            goto L20
        L1e:
            r7 = r1
            goto L21
        L20:
            r7 = r0
        L21:
            k77[] r2 = one.me.chatscreen.mediabar.MediaBarWidget.h1
            z0b r2 = r6.w0()
            x0b r2 = r2.getScrollState()
            x0b r3 = defpackage.x0b.a
            if (r2 != r3) goto L31
            r2 = r0
            goto L32
        L31:
            r2 = r1
        L32:
            jq8 r3 = r6.v0()
            r4 = 8
            if (r7 == 0) goto L3c
            r5 = r1
            goto L3d
        L3c:
            r5 = r4
        L3d:
            r3.setVisibility(r5)
            k77[] r3 = one.me.chatscreen.mediabar.MediaBarWidget.h1
            r5 = 16
            r3 = r3[r5]
            nl0 r3 = r6.T0
            java.lang.Object r3 = r3.getValue()
            az1 r3 = (defpackage.az1) r3
            r5 = r7 ^ 1
            if (r5 == 0) goto L53
            goto L54
        L53:
            r1 = r4
        L54:
            r3.setVisibility(r1)
            sgc r1 = r6.u0()
            boolean r1 = r1.n()
            if (r1 == 0) goto L6f
            if (r7 == 0) goto L65
            if (r2 == 0) goto L6f
        L65:
            i08 r6 = r6.A0()
            qe4 r6 = r6.z0
            r6.K(r0)
            goto L82
        L6f:
            if (r7 == 0) goto L73
            if (r2 == 0) goto L82
        L73:
            int r7 = defpackage.e87.a
            int r7 = defpackage.e87.c
            boolean r7 = defpackage.e87.b(r7)
            if (r7 == 0) goto L82
            bw5 r6 = r6.e1
            r6.m()
        L82:
            jue r6 = defpackage.jue.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x08.o(java.lang.Object):java.lang.Object");
    }
}
