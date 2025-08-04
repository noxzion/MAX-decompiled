package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import one.me.chats.forward.ForwardPickerScreen;
import one.me.sdk.arch.Widget;
import one.me.stickersshowcase.StickersShowcaseScreen;

/* loaded from: classes.dex */
public final class zv5 implements oaa {
    public final /* synthetic */ int a;
    public final /* synthetic */ Widget b;

    public /* synthetic */ zv5(Widget widget, int i) {
        this.a = i;
        this.b = widget;
    }

    @Override // defpackage.oaa
    public final void I(CharSequence charSequence) {
        qod qodVar;
        Widget widget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ForwardPickerScreen.M0;
                wra wraVarU0 = ((ForwardPickerScreen) widget).u0();
                String string = charSequence != null ? charSequence.toString() : null;
                wraVarU0.getClass();
                if (string == null) {
                    string = "";
                }
                wraVarU0.x0.m(null, string);
                break;
            default:
                k77[] k77VarArr2 = StickersShowcaseScreen.z0;
                sxd sxdVarM0 = ((StickersShowcaseScreen) widget).m0();
                qwd qwdVar = sxdVarM0.X;
                if (!qwdVar.a() && (qodVar = sxdVarM0.c.g) != null) {
                    qodVar.cancel((CancellationException) null);
                }
                String strValueOf = String.valueOf(charSequence);
                AtomicReference atomicReference = qwdVar.g;
                if (!strValueOf.equals(((mwd) atomicReference.get()).b)) {
                    qod qodVar2 = qwdVar.h;
                    if (qodVar2 != null) {
                        qodVar2.cancel((CancellationException) null);
                    }
                    int length = strValueOf.length();
                    grd grdVar = qwdVar.d;
                    grd grdVar2 = qwdVar.f;
                    if (length != 0) {
                        grdVar.m(null, new nwd(1, true, null));
                        grdVar2.m(null, strValueOf);
                        break;
                    } else {
                        g37 g37Var = (g37) qwdVar.i.T0(qwdVar, qwd.j[0]);
                        if (g37Var != null) {
                            g37Var.cancel(null);
                        }
                        grdVar.setValue(qwd.k);
                        atomicReference.set(new mwd((String) null, 3));
                        grdVar2.setValue(null);
                        break;
                    }
                }
                break;
        }
    }
}
