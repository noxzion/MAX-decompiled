package defpackage;

import android.view.View;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class w0a extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ OneMeButton o;

    /* JADX WARN: Illegal instructions before constructor call */
    public w0a(OneMeButton oneMeButton, int i) {
        this.c = i;
        switch (i) {
            case 1:
                u0a u0aVar = u0a.a;
                this.o = oneMeButton;
                super(9, u0aVar);
                break;
            case 2:
                s0a s0aVar = s0a.a;
                this.o = oneMeButton;
                super(9, s0aVar);
                break;
            case 3:
                this.o = oneMeButton;
                super(9, (Object) null);
                break;
            case 4:
                Boolean bool = Boolean.FALSE;
                this.o = oneMeButton;
                super(9, bool);
                break;
            default:
                v0a v0aVar = v0a.b;
                this.o = oneMeButton;
                super(9, v0aVar);
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        OneMeButton oneMeButton = this.o;
        switch (this.c) {
            case 0:
                if (!hhd.f(obj, obj2)) {
                    k77[] k77VarArr = OneMeButton.F0;
                    oneMeButton.k();
                    break;
                }
                break;
            case 1:
                if (!hhd.f(obj, obj2)) {
                    k77[] k77VarArr2 = OneMeButton.F0;
                    oneMeButton.e();
                    break;
                }
                break;
            case 2:
                if (!hhd.f(obj, obj2)) {
                    k77[] k77VarArr3 = OneMeButton.F0;
                    oneMeButton.e();
                    break;
                }
                break;
            case 3:
                if (!hhd.f(obj, obj2)) {
                    if (((pda) obj2) == null) {
                        km4.y0.r(oneMeButton);
                    }
                    oneMeButton.e();
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    ((Boolean) obj).getClass();
                    if (zBooleanValue) {
                        ((View) oneMeButton.x0.getValue()).setVisibility(0);
                        OneMeButton.a(oneMeButton, qhc.h, false);
                    } else {
                        t97 t97Var = oneMeButton.x0;
                        if (t97Var.a()) {
                            ((a9a) t97Var.getValue()).setVisibility(8);
                            OneMeButton.a(oneMeButton, qhc.h, true);
                        }
                    }
                    k77[] k77VarArr4 = OneMeButton.F0;
                    oneMeButton.k();
                    break;
                }
                break;
        }
    }
}
