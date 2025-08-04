package defpackage;

import android.content.Context;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerDialogFragment;
import ru.ok.utils.widgets.LongRoundedTitleSubtitleButton;

/* loaded from: classes2.dex */
public final class hmc extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ScheduledSendPickerDialogFragment Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hmc(ScheduledSendPickerDialogFragment scheduledSendPickerDialogFragment, Continuation continuation) {
        super(2, continuation);
        this.Y = scheduledSendPickerDialogFragment;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hmc hmcVar = (hmc) n((k04) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hmcVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hmc hmcVar = new hmc(this.Y, continuation);
        hmcVar.X = obj;
        return hmcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k04 k04Var = (k04) this.X;
        ScheduledSendPickerDialogFragment scheduledSendPickerDialogFragment = this.Y;
        LongRoundedTitleSubtitleButton longRoundedTitleSubtitleButtonC = scheduledSendPickerDialogFragment.n1().c();
        Context contextV0 = scheduledSendPickerDialogFragment.V0();
        k04Var.getClass();
        longRoundedTitleSubtitleButtonC.setSubtitle(contextV0.getString(whc.r, k04Var.a.X, k04Var.b + ":" + k04Var.c));
        return jue.a;
    }
}
