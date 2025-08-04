package defpackage;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* loaded from: classes.dex */
public final class bx2 extends hwf {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bx2(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    private final void A(int i) {
    }

    @Override // defpackage.hwf
    public final void p(int i) {
        switch (this.d) {
            case 0:
                break;
            default:
                ife ifeVar = (ife) this.e;
                ifeVar.e = true;
                hfe hfeVar = (hfe) ifeVar.f.get();
                if (hfeVar != null) {
                    hfeVar.a();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.hwf
    public final void q(Typeface typeface, boolean z) {
        switch (this.d) {
            case 0:
                Chip chip = (Chip) this.e;
                ex2 ex2Var = chip.w0;
                chip.setText(ex2Var.T1 ? ex2Var.U0 : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z) {
                    ife ifeVar = (ife) this.e;
                    ifeVar.e = true;
                    hfe hfeVar = (hfe) ifeVar.f.get();
                    if (hfeVar != null) {
                        hfeVar.a();
                        break;
                    }
                }
                break;
        }
    }
}
