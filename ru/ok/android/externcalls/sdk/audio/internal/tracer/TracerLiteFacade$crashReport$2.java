package ru.ok.android.externcalls.sdk.audio.internal.tracer;

import defpackage.b97;
import defpackage.s16;
import defpackage.tne;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ltne;", "invoke", "()Ltne;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class TracerLiteFacade$crashReport$2 extends b97 implements s16 {
    final /* synthetic */ TracerLiteFacade this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TracerLiteFacade$crashReport$2(TracerLiteFacade tracerLiteFacade) {
        super(0);
        this.this$0 = tracerLiteFacade;
    }

    @Override // defpackage.s16
    public final tne invoke() {
        return new tne(this.this$0.getTracerLite());
    }
}
