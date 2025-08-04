package defpackage;

import kotlin.coroutines.Continuation;
import one.me.android.OneMeApplication;

/* loaded from: classes.dex */
public final class oy9 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ OneMeApplication Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy9(OneMeApplication oneMeApplication, Continuation continuation) {
        super(2, continuation);
        this.Y = oneMeApplication;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((oy9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new oy9(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            t97 t97Var = mqc.a;
            ijb ijbVar = new ijb(nqc.a.getAccessor().d(f03.class));
            this.X = 1;
            String strM = js.m(ijbVar.a(), true);
            String strM2 = js.m(ijbVar.a(), false);
            ((i03) ijbVar.a()).i("app.chat.background.migrated", ud0.c.contains(strM) && ud0.b.contains(strM2));
            if (((i03) ijbVar.a()).g.getBoolean("app.chat.background.migrated", false)) {
                udd.q("SavedBackgroundThemeMigration", "Chat theme background already migrated.");
            } else {
                ijbVar.b(true);
                ijbVar.b(false);
                ((i03) ijbVar.a()).i("app.chat.background.migrated", true);
            }
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        t97 t97Var2 = mqc.a;
        f2b f2bVar = new f2b(0);
        this.X = 2;
        Object objU = xs7.U(((n3a) ((pae) ((t97) f2bVar.c).getValue())).b(), new e2b(f2bVar, this.Y, null), this);
        if (objU != pu3Var) {
            objU = jueVar;
        }
        return objU == pu3Var ? pu3Var : jueVar;
    }
}
