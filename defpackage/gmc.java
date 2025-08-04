package defpackage;

import android.content.res.Resources;
import android.os.Parcelable;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerDialogFragment;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerViewModel;

/* loaded from: classes2.dex */
public final class gmc extends l5e implements i26 {
    public final /* synthetic */ ScheduledSendPickerDialogFragment X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gmc(ScheduledSendPickerDialogFragment scheduledSendPickerDialogFragment, Continuation continuation) {
        super(2, continuation);
        this.X = scheduledSendPickerDialogFragment;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gmc) n((pg9) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gmc(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Resources.NotFoundException {
        wx3.H(obj);
        ScheduledSendPickerDialogFragment scheduledSendPickerDialogFragment = this.X;
        k04 k04Var = (k04) scheduledSendPickerDialogFragment.o1().f.a.getValue();
        jue jueVar = jue.a;
        if (k04Var == null) {
            return jueVar;
        }
        lmc lmcVar = scheduledSendPickerDialogFragment.o1().o;
        k77 k77Var = ScheduledSendPickerViewModel.p[0];
        scheduledSendPickerDialogFragment.p1(new amc(k04Var, ((Boolean) lmcVar.b).booleanValue(), (Parcelable) scheduledSendPickerDialogFragment.J1.getValue()));
        scheduledSendPickerDialogFragment.f1();
        return jueVar;
    }
}
