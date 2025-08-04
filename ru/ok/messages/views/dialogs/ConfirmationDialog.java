package ru.ok.messages.views.dialogs;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.a;
import defpackage.jjd;
import defpackage.oc3;
import defpackage.ov7;
import defpackage.pc;
import defpackage.pc3;
import defpackage.r5;
import defpackage.wia;
import ru.ok.messages.views.dialogs.ConfirmationDialog;

/* loaded from: classes2.dex */
public final class ConfirmationDialog extends DialogFragment {
    public boolean F1;

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() {
        int i;
        int i2;
        int i3;
        int i4;
        Bundle bundleU0 = U0();
        String string = bundleU0.getString("ru.ok.tamtam.extra.TITLE");
        CharSequence charSequence = bundleU0.getCharSequence("ru.ok.tamtam.extra.CONTENT");
        String string2 = bundleU0.getString("ru.ok.tamtam.extra.POSITIVE_TEXT");
        String string3 = bundleU0.getString("ru.ok.tamtam.extra.NEGATIVE_TEXT");
        if (TextUtils.isEmpty(string) && (i4 = bundleU0.getInt("ru.ok.tamtam.extra.TITLE_RES_ID")) != 0) {
            string = i0(i4);
        }
        if (TextUtils.isEmpty(charSequence) && (i3 = bundleU0.getInt("ru.ok.tamtam.extra.CONTENT_RES_ID")) != 0) {
            charSequence = i0(i3);
        }
        if (TextUtils.isEmpty(string2) && (i2 = bundleU0.getInt("ru.ok.tamtam.extra.POSITIVE_TEXT_RES_ID")) != 0) {
            string2 = i0(i2);
        }
        if (TextUtils.isEmpty(string3) && (i = bundleU0.getInt("ru.ok.tamtam.extra.NEGATIVE_TEXT_RES_ID")) != 0) {
            string3 = i0(i);
        }
        ov7 ov7VarE = new ov7(V0()).e(string);
        pc pcVar = ov7VarE.a;
        pcVar.f = charSequence;
        final int i5 = 0;
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener(this) { // from class: nc3
            public final /* synthetic */ ConfirmationDialog b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i6) {
                switch (i5) {
                    case 0:
                        ConfirmationDialog confirmationDialog = this.b;
                        Bundle bundle = confirmationDialog.Z;
                        Bundle bundle2 = bundle != null ? bundle.getBundle("ru.ok.tamtam.extra.DATA") : null;
                        confirmationDialog.g0().e0("ConfirmationDialog:request_key", jjd.j(new wia("POSITIVE", pc3.a)));
                        a aVarJ0 = confirmationDialog.j0(true);
                        if (aVarJ0 == 0) {
                            LayoutInflater.Factory factoryC0 = confirmationDialog.c0();
                            if (factoryC0 instanceof oc3) {
                                ((oc3) factoryC0).S(bundle2);
                            } else if (factoryC0 instanceof r5) {
                                Intent intent = new Intent();
                                intent.putExtra("ru.ok.tamtam.extra.DATA", bundle2);
                                ((r5) factoryC0).onActivityResult(confirmationDialog.k0(), -1, intent);
                            }
                        } else if (aVarJ0 instanceof oc3) {
                            ((oc3) aVarJ0).S(bundle2);
                        } else {
                            Intent intent2 = new Intent();
                            intent2.putExtra("ru.ok.tamtam.extra.DATA", bundle2);
                            aVarJ0.t0(confirmationDialog.k0(), -1, intent2);
                        }
                        confirmationDialog.F1 = true;
                        break;
                    default:
                        this.b.m1();
                        break;
                }
            }
        };
        pcVar.g = string2;
        pcVar.h = onClickListener;
        final int i6 = 1;
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener(this) { // from class: nc3
            public final /* synthetic */ ConfirmationDialog b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i62) {
                switch (i6) {
                    case 0:
                        ConfirmationDialog confirmationDialog = this.b;
                        Bundle bundle = confirmationDialog.Z;
                        Bundle bundle2 = bundle != null ? bundle.getBundle("ru.ok.tamtam.extra.DATA") : null;
                        confirmationDialog.g0().e0("ConfirmationDialog:request_key", jjd.j(new wia("POSITIVE", pc3.a)));
                        a aVarJ0 = confirmationDialog.j0(true);
                        if (aVarJ0 == 0) {
                            LayoutInflater.Factory factoryC0 = confirmationDialog.c0();
                            if (factoryC0 instanceof oc3) {
                                ((oc3) factoryC0).S(bundle2);
                            } else if (factoryC0 instanceof r5) {
                                Intent intent = new Intent();
                                intent.putExtra("ru.ok.tamtam.extra.DATA", bundle2);
                                ((r5) factoryC0).onActivityResult(confirmationDialog.k0(), -1, intent);
                            }
                        } else if (aVarJ0 instanceof oc3) {
                            ((oc3) aVarJ0).S(bundle2);
                        } else {
                            Intent intent2 = new Intent();
                            intent2.putExtra("ru.ok.tamtam.extra.DATA", bundle2);
                            aVarJ0.t0(confirmationDialog.k0(), -1, intent2);
                        }
                        confirmationDialog.F1 = true;
                        break;
                    default:
                        this.b.m1();
                        break;
                }
            }
        };
        pcVar.k = string3;
        pcVar.l = onClickListener2;
        return ov7VarE.create();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1() {
        if (this.F1) {
            return;
        }
        Bundle bundle = this.Z;
        Bundle bundle2 = bundle != null ? bundle.getBundle("ru.ok.tamtam.extra.DATA") : null;
        g0().e0("ConfirmationDialog:request_key", jjd.j(new wia("NEGATIVE", pc3.b)));
        a aVarJ0 = j0(true);
        if (aVarJ0 == 0) {
            LayoutInflater.Factory factoryC0 = c0();
            if (factoryC0 instanceof oc3) {
                ((oc3) factoryC0).getClass();
            } else if (factoryC0 instanceof r5) {
                Intent intent = new Intent();
                intent.putExtra("ru.ok.tamtam.extra.DATA", bundle2);
                ((r5) factoryC0).onActivityResult(k0(), 0, intent);
            }
        } else if (aVarJ0 instanceof oc3) {
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("ru.ok.tamtam.extra.DATA", bundle2);
            aVarJ0.t0(k0(), 0, intent2);
        }
        this.F1 = true;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m1();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        m1();
    }
}
