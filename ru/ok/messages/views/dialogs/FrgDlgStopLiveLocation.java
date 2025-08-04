package ru.ok.messages.views.dialogs;

import android.app.Dialog;
import defpackage.cic;
import defpackage.e16;
import defpackage.g00;
import defpackage.i22;
import defpackage.o2a;
import defpackage.ov7;
import defpackage.pc;
import defpackage.vl;
import defpackage.whc;
import defpackage.x06;

/* loaded from: classes2.dex */
public class FrgDlgStopLiveLocation extends FrgDlgChecked<e16> {
    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() {
        i22 i22VarB = ((o2a) vl.b()).e().B(this.Z.getLong("ru.ok.tamtam.extra.CHAT_ID"));
        ov7 ov7Var = new ov7(V0());
        i22VarB.h0();
        ov7 ov7VarE = ov7Var.e(i22VarB.y0);
        ov7VarE.b(cic.q0);
        ov7 ov7VarC = ov7VarE.c(whc.D, new x06(this, i22VarB, 3));
        int i = cic.r;
        g00 g00Var = new g00(2, this);
        pc pcVar = ov7VarC.a;
        pcVar.k = pcVar.a.getText(i);
        pcVar.l = g00Var;
        return ov7VarC.a();
    }

    @Override // ru.ok.messages.views.dialogs.FrgDlgChecked
    public final Class o1() {
        return e16.class;
    }
}
