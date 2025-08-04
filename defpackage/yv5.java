package defpackage;

import java.util.Collection;
import kotlin.coroutines.Continuation;
import one.me.chats.forward.ForwardPickerScreen;

/* loaded from: classes.dex */
public final class yv5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ flb Y;
    public final /* synthetic */ ForwardPickerScreen Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv5(flb flbVar, ForwardPickerScreen forwardPickerScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = flbVar;
        this.Z = forwardPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        yv5 yv5Var = (yv5) n((iw5) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        yv5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yv5 yv5Var = new yv5(this.Y, this.Z, continuation);
        yv5Var.X = obj;
        return yv5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        iw5 iw5Var = (iw5) this.X;
        int i = 8;
        flb flbVar = this.Y;
        if (iw5Var == null) {
            flbVar.setVisibility(8);
        } else {
            k77[] k77VarArr = ForwardPickerScreen.M0;
            ForwardPickerScreen forwardPickerScreen = this.Z;
            if ((!((Collection) forwardPickerScreen.u0().Z.a.getValue()).isEmpty()) && forwardPickerScreen.A0()) {
                i = 0;
            }
            flbVar.setVisibility(i);
            CharSequence charSequenceA = iw5Var.a.a(flbVar.getContext());
            if (charSequenceA == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            flbVar.setTitle(charSequenceA);
            mge mgeVar = iw5Var.c;
            flbVar.setBody(mgeVar != null ? mgeVar.a(flbVar.getContext()) : null);
            flbVar.a(iw5Var.d, iw5Var.f);
            flbVar.setCounter(iw5Var.e);
            if (forwardPickerScreen.z0()) {
                flbVar.setStartIconDrawable(null);
                flbVar.setStartIconClickListener(null);
            } else {
                if (flbVar.getVisibility() == 0) {
                    ((pv5) forwardPickerScreen.u0().c).f();
                }
                flbVar.setStartIconDrawable(((pv5) forwardPickerScreen.u0().c).g());
                flbVar.setStartIconClickListener(new xv5(forwardPickerScreen, 0, flbVar));
            }
        }
        return jue.a;
    }
}
