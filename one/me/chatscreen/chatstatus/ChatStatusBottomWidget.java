package one.me.chatscreen.chatstatus;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.a24;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.hc9;
import defpackage.ik5;
import defpackage.inc;
import defpackage.j2a;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.nn2;
import defpackage.ob7;
import defpackage.ql2;
import defpackage.s0a;
import defpackage.t97;
import defpackage.u0a;
import defpackage.un2;
import defpackage.urd;
import defpackage.v0a;
import defpackage.wia;
import defpackage.wn2;
import defpackage.wx3;
import defpackage.x54;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lone/me/chatscreen/chatstatus/ChatStatusBottomWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "Lun2;", "chatStatus", "(Ljava/lang/String;Lun2;Lx54;)V", "chat-screen_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class ChatStatusBottomWidget extends Widget {
    public static final /* synthetic */ k77[] c = {new hc9(ChatStatusBottomWidget.class, "parentScopeId", "getParentScopeId-IluPPks()Ljava/lang/String;"), m4b.g(m7c.a, ChatStatusBottomWidget.class, "button", "getButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0)};
    public final t97 a;
    public final n0c b;

    public ChatStatusBottomWidget(String str, un2 un2Var, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str)), new wia("arg_key_chat_status", un2Var)));
    }

    public final nn2 l0() {
        return (nn2) this.a.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        urd.B(new ql2(3, null, 1), frameLayout);
        OneMeButton oneMeButton = new OneMeButton(frameLayout.getContext(), null);
        oneMeButton.setId(j2a.c);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setMode(u0a.c);
        oneMeButton.setAppearance(s0a.c);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        float f = 12;
        float f2 = 0;
        layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        oneMeButton.setLayoutParams(layoutParams);
        frameLayout.addView(oneMeButton);
        return frameLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        ez3.N(new ck5(wx3.e(new ik5(l0().e1, 2), getViewLifecycleOwner().R(), ob7.o), new wn2(null, this), 5), getViewLifecycleScope());
    }

    public ChatStatusBottomWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        jr jrVar = new jr(inc.class, Widget.ARG_SCOPE_ID);
        k77 k77Var = c[0];
        this.a = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, nn2.class, null);
        this.b = viewBinding(j2a.c);
    }
}
