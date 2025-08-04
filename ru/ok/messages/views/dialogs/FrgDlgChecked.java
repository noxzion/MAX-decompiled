package ru.ok.messages.views.dialogs;

import androidx.fragment.app.a;
import defpackage.c3d;
import defpackage.r5;
import defpackage.wn6;

/* loaded from: classes2.dex */
public abstract class FrgDlgChecked<T> extends FrgDlgBase {
    @Override // ru.ok.messages.views.dialogs.FrgDlgBase
    public final void m1(r5 r5Var) {
        this.F1 = false;
        Object objC0 = this.M0;
        if (objC0 == null) {
            objC0 = c0();
        }
        if (objC0 == null) {
            String name = getClass().getName();
            a aVar = this.M0;
            throw new IllegalStateException(wn6.l(c3d.j("Class ", name, " should be call from ", aVar != null ? "fragment" : "activity", ", but "), aVar != null ? "getParentFragment()" : "getActivity()", " is null"));
        }
        if (o1().isAssignableFrom(objC0.getClass())) {
            return;
        }
        String name2 = getClass().getName();
        String str = this.M0 != null ? "fragment" : "activity";
        String name3 = o1().getName();
        StringBuilder sbJ = c3d.j("Class ", name2, " must be attach to ", str, " that implements ");
        sbJ.append(name3);
        throw new IllegalStateException(sbJ.toString());
    }

    public abstract Class o1();
}
