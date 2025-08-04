package one.me.calls.ui.ui.incoming;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.a01;
import defpackage.bh1;
import defpackage.c6;
import defpackage.ck5;
import defpackage.dk9;
import defpackage.ex9;
import defpackage.ez3;
import defpackage.iq1;
import defpackage.j71;
import defpackage.jrf;
import defpackage.k71;
import defpackage.k77;
import defpackage.khb;
import defpackage.kjd;
import defpackage.m7c;
import defpackage.mk9;
import defpackage.n0c;
import defpackage.or3;
import defpackage.p71;
import defpackage.qna;
import defpackage.r1a;
import defpackage.s;
import defpackage.so1;
import defpackage.t97;
import defpackage.uob;
import defpackage.x2;
import defpackage.z11;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0007B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lone/me/calls/ui/ui/incoming/CallIncomingScreen;", "Lone/me/sdk/arch/Widget;", "Ldk9;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "mk9", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class CallIncomingScreen extends Widget implements dk9 {
    public static final mk9 Z;
    public static final /* synthetic */ k77[] w0;
    public final t97 X;
    public final t97 Y;
    public final so1 a;
    public final t97 b;
    public final n0c c;
    public final t97 o;

    static {
        khb khbVar = new khb(CallIncomingScreen.class, "avatarView", "getAvatarView()Lone/me/calls/ui/view/CallUserLargeView;", 0);
        m7c.a.getClass();
        w0 = new k77[]{khbVar};
        Z = new mk9(7);
    }

    public CallIncomingScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = z11.a.c();
        this.b = createViewModelLazy(p71.class, new s(11, new x2(bundle, this, 8)));
        this.c = viewBinding(uob.call_incoming_avatar);
        this.o = ez3.O(3, new a01(11));
        this.X = bh1.a.getAccessor().d(iq1.class);
        this.Y = ez3.O(3, new c6(22, this));
    }

    public final p71 l0() {
        return (p71) this.b.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return new j71(this, getContext());
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 160 && qna.l((qna) this.o.getValue(), (jrf) this.Y.getValue(), strArr, iArr, qna.h, r1a.D, r1a.C)) {
            l0().q();
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        kjd.B(requireActivity(), true);
        ex9 ex9VarH = getRouter().h();
        if (ex9VarH != null) {
            ex9VarH.a(getViewLifecycleOwner(), new or3(this, 1));
        }
        ez3.N(new ck5(l0().y0, new k71(this, null), 5), getViewLifecycleScope());
    }
}
