package defpackage;

import android.os.Vibrator;

/* loaded from: classes.dex */
public final class a61 {
    public final t97 a;
    public final t97 b;

    public a61(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    public final void a() {
        udd.q("HandleSilenceMode", "try mute ringtones");
        cg1 cg1VarA = ((fdc) this.b.getValue()).a();
        if (cg1VarA.g == null && ((Vibrator) cg1VarA.e.getValue()) == null) {
            udd.q("RingtoneManagerTag", " mute already set");
        } else {
            udd.q("RingtoneManagerTag", " set mute");
            cg1VarA.c();
        }
    }
}
