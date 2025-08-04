package kotlinx.coroutines.android;

import defpackage.e0;
import defpackage.hu3;
import defpackage.ku3;
import defpackage.zl3;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lkotlinx/coroutines/android/AndroidExceptionPreHandler;", "Le0;", "Lku3;", "<init>", "()V", "Lhu3;", "context", "", "exception", "Ljue;", "g", "(Lhu3;Ljava/lang/Throwable;)V", "", "_preHandler", "Ljava/lang/Object;", "kotlinx-coroutines-android"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class AndroidExceptionPreHandler extends e0 implements ku3 {
    private volatile Object _preHandler;

    public AndroidExceptionPreHandler() {
        super(zl3.b);
        this._preHandler = this;
    }

    @Override // defpackage.ku3
    public void g(hu3 context, Throwable exception) {
    }
}
