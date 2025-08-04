package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class aa1 extends l5e implements i26 {
    public /* synthetic */ Object X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((aa1) n((tf3[]) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        aa1 aa1Var = new aa1(2, continuation);
        aa1Var.X = obj;
        return aa1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        tf3[] tf3VarArr = (tf3[]) this.X;
        int length = tf3VarArr.length;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = true;
                break;
            }
            tf3 tf3Var = tf3VarArr[i];
            if (tf3Var == null || tf3Var.w()) {
                break;
            }
            i++;
        }
        return Boolean.valueOf(z);
    }
}
