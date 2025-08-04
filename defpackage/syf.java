package defpackage;

import com.my.tracker.obfuscated.t;

/* loaded from: classes.dex */
public final /* synthetic */ class syf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ t b;

    public /* synthetic */ syf(t tVar, int i) {
        this.a = i;
        this.b = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        t tVar = this.b;
        switch (i) {
            case 0:
                tVar.f();
                break;
            default:
                tVar.e();
                break;
        }
    }
}
