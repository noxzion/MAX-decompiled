package defpackage;

import java.nio.channels.AsynchronousCloseException;
import java.nio.channels.CompletionHandler;

/* loaded from: classes2.dex */
public final class ju implements CompletionHandler {
    public static final ju b = new ju(0);
    public static final ju c = new ju(1);
    public final /* synthetic */ int a;

    public /* synthetic */ ju(int i) {
        this.a = i;
    }

    @Override // java.nio.channels.CompletionHandler
    public final void completed(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((yv1) obj2).resumeWith(obj);
                break;
            default:
                ((yv1) obj2).resumeWith(jue.a);
                break;
        }
    }

    @Override // java.nio.channels.CompletionHandler
    public final void failed(Throwable th, Object obj) {
        switch (this.a) {
            case 0:
                yv1 yv1Var = (yv1) obj;
                if (!(th instanceof AsynchronousCloseException) || !yv1Var.isCancelled()) {
                    yv1Var.resumeWith(new kcc(th));
                    break;
                }
                break;
            default:
                yv1 yv1Var2 = (yv1) obj;
                if (!(th instanceof AsynchronousCloseException) || !yv1Var2.isCancelled()) {
                    yv1Var2.resumeWith(new kcc(th));
                    break;
                }
                break;
        }
    }
}
