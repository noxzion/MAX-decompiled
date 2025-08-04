package defpackage;

import android.widget.CompoundButton;
import com.google.android.material.chip.Chip;
import ru.ok.messages.settings.FrgBaseSettings;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerDialogFragment;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerViewModel;

/* loaded from: classes2.dex */
public final /* synthetic */ class nw2 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nw2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (this.a) {
            case 0:
                ow2 ow2Var = (ow2) this.b;
                FrgBaseSettings frgBaseSettings = ow2Var.R0;
                if (frgBaseSettings != null) {
                    frgBaseSettings.v1(ow2Var.Q0.a, Boolean.valueOf(z));
                    break;
                }
                break;
            case 1:
                Chip chip = (Chip) this.b;
                hw7 hw7Var = chip.B0;
                if (hw7Var != null) {
                    lga lgaVar = (lga) ((lhd) hw7Var).b;
                    if (!z ? lgaVar.n(chip, lgaVar.b) : lgaVar.f(chip)) {
                        lgaVar.m();
                    }
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.A0;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z);
                    break;
                }
                break;
            case 2:
                ga7 ga7Var = (ga7) this.b;
                FrgBaseSettings frgBaseSettings2 = ga7Var.K0;
                if (frgBaseSettings2 != null) {
                    frgBaseSettings2.v1(ga7Var.P0.a, Integer.valueOf(z ? ((o2a) vl.b()).n().c.t() : 0));
                    break;
                }
                break;
            case 3:
                ScheduledSendPickerViewModel scheduledSendPickerViewModelO1 = ((ScheduledSendPickerDialogFragment) this.b).o1();
                scheduledSendPickerViewModelO1.o.o1(scheduledSendPickerViewModelO1, ScheduledSendPickerViewModel.p[0], Boolean.valueOf(z));
                break;
            default:
                if (z) {
                    ((n7d) this.b).callOnClick();
                    break;
                }
                break;
        }
    }
}
