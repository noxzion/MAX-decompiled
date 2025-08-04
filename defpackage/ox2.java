package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.android.externcalls.sdk.Conversation;

/* loaded from: classes2.dex */
public final class ox2 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public int Y;
    public /* synthetic */ Object Z;
    public /* synthetic */ Object w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox2(int i, Continuation continuation) {
        super(3, continuation);
        this.X = 5;
        this.Y = i;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        switch (this.X) {
            case 0:
                ox2 ox2Var = new ox2(3, (Continuation) obj3, 0);
                ox2Var.Z = (rj5) obj;
                ox2Var.w0 = (bk9) obj2;
                return ox2Var.o(jue.a);
            case 1:
                ox2 ox2Var2 = new ox2(3, (Continuation) obj3, 1);
                ox2Var2.Z = (rj5) obj;
                ox2Var2.w0 = (ixe) obj2;
                return ox2Var2.o(jue.a);
            case 2:
                ox2 ox2Var3 = new ox2((ag5) this.w0, (Continuation) obj3);
                ox2Var3.Z = (Throwable) obj2;
                return ox2Var3.o(jue.a);
            case 3:
                ox2 ox2Var4 = new ox2(3, (Continuation) obj3, 3);
                ox2Var4.Z = (rj5) obj;
                ox2Var4.w0 = (Throwable) obj2;
                return ox2Var4.o(jue.a);
            case 4:
                ox2 ox2Var5 = new ox2(3, (Continuation) obj3, 4);
                ox2Var5.Z = (rj5) obj;
                ox2Var5.w0 = obj2;
                return ox2Var5.o(jue.a);
            case 5:
                ox2 ox2Var6 = new ox2(this.Y, (Continuation) obj3);
                ox2Var6.Z = (add) obj;
                ox2Var6.w0 = (pda) obj2;
                jue jueVar = jue.a;
                ox2Var6.o(jueVar);
                return jueVar;
            case 6:
                ox2 ox2Var7 = new ox2(3, (Continuation) obj3, 6);
                ox2Var7.Z = (rj5) obj;
                ox2Var7.w0 = (Conversation) obj2;
                return ox2Var7.o(jue.a);
            default:
                return new ox2((h6e) this.Z, (fwe) this.w0, (Continuation) obj3).o(jue.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x02ef -> B:106:0x0246). Please report as a decompilation issue!!! */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ox2.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ox2(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox2(ag5 ag5Var, Continuation continuation) {
        super(3, continuation);
        this.X = 2;
        this.w0 = ag5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox2(h6e h6eVar, fwe fweVar, Continuation continuation) {
        super(3, continuation);
        this.X = 7;
        this.Z = h6eVar;
        this.w0 = fweVar;
    }
}
