package defpackage;

import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;

/* loaded from: classes.dex */
public final class jh3 extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ kh3 o;

    /* JADX WARN: Illegal instructions before constructor call */
    public jh3(kh3 kh3Var, int i) {
        this.c = i;
        switch (i) {
            case 1:
                Boolean bool = Boolean.FALSE;
                this.o = kh3Var;
                super(9, bool);
                break;
            case 2:
                this.o = kh3Var;
                super(9, (Object) null);
                break;
            case 3:
                ih3 ih3Var = ih3.a;
                this.o = kh3Var;
                super(9, ih3Var);
                break;
            default:
                Boolean bool2 = Boolean.FALSE;
                this.o = kh3Var;
                super(9, bool2);
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                if (((Boolean) obj).booleanValue() != zBooleanValue) {
                    kh3 kh3Var = this.o;
                    if (kh3Var.T0.a() || zBooleanValue) {
                        ((View) kh3Var.T0.getValue()).setVisibility(zBooleanValue ? 0 : 8);
                        kh3.x(kh3Var);
                        break;
                    }
                }
                break;
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                if (((Boolean) obj).booleanValue() != zBooleanValue2) {
                    t97 t97Var = this.o.T0;
                    if (t97Var.a()) {
                        ((AppCompatCheckBox) t97Var.getValue()).setChecked(zBooleanValue2);
                        break;
                    }
                }
                break;
            case 2:
                pda pdaVarR = (pda) obj2;
                if (!hhd.f((pda) obj, pdaVarR)) {
                    kh3 kh3Var2 = this.o;
                    if (pdaVarR == null) {
                        pdaVarR = km4.y0.r(kh3Var2);
                    }
                    kh3Var2.onThemeChanged(pdaVarR);
                    break;
                }
                break;
            default:
                if (((ih3) obj) != ((ih3) obj2)) {
                    this.o.T();
                    break;
                }
                break;
        }
    }
}
