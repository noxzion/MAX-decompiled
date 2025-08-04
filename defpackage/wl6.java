package defpackage;

import one.me.sdk.transfer.exceptions.HttpErrorException;

/* loaded from: classes2.dex */
public final /* synthetic */ class wl6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ yl6 b;

    public /* synthetic */ wl6(yl6 yl6Var, int i) {
        this.a = i;
        this.b = yl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yl6 yl6Var = this.b;
        switch (this.a) {
            case 0:
                if (!yl6Var.Y.get()) {
                    udd.s("zl6", "onFileDownloadInterrupted", null);
                    yl6Var.X.onError(new HttpErrorException("url expired", null));
                    yl6Var.c(false);
                    break;
                }
                break;
            case 1:
                if (!yl6Var.Y.get()) {
                    udd.s("zl6", "onFileDownloadFailed", null);
                    yl6Var.X.onError(new HttpErrorException("onFileDownloadFailed", null));
                    yl6Var.c(false);
                    break;
                }
                break;
            default:
                if (!yl6Var.Y.get()) {
                    udd.s("zl6", "onFileDownloadInterrupted", null);
                    yl6Var.X.onError(new HttpErrorException("onFileDownloadInterrupted", null));
                    yl6Var.c(false);
                    break;
                }
                break;
        }
    }
}
