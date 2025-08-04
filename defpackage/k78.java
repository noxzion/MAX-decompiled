package defpackage;

import android.content.Context;
import java.util.Locale;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k78 extends l5e implements i26 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ xm8 Y;
    public final /* synthetic */ r78 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k78(Object obj, Continuation continuation, xm8 xm8Var, r78 r78Var) {
        super(2, continuation);
        this.X = obj;
        this.Y = xm8Var;
        this.Z = r78Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((k78) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new k78(this.X, continuation, this.Y, this.Z);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String string;
        wx3.H(obj);
        o10 o10Var = (o10) this.X;
        l00 l00Var = o10Var != null ? o10Var.e : null;
        if (l00Var == null) {
            return null;
        }
        long jHashCode = o10Var.q.hashCode();
        xm8 xm8Var = this.Y;
        boolean z = xm8Var.b.Y;
        r78 r78Var = this.Z;
        if (z) {
            string = d8.u(r78Var.a, c7a.P);
        } else {
            o1b o1bVar = xm8Var.X;
            o1bVar.c(o1bVar.a.g());
            string = o1bVar.h.toString();
        }
        String str = string;
        String strA = d8.a(l00Var.c);
        Context context = r78Var.a;
        Locale localeU = ((lqc) r78Var.b).u();
        vo8 vo8Var = xm8Var.a;
        return new jh8(jHashCode, vo8Var.b, l00Var.a, o10Var.q, l00Var.b, str, me4.i(strA, " · ", xs7.y(context, localeU, vo8Var.o, true)), r78Var.a.getString(c7a.Q), ((sya) r78Var.f.getValue()).e);
    }
}
