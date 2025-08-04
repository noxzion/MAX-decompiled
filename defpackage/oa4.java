package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class oa4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ xa4 b;
    public final /* synthetic */ jmd c;

    public /* synthetic */ oa4(xa4 xa4Var, jmd jmdVar, int i) {
        this.a = i;
        this.b = xa4Var;
        this.c = jmdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.a(this.c);
                break;
            case 1:
                xa4 xa4Var = this.b;
                ArrayList arrayList = xa4Var.b;
                jmd jmdVar = this.c;
                if (arrayList.contains(jmdVar)) {
                    c3d.a(jmdVar.a, jmdVar.c.Y0, xa4Var.a);
                    break;
                }
                break;
            default:
                xa4 xa4Var2 = this.b;
                ArrayList arrayList2 = xa4Var2.b;
                jmd jmdVar2 = this.c;
                arrayList2.remove(jmdVar2);
                xa4Var2.c.remove(jmdVar2);
                break;
        }
    }
}
