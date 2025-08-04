package ru.ok.android.externcalls.sdk;

import defpackage.of3;
import defpackage.pf3;

/* loaded from: classes2.dex */
public final /* synthetic */ class i implements of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pf3 b;

    public /* synthetic */ i(pf3 pf3Var, int i) {
        this.a = i;
        this.b = pf3Var;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        int i = this.a;
        pf3 pf3Var = this.b;
        Throwable th = (Throwable) obj;
        switch (i) {
            case 0:
                pf3Var.accept(th);
                break;
            case 1:
                pf3Var.accept(th);
                break;
            case 2:
                pf3Var.accept(th);
                break;
            default:
                pf3Var.accept(th);
                break;
        }
    }
}
