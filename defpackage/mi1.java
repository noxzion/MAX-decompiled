package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class mi1 extends l5e implements m26 {
    public final /* synthetic */ int X;
    public /* synthetic */ Object Y;
    public /* synthetic */ Object Z;
    public /* synthetic */ Object w0;
    public final /* synthetic */ taf x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mi1(taf tafVar, Continuation continuation, int i) {
        super(4, continuation);
        this.X = i;
        this.x0 = tafVar;
    }

    @Override // defpackage.m26
    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.X) {
            case 0:
                mi1 mi1Var = new mi1((aj1) this.x0, (Continuation) obj4, 0);
                mi1Var.Y = (u81) obj;
                mi1Var.Z = (lm1) obj2;
                mi1Var.w0 = (Map) obj3;
                jue jueVar = jue.a;
                mi1Var.o(jueVar);
                return jueVar;
            case 1:
                mi1 mi1Var2 = new mi1((ml1) this.x0, (Continuation) obj4, 1);
                mi1Var2.Y = (u81) obj;
                mi1Var2.Z = (raf) obj2;
                mi1Var2.w0 = (gme) obj3;
                return mi1Var2.o(jue.a);
            default:
                mi1 mi1Var3 = new mi1((uj8) this.x0, (Continuation) obj4, 2);
                mi1Var3.Y = (List) obj;
                mi1Var3.Z = (List) obj2;
                mi1Var3.w0 = (bi8) obj3;
                return mi1Var3.o(jue.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x043e A[LOOP:3: B:73:0x0177->B:199:0x043e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x043b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ba  */
    /* JADX WARN: Type inference failed for: r1v76, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v87, types: [java.util.ArrayList] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r37) {
        /*
            Method dump skipped, instructions count: 1106
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mi1.o(java.lang.Object):java.lang.Object");
    }
}
