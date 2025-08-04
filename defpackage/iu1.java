package defpackage;

import one.me.sdk.arch.Widget;

/* loaded from: classes2.dex */
public final class iu1 implements nc7 {
    public final /* synthetic */ int a;
    public final pc7 b;

    public iu1() {
        this.a = 0;
        pc7 pc7Var = new pc7(this);
        this.b = pc7Var;
        pc7Var.d(nb7.ON_CREATE);
    }

    @Override // defpackage.nc7
    public final pc7 R() {
        switch (this.a) {
        }
        return this.b;
    }

    public iu1(Widget widget) {
        this.a = 1;
        this.b = new pc7(this);
        widget.addLifecycleListener(new o63(1, this));
    }
}
