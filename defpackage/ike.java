package defpackage;

import javax.net.ssl.SSLException;

/* loaded from: classes2.dex */
public final /* synthetic */ class ike implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cle b;

    public /* synthetic */ ike(cle cleVar, int i) {
        this.a = i;
        this.b = cleVar;
    }

    @Override // defpackage.s16
    public final Object invoke() throws SSLException {
        switch (this.a) {
            case 0:
                Runnable delegatedTask = this.b.a.getDelegatedTask();
                if (delegatedTask != null) {
                    delegatedTask.run();
                    break;
                }
                break;
            case 1:
                this.b.a.beginHandshake();
                break;
            default:
                Runnable delegatedTask2 = this.b.a.getDelegatedTask();
                if (delegatedTask2 != null) {
                    delegatedTask2.run();
                    break;
                }
                break;
        }
        return jue.a;
    }
}
