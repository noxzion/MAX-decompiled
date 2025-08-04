package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sc6 extends l5e implements i26 {
    public /* synthetic */ Object X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sc6) n((tf3[]) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        sc6 sc6Var = new sc6(2, continuation);
        sc6Var.X = obj;
        return sc6Var;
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
            if (!(true ^ e07.A(tf3VarArr[i]))) {
                break;
            }
            i++;
        }
        return Boolean.valueOf(z);
    }
}
