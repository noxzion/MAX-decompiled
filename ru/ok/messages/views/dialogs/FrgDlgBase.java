package ru.ok.messages.views.dialogs;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import defpackage.r5;
import defpackage.sna;
import defpackage.udd;
import defpackage.urd;
import defpackage.v2b;

/* loaded from: classes2.dex */
public class FrgDlgBase extends DialogFragment {
    public boolean F1 = true;
    public sna G1;
    public boolean H1;
    public v2b I1;

    @Override // androidx.fragment.app.a
    public final void I0() {
        this.W0 = true;
        this.H1 = false;
    }

    @Override // androidx.fragment.app.a
    public final void K0(int i, String[] strArr, int[] iArr) {
        urd.A(e0(), strArr, iArr);
        if (this.H1) {
            n1(i, strArr, iArr);
        } else {
            this.G1 = new sna(i, strArr, iArr);
        }
    }

    @Override // androidx.fragment.app.a
    public final void L0() {
        this.W0 = true;
        this.H1 = true;
        sna snaVar = this.G1;
        if (snaVar != null) {
            n1(snaVar.a, snaVar.b, snaVar.c);
            this.G1 = null;
        }
    }

    public void m1(r5 r5Var) {
        this.F1 = false;
    }

    public void n1(int i, String[] strArr, int[] iArr) {
    }

    @Override // androidx.fragment.app.a
    public final void u0(Activity activity) {
        this.W0 = true;
        udd.q("ru.ok.messages.views.dialogs.FrgDlgBase", "onAttach: ".concat(getClass().getName()));
        if (!(activity instanceof r5)) {
            throw new IllegalStateException("Use FrgDlgBase only in ActBase subclasses.");
        }
        this.F1 = true;
        m1((r5) activity);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.a
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        r5 r5Var = (c0() == null || c0().isFinishing()) ? null : (r5) c0();
        if (r5Var == null) {
            g1(false, false);
            return;
        }
        this.I1 = r5Var.O0;
        if (this.F1) {
            throw new IllegalStateException("super.onAttachBase() not called");
        }
    }
}
