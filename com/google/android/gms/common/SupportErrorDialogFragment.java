package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.DialogFragment;
import defpackage.a24;

/* loaded from: classes.dex */
public class SupportErrorDialogFragment extends DialogFragment {
    public Dialog F1;
    public DialogInterface.OnCancelListener G1;
    public AlertDialog H1;

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() {
        Dialog dialog = this.F1;
        if (dialog != null) {
            return dialog;
        }
        this.w1 = false;
        if (this.H1 == null) {
            Context contextE0 = e0();
            a24.o(contextE0);
            this.H1 = new AlertDialog.Builder(contextE0).create();
        }
        return this.H1;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.G1;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
