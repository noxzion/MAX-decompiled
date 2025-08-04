package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class tga extends l5e implements i26 {
    public final /* synthetic */ uga X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tga(uga ugaVar, Continuation continuation) {
        super(2, continuation);
        this.X = ugaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        tga tgaVar = (tga) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        tgaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new tga(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = uga.w0;
        uga ugaVar = this.X;
        boolean z = !((kp) ((ip) ugaVar.c.getValue())).g.getBoolean("app.notification.show.new.users", true);
        ((kp) ((ip) ugaVar.c.getValue())).i("app.notification.show.new.users", z);
        pk pkVar = (pk) ugaVar.b.getValue();
        eze ezeVar = new eze();
        ezeVar.a = Boolean.valueOf(z);
        pkVar.a(new gze(ezeVar));
        ugaVar.X.setValue(ugaVar.q());
        return jue.a;
    }
}
