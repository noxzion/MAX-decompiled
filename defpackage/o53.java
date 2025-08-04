package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o53 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ kh3 Y;
    public /* synthetic */ pda Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o53(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        kh3 kh3Var = (kh3) obj;
        pda pdaVar = (pda) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                o53 o53Var = new o53(3, continuation, 0);
                o53Var.Y = kh3Var;
                o53Var.Z = pdaVar;
                jue jueVar = jue.a;
                o53Var.o(jueVar);
                return jueVar;
            default:
                o53 o53Var2 = new o53(3, continuation, 1);
                o53Var2.Y = kh3Var;
                o53Var2.Z = pdaVar;
                jue jueVar2 = jue.a;
                o53Var2.o(jueVar2);
                return jueVar2;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                kh3 kh3Var = this.Y;
                nd0 nd0VarB = this.Z.b();
                kh3Var.setBackground(new RippleDrawable(ColorStateList.valueOf(nd0VarB.i), null, new ColorDrawable(-65536)));
                break;
            default:
                wx3.H(obj);
                kh3 kh3Var2 = this.Y;
                nd0 nd0VarB2 = this.Z.b();
                kh3Var2.setBackground(new RippleDrawable(ColorStateList.valueOf(nd0VarB2.i), null, new ColorDrawable(-65536)));
                break;
        }
        return jue.a;
    }
}
