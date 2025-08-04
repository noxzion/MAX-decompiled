package ru.ok.messages.views.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import defpackage.h00;
import defpackage.igb;
import defpackage.ov7;
import defpackage.pc;
import defpackage.udd;

/* loaded from: classes2.dex */
public class ProgressDialog extends FrgDlgBase {
    public igb J1;

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() {
        String string = this.Z.getString("ru.ok.tamtam.extra.TITLE");
        boolean z = this.Z.getBoolean("ru.ok.tamtam.extra.CANCELABLE");
        String string2 = this.Z.getString("ru.ok.tamtam.extra.NEGATIVE_TEXT", "");
        boolean z2 = this.Z.getBoolean("ru.ok.tamtam.extra.INDETERMINATE");
        this.v1 = z;
        Dialog dialog = this.A1;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
        if (string2 == null || string2.isEmpty()) {
            Context contextE0 = e0();
            ov7 ov7Var = new ov7(contextE0);
            ov7Var.a.m = z;
            udd.N(contextE0, string, ov7Var, z2);
            return ov7Var.create();
        }
        Context contextE02 = e0();
        ov7 ov7Var2 = new ov7(contextE02);
        pc pcVar = ov7Var2.a;
        pcVar.m = z;
        h00 h00Var = new h00(1);
        pcVar.k = string2;
        pcVar.l = h00Var;
        udd.N(contextE02, string, ov7Var2, z2);
        return ov7Var2.create();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        igb igbVar = this.J1;
        if (igbVar != null) {
            igbVar.b();
        }
    }
}
