package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class z4d extends l5e implements i26 {
    public final /* synthetic */ i5d X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4d(i5d i5dVar, Continuation continuation) {
        super(2, continuation);
        this.X = i5dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        z4d z4dVar = (z4d) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        z4dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new z4d(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        grd grdVar;
        Object value;
        wx3.H(obj);
        lg7 lg7VarC = hwf.c();
        k77[] k77VarArr = i5d.E0;
        i5d i5dVar = this.X;
        i5dVar.getClass();
        lg7VarC.add(new gtc(new hge(taa.r), 0, saa.y));
        lg7VarC.add(new htc(1, new hge(taa.p), 0, saa.o, new x6d(i5d.t(i5dVar.r().g.getInt("app.media.load.photo", 0), false), null)));
        lg7VarC.add(new htc(2, new hge(taa.l), 0, saa.l, new x6d(i5d.t(i5dVar.r().g.getInt("app.media.load.gif", 0), false), null)));
        lg7VarC.add(new htc(2, new hge(taa.i), 0, saa.k, new x6d(i5d.t(i5dVar.r().g.getInt("app.media.load.audio", 0), false), null)));
        lg7VarC.add(new htc(3, new hge(taa.o), 0, saa.n, new z6d(i5dVar.r().m(), true)));
        lg7VarC.add(new gtc(new hge(taa.s), 1, saa.z));
        lg7VarC.add(new htc(1, new hge(taa.v), 1, saa.p, new x6d(i5d.t(i5dVar.r().g.getInt("app.video.auto.play", 1), true), null)));
        t97 t97Var = i5dVar.o;
        vqc vqcVar = (vqc) ((xzc) ((rj) t97Var.getValue()).b.getValue());
        vqcVar.getClass();
        boolean zM = vqcVar.m(PmsKey.f17chatanimojienabled, false);
        lg7VarC.add(new htc(zM ? 2 : 3, new hge(taa.m), 1, saa.m, new z6d(((kp) i5dVar.r()).g.getBoolean("app.media.autoplay.gif", true), true)));
        if (zM) {
            lg7VarC.add(new htc(3, new hge(taa.h), 1, saa.j, new z6d(((rj) t97Var.getValue()).a(), true)));
        }
        lg7VarC.add(new gtc(new hge(taa.t), 2, saa.A));
        lg7VarC.add(new htc(4, new hge(taa.w), 2, saa.r, new x6d(new lge(i5dVar.r().p().a.a), null)));
        lg7VarC.add(new htc(4, new hge(taa.k), 3, saa.q, w6d.a));
        lg7 lg7VarA = hwf.a(lg7VarC);
        do {
            grdVar = i5dVar.X;
            value = grdVar.getValue();
        } while (!grdVar.b(value, lg7VarA));
        return jue.a;
    }
}
