package androidx.appcompat.app;

import android.app.Dialog;
import androidx.fragment.app.DialogFragment;
import defpackage.fn;

/* loaded from: classes.dex */
public class AppCompatDialogFragment extends DialogFragment {
    @Override // androidx.fragment.app.DialogFragment
    public Dialog i1() {
        return new fn(e0(), h1());
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void k1(Dialog dialog, int i) {
        if (!(dialog instanceof fn)) {
            super.k1(dialog, i);
            return;
        }
        fn fnVar = (fn) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        fnVar.d().g(1);
    }
}
