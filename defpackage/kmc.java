package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerViewModel;

/* loaded from: classes2.dex */
public final class kmc extends l5e implements i26 {
    public final /* synthetic */ ScheduledSendPickerViewModel X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kmc(ScheduledSendPickerViewModel scheduledSendPickerViewModel, Continuation continuation) {
        super(2, continuation);
        this.X = scheduledSendPickerViewModel;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kmc kmcVar = (kmc) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kmcVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new kmc(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ScheduledSendPickerViewModel scheduledSendPickerViewModel = this.X;
        scheduledSendPickerViewModel.g(ScheduledSendPickerViewModel.e(scheduledSendPickerViewModel));
        return jue.a;
    }
}
