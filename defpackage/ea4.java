package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ea4 implements k9c {
    public final Context a;
    public final f94 b;

    public ea4(Context context) {
        this.a = context;
        this.b = new f94(context);
    }

    @Override // defpackage.k9c
    public final qi0[] a(Handler handler, h45 h45Var, h45 h45Var2, h45 h45Var3, h45 h45Var4) {
        ArrayList arrayList = new ArrayList();
        f94 f94Var = this.b;
        Context context = this.a;
        arrayList.add(new k38(context, f94Var, handler, h45Var));
        q44 q44Var = new q44();
        q44Var.d = context;
        q44Var.e = w20.c;
        q44Var.g = m54.c;
        q44Var.a = false;
        q44Var.b = false;
        oyb.k(!q44Var.c);
        q44Var.c = true;
        if (((it4) q44Var.f) == null) {
            k50[] k50VarArr = new k50[0];
            ggd ggdVar = new ggd();
            qld qldVar = new qld();
            it4 it4Var = new it4();
            k50[] k50VarArr2 = new k50[k50VarArr.length + 2];
            it4Var.a = k50VarArr2;
            System.arraycopy(k50VarArr, 0, k50VarArr2, 0, k50VarArr.length);
            it4Var.b = ggdVar;
            it4Var.c = qldVar;
            k50VarArr2[k50VarArr.length] = ggdVar;
            k50VarArr2[k50VarArr.length + 1] = qldVar;
            q44Var.f = it4Var;
        }
        if (((b2b) q44Var.h) == null) {
            q44Var.h = new b2b(14, context);
        }
        arrayList.add(new m28(this.a, this.b, handler, h45Var2, new c54(q44Var)));
        arrayList.add(new age(h45Var3, handler.getLooper()));
        arrayList.add(new m39(h45Var4, handler.getLooper()));
        arrayList.add(new pu1());
        arrayList.add(new qr6(hq6.y));
        return (qi0[]) arrayList.toArray(new qi0[0]);
    }
}
