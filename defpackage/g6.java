package defpackage;

import ru.ok.messages.media.mediabar.ActLocalMedias;

/* loaded from: classes2.dex */
public final class g6 implements qf3 {
    public final /* synthetic */ ActLocalMedias a;

    public g6(ActLocalMedias actLocalMedias) {
        this.a = actLocalMedias;
    }

    @Override // defpackage.qf3
    public final void accept(Object obj) {
        qjb qjbVar = (qjb) obj;
        vd9 vd9Var = this.a.m1;
        vd9Var.getClass();
        udd.p("vd9", "onQualitySelected: %s", qjbVar.toString());
        l10 l10VarA = vd9Var.x0.a();
        l10VarA.a = qjbVar;
        vd9Var.x0 = new f3f(l10VarA);
        vd9Var.e2();
        vd9Var.f2(new pt1(1, qjbVar));
        vd9Var.f2(new od9(vd9Var, 4));
        vd9Var.z0.g("VIDEO_UPLOAD_QUALITY_SELECTED", vd9Var.x0.a.name());
    }
}
