package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget;

/* loaded from: classes.dex */
public final class yd1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallOpponentsListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd1(Continuation continuation, CallOpponentsListWidget callOpponentsListWidget) {
        super(2, continuation);
        this.Y = callOpponentsListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        yd1 yd1Var = (yd1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        yd1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yd1 yd1Var = new yd1(continuation, this.Y);
        yd1Var.X = obj;
        return yd1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008d  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r8) {
        /*
            r7 = this;
            defpackage.wx3.H(r8)
            java.lang.Object r8 = r7.X
            be1 r8 = (defpackage.be1) r8
            k77[] r0 = one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget.L0
            one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget r7 = r7.Y
            r7.getClass()
            k77[] r0 = one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget.L0
            r1 = 4
            r1 = r0[r1]
            nl0 r1 = r7.A0
            java.lang.Object r1 = r1.getValue()
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.CharSequence r2 = r8.e
            r1.setText(r2)
            nea r1 = r7.o0()
            java.lang.CharSequence r2 = r8.e
            r1.setTitle(r2)
            r1 = 2
            r1 = r0[r1]
            nl0 r1 = r7.y0
            java.lang.Object r1 = r1.getValue()
            f1a r1 = (defpackage.f1a) r1
            java.util.List r2 = r8.c
            boolean r3 = r8.d
            java.util.List r4 = r8.b
            r1.b(r4, r2, r3)
            boolean r1 = r8.f
            if (r1 == 0) goto L51
            nea r1 = r7.o0()
            t97 r2 = r7.w0
            java.lang.Object r2 = r2.getValue()
            aea r2 = (defpackage.aea) r2
            r1.setRightActions(r2)
            goto L5a
        L51:
            nea r1 = r7.o0()
            yda r2 = defpackage.yda.a
            r1.setRightActions(r2)
        L5a:
            lg7 r1 = defpackage.hwf.c()
            java.util.List r8 = r8.a
            r1.addAll(r8)
            lg7 r8 = defpackage.hwf.a(r1)
            r7e r1 = r7.H0
            java.lang.Object r1 = r1.getValue()
            gd1 r1 = (defpackage.gd1) r1
            r1.E(r8)
            boolean r8 = r8.isEmpty()
            r1 = r8 ^ 1
            r2 = 9
            nl0 r3 = r7.F0
            if (r1 == 0) goto L8d
            r4 = r0[r2]
            java.lang.Object r4 = r3.getValue()
            android.view.ViewStub r4 = (android.view.ViewStub) r4
            boolean r4 = defpackage.ek8.K(r4)
            if (r4 != 0) goto L8d
            goto Lc9
        L8d:
            r2 = r0[r2]
            java.lang.Object r2 = r3.getValue()
            android.view.ViewStub r2 = (android.view.ViewStub) r2
            r3 = 10
            r4 = r0[r3]
            nl0 r4 = r7.G0
            java.lang.Object r5 = r4.getValue()
            p4a r5 = (defpackage.p4a) r5
            r6 = 0
            defpackage.ek8.I(r2, r5, r6)
            r2 = r0[r3]
            java.lang.Object r2 = r4.getValue()
            p4a r2 = (defpackage.p4a) r2
            r3 = 8
            r4 = 0
            if (r8 == 0) goto Lb4
            r8 = r4
            goto Lb5
        Lb4:
            r8 = r3
        Lb5:
            r2.setVisibility(r8)
            r8 = 3
            r8 = r0[r8]
            nl0 r7 = r7.z0
            java.lang.Object r7 = r7.getValue()
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7
            if (r1 == 0) goto Lc6
            r3 = r4
        Lc6:
            r7.setVisibility(r3)
        Lc9:
            jue r7 = defpackage.jue.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd1.o(java.lang.Object):java.lang.Object");
    }
}
