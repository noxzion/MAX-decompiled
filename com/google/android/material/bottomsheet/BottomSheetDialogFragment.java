package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatDialogFragment;
import defpackage.dq0;
import defpackage.fq0;
import java.util.ArrayList;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerDialogFragment;

/* loaded from: classes.dex */
public class BottomSheetDialogFragment extends AppCompatDialogFragment {
    public boolean F1;

    @Override // androidx.fragment.app.DialogFragment
    public final void f1() throws Resources.NotFoundException {
        Dialog dialog = this.A1;
        if (dialog instanceof fq0) {
            fq0 fq0Var = (fq0) dialog;
            BottomSheetBehavior bottomSheetBehaviorH = fq0Var.h();
            if (bottomSheetBehaviorH.I && fq0Var.y0) {
                this.F1 = true;
                if (bottomSheetBehaviorH.L == 5) {
                    m1();
                    return;
                }
                Dialog dialog2 = this.A1;
                if (dialog2 instanceof fq0) {
                    fq0 fq0Var2 = (fq0) dialog2;
                    BottomSheetBehavior bottomSheetBehavior = fq0Var2.Y;
                    bottomSheetBehavior.W.remove(fq0Var2.F0);
                }
                dq0 dq0Var = new dq0(1, (ScheduledSendPickerDialogFragment) this);
                ArrayList arrayList = bottomSheetBehaviorH.W;
                if (!arrayList.contains(dq0Var)) {
                    arrayList.add(dq0Var);
                }
                bottomSheetBehaviorH.K(5);
                return;
            }
        }
        super.f1();
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog i1() {
        return new fq0(e0(), h1());
    }

    public final void m1() {
        if (this.F1) {
            super.f1();
        } else {
            g1(false, false);
        }
    }
}
