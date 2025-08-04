package defpackage;

import android.graphics.drawable.Drawable;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ka2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ma2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka2(ma2 ma2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ma2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ka2 ka2Var = (ka2) n((pda) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ka2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ka2 ka2Var = new ka2(this.Y, continuation);
        ka2Var.X = obj;
        return ka2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        pda pdaVar = (pda) this.X;
        ma2 ma2Var = this.Y;
        if (ma2Var.i.a()) {
            r7e r7eVar = ma2Var.i;
            js.D((Drawable) r7eVar.getValue(), pdaVar.getIcon().i);
            ((Drawable) r7eVar.getValue()).invalidateSelf();
        }
        r7e r7eVar2 = ma2Var.j;
        if (r7eVar2.a()) {
            js.D((Drawable) r7eVar2.getValue(), pdaVar.getIcon().i);
            ((Drawable) r7eVar2.getValue()).invalidateSelf();
        }
        r7e r7eVar3 = ma2Var.k;
        if (r7eVar3.a()) {
            js.D((Drawable) r7eVar3.getValue(), pdaVar.getIcon().i);
            ((Drawable) r7eVar3.getValue()).invalidateSelf();
        }
        r7e r7eVar4 = ma2Var.l;
        if (r7eVar4.a()) {
            js.D((Drawable) r7eVar4.getValue(), pdaVar.getIcon().i);
            ((Drawable) r7eVar4.getValue()).invalidateSelf();
        }
        r7e r7eVar5 = ma2Var.m;
        if (r7eVar5.a()) {
            js.D((Drawable) r7eVar5.getValue(), pdaVar.getIcon().i);
            ((Drawable) r7eVar5.getValue()).invalidateSelf();
        }
        r7e r7eVar6 = ma2Var.n;
        if (r7eVar6.a()) {
            js.D((Drawable) r7eVar6.getValue(), pdaVar.getIcon().i);
            ((Drawable) r7eVar6.getValue()).invalidateSelf();
        }
        r7e r7eVar7 = ma2Var.o;
        if (r7eVar7.a()) {
            js.D((Drawable) r7eVar7.getValue(), pdaVar.getIcon().i);
            ((Drawable) r7eVar7.getValue()).invalidateSelf();
        }
        r7e r7eVar8 = ma2Var.p;
        if (r7eVar8.a()) {
            js.D((Drawable) r7eVar8.getValue(), pdaVar.getIcon().c);
            ((Drawable) r7eVar8.getValue()).invalidateSelf();
        }
        r7e r7eVar9 = ma2Var.q;
        if (r7eVar9.a()) {
            js.D((Drawable) r7eVar9.getValue(), pdaVar.getIcon().c);
            ((Drawable) r7eVar9.getValue()).invalidateSelf();
        }
        r7e r7eVar10 = ma2Var.r;
        if (r7eVar10.a()) {
            js.D((Drawable) r7eVar10.getValue(), pdaVar.getIcon().b);
            ((Drawable) r7eVar10.getValue()).invalidateSelf();
        }
        r7e r7eVar11 = ma2Var.s;
        if (r7eVar11.a()) {
            ((bi5) r7eVar11.getValue()).onThemeChanged(pdaVar);
        }
        return jue.a;
    }
}
