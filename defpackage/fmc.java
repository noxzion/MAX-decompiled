package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerDialogFragment;

/* loaded from: classes2.dex */
public final class fmc extends l5e implements i26 {
    public /* synthetic */ boolean X;
    public final /* synthetic */ View Y;
    public final /* synthetic */ ScheduledSendPickerDialogFragment Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fmc(View view, ScheduledSendPickerDialogFragment scheduledSendPickerDialogFragment, Continuation continuation) {
        super(2, continuation);
        this.Y = view;
        this.Z = scheduledSendPickerDialogFragment;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((fmc) n(bool, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fmc fmcVar = new fmc(this.Y, this.Z, continuation);
        fmcVar.X = ((Boolean) obj).booleanValue();
        return fmcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean z = this.X;
        View view = this.Y;
        boolean z2 = view instanceof ViewGroup;
        jue jueVar = jue.a;
        if (!z2) {
            return jueVar;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        ire.b(viewGroup);
        p75 p75Var = new p75(z ? 2 : 1);
        ScheduledSendPickerDialogFragment scheduledSendPickerDialogFragment = this.Z;
        p75Var.c = ((o2a) ((k93) ((vl) ((ug) scheduledSendPickerDialogFragment.V0().getApplicationContext())).c.getValue())).c().a.i();
        ire.a(viewGroup, p75Var);
        dmc dmcVarN1 = scheduledSendPickerDialogFragment.n1();
        dmcVarN1.c().setAlpha(z ? 1.0f : 0.3f);
        dmcVarN1.c().setEnabled(z);
        dmc dmcVarN12 = scheduledSendPickerDialogFragment.n1();
        dmcVarN12.getClass();
        ((AppCompatTextView) dmcVarN12.w0.T0(dmcVarN12, dmc.x0[5])).setVisibility(z ^ true ? 0 : 8);
        return jueVar;
    }
}
