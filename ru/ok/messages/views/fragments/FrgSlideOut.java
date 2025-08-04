package ru.ok.messages.views.fragments;

import defpackage.i16;
import defpackage.ojd;
import defpackage.r5;
import ru.ok.messages.views.fragments.base.FrgBase;

/* loaded from: classes2.dex */
public abstract class FrgSlideOut extends FrgBase implements ojd {
    public boolean F1 = true;

    public boolean D() {
        return true;
    }

    public void N(int i) {
        if (h1() == null) {
            return;
        }
        c0().finish();
        c0().overridePendingTransition(0, 0);
    }

    public void Q() {
        i16 i16VarS1 = s1();
        if (i16VarS1 == null) {
            return;
        }
        this.F1 = i16VarS1.f();
        i16VarS1.c(false, true, true);
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public void n1(r5 r5Var) {
        this.r1 = false;
        if (!(r5Var instanceof i16)) {
            throw new RuntimeException("Parent activity must implement FrgSlideOut.Listener interface");
        }
    }

    @Override // defpackage.ojd
    public final void p() {
        i16 i16VarS1 = s1();
        if (i16VarS1 == null || !this.F1) {
            return;
        }
        i16VarS1.c(true, true, false);
    }

    public i16 s1() {
        if (h1() != null) {
            return (i16) h1();
        }
        return null;
    }
}
