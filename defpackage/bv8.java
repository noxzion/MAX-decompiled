package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final class bv8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessageWriteWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv8(Continuation continuation, MessageWriteWidget messageWriteWidget) {
        super(2, continuation);
        this.Y = messageWriteWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        bv8 bv8Var = (bv8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        bv8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        bv8 bv8Var = new bv8(continuation, this.Y);
        bv8Var.X = obj;
        return bv8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r4) {
        /*
            r3 = this;
            r0 = 0
            defpackage.wx3.H(r4)
            java.lang.Object r4 = r3.X
            i05 r4 = (defpackage.i05) r4
            if (r4 == 0) goto Lf
            java.lang.Object r4 = r4.a
            jt8 r4 = (defpackage.jt8) r4
            goto L10
        Lf:
            r4 = 0
        L10:
            k77[] r1 = one.me.sdk.messagewrite.MessageWriteWidget.J0
            one.me.sdk.messagewrite.MessageWriteWidget r3 = r3.Y
            if (r4 == 0) goto L1d
            r3.getClass()
            zp8 r4 = r4.a
            if (r4 != 0) goto L1f
        L1d:
            zp8 r4 = defpackage.zp8.a
        L1f:
            jq8 r1 = r3.p0()
            r1.setEmojiExpandableState(r4)
            zp8 r1 = defpackage.zp8.b
            if (r4 != r1) goto L41
            jq8 r4 = r3.p0()
            qu8 r1 = new qu8
            r2 = 3
            r1.<init>(r3, r2)
            hq8 r3 = r4.c
            r3.setShowSoftInputOnFocus(r0)
            xp8 r4 = new xp8
            r4.<init>(r0, r1)
            r3.setOnFocusChangeListener(r4)
        L41:
            jue r3 = defpackage.jue.a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv8.o(java.lang.Object):java.lang.Object");
    }
}
