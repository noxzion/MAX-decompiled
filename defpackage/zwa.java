package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class zwa implements o3e {
    public final Context a;
    public final fr6 b;
    public final kv2 c;

    public zwa(Context context, duf dufVar) {
        ir6 ir6VarG = ir6.g();
        this.a = context;
        fr6 fr6VarF = ir6VarG.f();
        this.b = fr6VarF;
        kv2 kv2Var = (kv2) dufVar.b;
        if (kv2Var != null) {
            this.c = kv2Var;
        } else {
            this.c = new kv2();
        }
        kv2 kv2Var2 = this.c;
        Resources resources = context.getResources();
        bd4 bd4VarD = bd4.d();
        h54 h54VarA = ir6VarG.a();
        ir6VarG.b.v.getClass();
        if (aue.b == null) {
            aue.b = new aue(new Handler(Looper.getMainLooper()));
        }
        aue aueVar = aue.b;
        qe4 qe4Var = (qe4) fr6VarF.f;
        kv2Var2.a = resources;
        kv2Var2.b = bd4VarD;
        kv2Var2.c = h54VarA;
        kv2Var2.getClass();
        kv2Var2.o = aueVar;
        kv2Var2.X = qe4Var;
        kv2Var2.Y = (zy) dufVar.a;
        kv2Var2.Z = (o3e) dufVar.c;
    }

    @Override // defpackage.o3e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ywa get() {
        ywa ywaVar = new ywa(this.a, this.c, this.b, null, null);
        ywaVar.r = null;
        return ywaVar;
    }
}
