package defpackage;

import kotlin.coroutines.Continuation;
import one.me.dialogs.share.media.ChatMediaDownloadBottomSheet;

/* loaded from: classes.dex */
public final class mb2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMediaDownloadBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb2(Continuation continuation, ChatMediaDownloadBottomSheet chatMediaDownloadBottomSheet) {
        super(2, continuation);
        this.Y = chatMediaDownloadBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        mb2 mb2Var = (mb2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        mb2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        mb2 mb2Var = new mb2(continuation, this.Y);
        mb2Var.X = obj;
        return mb2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ((d00) this.Y.D0.getValue()).setLevel(a24.X(((Number) this.X).floatValue() * 100));
        return jue.a;
    }
}
