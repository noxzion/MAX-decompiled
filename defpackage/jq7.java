package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jq7 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kq7 Y;
    public final /* synthetic */ CharSequence Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq7(kq7 kq7Var, CharSequence charSequence, Continuation continuation) {
        super(2, continuation);
        this.Y = kq7Var;
        this.Z = charSequence;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jq7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jq7(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws InterruptedException {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        CharSequence charSequence = this.Z;
        kq7 kq7Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            v11 v11Var = new v11(new ArrayList(), new nl5(new ik5(ez3.H(new ik5(new tj5(1, kq7Var.b.g()), 16), new fq7(charSequence, null)), 17), 2), new vp7(3, null, 1));
            xp7 xp7Var = new xp7(kq7Var, 1);
            this.X = 1;
            Object objC = v11Var.c(new sc5(xp7Var, 21), this);
            if (objC != pu3Var) {
                objC = jueVar;
            }
            if (objC == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        if (kq7Var.Z.isEmpty()) {
            kq7Var.Z.put(Collections.singletonList("По запросу \"" + ((Object) charSequence) + "\" ничего не найдено!"));
        }
        return jueVar;
    }
}
