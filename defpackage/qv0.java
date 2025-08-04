package defpackage;

import java.util.ArrayList;
import ru.ok.messages.views.fragments.base.FrgBase;

/* loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements of3, j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ uv0 b;

    public /* synthetic */ qv0(uv0 uv0Var, int i) {
        this.a = i;
        this.b = uv0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 0:
                uv0 uv0Var = this.b;
                uv0Var.getClass();
                udd.n("uv0", "onViewCreated: finished");
                uv0Var.h.l(((sv0) obj).b);
                return;
            case 1:
            default:
                uv0 uv0Var2 = this.b;
                synchronized (uv0Var2) {
                    uv0Var2.j = null;
                }
                return;
            case 2:
                uv0 uv0Var3 = this.b;
                uv0Var3.getClass();
                udd.n("uv0", "onClearCacheTypesPicked: success");
                tv0 tv0Var = uv0Var3.h;
                ((FrgBase) tv0Var).k1();
                tv0Var.J();
                tv0Var.l(((sv0) obj).b);
                return;
            case 3:
                uv0 uv0Var4 = this.b;
                uv0Var4.getClass();
                udd.s("uv0", "onClearCacheTypesPicked: failed", (Throwable) obj);
                tv0 tv0Var2 = uv0Var4.h;
                ((FrgBase) tv0Var2).k1();
                tv0Var2.L();
                return;
            case 4:
                sv0 sv0Var = (sv0) obj;
                uv0 uv0Var5 = this.b;
                uv0Var5.getClass();
                udd.q("uv0", "onClearCacheClicked: finished");
                tv0 tv0Var3 = uv0Var5.h;
                ((FrgBase) tv0Var3).k1();
                tv0Var3.l(sv0Var.b);
                tv0Var3.e((ArrayList) sv0Var.c);
                return;
            case 5:
                uv0 uv0Var6 = this.b;
                uv0Var6.getClass();
                udd.s("uv0", "onClearCacheClicked: failed", (Throwable) obj);
                tv0 tv0Var4 = uv0Var6.h;
                ((FrgBase) tv0Var4).k1();
                tv0Var4.L();
                return;
            case 6:
                uv0 uv0Var7 = this.b;
                sv0 sv0Var2 = (sv0) obj;
                synchronized (uv0Var7) {
                    uv0Var7.k = sv0Var2;
                }
                return;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        ms9 ms9VarC;
        uv0 uv0Var = this.b;
        synchronized (uv0Var) {
            uv0Var.j = null;
            ms9VarC = uv0Var.c();
        }
        return ms9VarC;
    }
}
