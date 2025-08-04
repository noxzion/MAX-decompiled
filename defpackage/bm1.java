package defpackage;

import ru.ok.android.externcalls.sdk.util.CallsThreadUtilsKt;

/* loaded from: classes.dex */
public final /* synthetic */ class bm1 implements agc, bid, iba {
    public final /* synthetic */ int a;
    public final /* synthetic */ s16 b;

    public /* synthetic */ bm1(int i, s16 s16Var) {
        this.a = i;
        this.b = s16Var;
    }

    @Override // defpackage.iba
    public void J(jba jbaVar) {
        switch (this.a) {
            case 3:
                s16 s16Var = this.b;
                if (s16Var != null) {
                    s16Var.invoke();
                    break;
                }
                break;
            default:
                if (jbaVar == jba.X || jbaVar == jba.b) {
                    this.b.invoke();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.agc
    public void b() {
        int i = this.a;
        s16 s16Var = this.b;
        switch (i) {
            case 0:
                s16Var.invoke();
                break;
            default:
                s16Var.invoke();
                break;
        }
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) {
        CallsThreadUtilsKt.executeOnIoThread$lambda$0(this.b, ihdVar);
    }
}
