package defpackage;

import kotlin.coroutines.Continuation;
import one.me.devmenu.DevMenuScreen;

/* loaded from: classes.dex */
public final class nf4 implements pj5 {
    public final /* synthetic */ pj5 a;
    public final /* synthetic */ DevMenuScreen b;
    public final /* synthetic */ int c;

    public nf4(zqd zqdVar, DevMenuScreen devMenuScreen, int i) {
        this.a = zqdVar;
        this.b = devMenuScreen;
        this.c = i;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        Object objC = this.a.c(new h42(rj5Var, this.b, this.c), continuation);
        return objC == pu3.a ? objC : jue.a;
    }
}
