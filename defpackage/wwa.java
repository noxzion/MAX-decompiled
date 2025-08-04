package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.messages.services.PipWorker;

/* loaded from: classes2.dex */
public final class wwa extends er3 {
    public PipWorker X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ PipWorker Z;
    public PipWorker o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wwa(PipWorker pipWorker, Continuation continuation) {
        super(continuation);
        this.Z = pipWorker;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.doWork(this);
    }
}
