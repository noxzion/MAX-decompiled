package one.me.calls.ui.ui.pip;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.cf1;
import defpackage.ck5;
import defpackage.dk9;
import defpackage.ez3;
import defpackage.f5f;
import defpackage.k77;
import defpackage.khb;
import defpackage.m7c;
import defpackage.nl0;
import defpackage.nwa;
import defpackage.o1a;
import defpackage.oed;
import defpackage.qga;
import defpackage.t97;
import defpackage.twa;
import defpackage.uwa;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lone/me/calls/ui/ui/pip/PipScreen;", "Lone/me/sdk/arch/Widget;", "Ldk9;", "<init>", "()V", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class PipScreen extends Widget implements dk9 {
    public static final /* synthetic */ k77[] o;
    public final nl0 a;
    public final t97 b;
    public final t97 c;

    static {
        khb khbVar = new khb(PipScreen.class, "fakePipView", "getFakePipView()Lone/me/calls/ui/view/pip/CallPipView;", 0);
        m7c.a.getClass();
        o = new k77[]{khbVar};
    }

    public PipScreen() {
        super(null, 0, 3, null);
        this.a = binding(new twa(this, 0));
        this.b = ez3.O(3, new twa(this, 1));
        this.c = ez3.O(3, new qga(18));
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ((oed) this.c.getValue()).getClass();
        oed.a();
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(o1a.p0);
        k77 k77Var = o[0];
        frameLayout.addView((cf1) this.a.getValue());
        frameLayout.setBackgroundColor(0);
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroy() {
        super.onDestroy();
        nwa nwaVar = (nwa) this.b.getValue();
        nwaVar.a.c(nwaVar);
        nwaVar.c = null;
        ((f5f) nwaVar.Y.getValue()).b();
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        t97 t97Var = this.b;
        nwa nwaVar = (nwa) t97Var.getValue();
        k77 k77Var = o[0];
        nwaVar.c = (cf1) this.a.getValue();
        ez3.N(new ck5(((nwa) t97Var.getValue()).X, new uwa(this, null), 5), getViewLifecycleScope());
    }
}
