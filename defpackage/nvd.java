package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.stickerssettings.stickersscreen.StickersScreen;

/* loaded from: classes2.dex */
public final class nvd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ StickersScreen Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nvd(Continuation continuation, StickersScreen stickersScreen, View view) {
        super(2, continuation);
        this.Y = stickersScreen;
        this.Z = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        nvd nvdVar = (nvd) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        nvdVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nvd nvdVar = new nvd(continuation, this.Y, this.Z);
        nvdVar.X = obj;
        return nvdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        StickersScreen stickersScreen = this.Y;
        mvd mvdVar = stickersScreen.a;
        mvd mvdVar2 = mvd.X;
        View view = this.Z;
        if (mvdVar == mvdVar2) {
            nl0 nl0Var = stickersScreen.Z;
            if (!nl0Var.a()) {
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    jjd.f(viewGroup, (View) nl0Var.getValue(), -1);
                }
                View view2 = (View) nl0Var.getValue();
                afa.a(view2, new p36(view2, 23, stickersScreen));
            }
        }
        stickersScreen.y0.E(list);
        boolean zIsEmpty = list.isEmpty();
        nl0 nl0Var2 = stickersScreen.Y;
        if (zIsEmpty) {
            ViewGroup viewGroup2 = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup2 != null) {
                jjd.f(viewGroup2, (View) nl0Var2.getValue(), -1);
            }
            if (nl0Var2.a()) {
                avd avdVar = (avd) nl0Var2.getValue();
                mvd mvdVar3 = mvd.c;
                mvd mvdVar4 = stickersScreen.a;
                avdVar.setTitle(mvdVar4 == mvdVar3 ? sca.c : sca.a);
                avdVar.setSubtitle(mvdVar4 == mvdVar3 ? Integer.valueOf(sca.b) : null);
                avdVar.setIcon(qca.b);
            }
            ((View) nl0Var2.getValue()).setVisibility(0);
            stickersScreen.l0().setVisibility(8);
            stickersScreen.m0().setRightActions(yda.a);
        } else {
            stickersScreen.l0().setVisibility(0);
            at7.z(nl0Var2);
            stickersScreen.m0().setRightActions(new cea(new h87(1, this.Y, StickersScreen.class, "showDropdownMenu", "showDropdownMenu(Landroid/view/View;)V", 0, 15)));
        }
        return jue.a;
    }
}
