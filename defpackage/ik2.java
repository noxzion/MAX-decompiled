package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class ik2 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ChatScreen b;

    public /* synthetic */ ik2(ChatScreen chatScreen, int i) {
        this.a = i;
        this.b = chatScreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v7, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.view.ViewGroup$MarginLayoutParams] */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        Activity activityD;
        MessageWriteWidget messageWriteWidgetC0;
        int i = 4;
        int i2 = 6;
        int i3 = 5;
        int i4 = 2;
        int i5 = 3;
        jue jueVar = jue.a;
        ChatScreen chatScreen = this.b;
        switch (this.a) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) obj;
                k77[] k77VarArr = ChatScreen.n1;
                viewGroup.setId(yob.chat__root_container);
                View view = new View(viewGroup.getContext());
                view.setId(j2a.a);
                view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                ek8.g(view, new sy6(5, new up0(5, 1, true)), null);
                viewGroup.addView(view);
                ik2 ik2Var = new ik2(chatScreen, i4);
                tl2 tl2Var = new tl2(viewGroup.getContext());
                tl2Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                ik2Var.invoke(tl2Var);
                viewGroup.addView(tl2Var);
                az1 az1Var = new az1(viewGroup.getContext());
                az1Var.setId(j2a.i);
                az1Var.setVisibility(8);
                az1Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                viewGroup.addView(az1Var);
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                k77[] k77VarArr2 = ChatScreen.n1;
                nx8 nx8VarD0 = chatScreen.D0();
                nx8VarD0.getClass();
                taf.o(nx8VarD0.w0, new fx8(iIntValue));
                break;
            case 2:
                ViewGroup viewGroup2 = (ViewGroup) obj;
                k77[] k77VarArr3 = ChatScreen.n1;
                ik2 ik2Var2 = new ik2(chatScreen, i5);
                LinearLayout linearLayout = new LinearLayout(viewGroup2.getContext());
                linearLayout.setId(j2a.h);
                linearLayout.setOrientation(1);
                linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                ik2Var2.invoke(linearLayout);
                viewGroup2.addView(linearLayout);
                az1 az1Var2 = new az1(viewGroup2.getContext());
                az1Var2.setId(j2a.p);
                az1Var2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                az1Var2.setVisibility(8);
                if (chatScreen.M0()) {
                    ek8.g(az1Var2, new sy6(0, new up0(4, 2, true), 1), null);
                }
                viewGroup2.addView(az1Var2);
                View az1Var3 = new az1(viewGroup2.getContext());
                az1Var3.setId(j2a.b);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 80;
                az1Var3.setLayoutParams(layoutParams);
                if (chatScreen.M0()) {
                    ek8.g(az1Var3, new sy6(0, new up0(4, 2, true), 1), null);
                }
                az1Var3.addOnLayoutChangeListener(new s41(i4, chatScreen));
                urd.B(new pf0(i5, (Continuation) , i5), az1Var3);
                viewGroup2.addView(az1Var3);
                View az1Var4 = new az1(viewGroup2.getContext());
                az1Var4.setId(j2a.n);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                layoutParams2.gravity = 80;
                layoutParams2.bottomMargin = a24.X(48 * dh4.c().getDisplayMetrics().density);
                az1Var4.setLayoutParams(layoutParams2);
                if (chatScreen.M0()) {
                    ek8.g(az1Var4, new sy6(0, new up0(4, 2, true), 1), null);
                }
                viewGroup2.addView(az1Var4);
                View az1Var5 = new az1(viewGroup2.getContext());
                az1Var5.setId(j2a.j);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams3.gravity = 80;
                az1Var5.setLayoutParams(layoutParams3);
                int i6 = e87.a;
                az1Var5.setTranslationY(e87.a(az1Var5.getContext()));
                if (chatScreen.M0()) {
                    ek8.g(az1Var5, new sy6(0, new up0(5, 1, true), 1), new ik2(chatScreen, i3));
                }
                viewGroup2.addView(az1Var5);
                ek8.g(viewGroup2, chatScreen.M0() ? sy6.c : new sy6(0, sy6.d.b), null);
                break;
            case 3:
                LinearLayout linearLayout2 = (LinearLayout) obj;
                k77[] k77VarArr4 = ChatScreen.n1;
                ik2 ik2Var3 = new ik2(chatScreen, i);
                FrameLayout frameLayout = new FrameLayout(linearLayout2.getContext());
                frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                ek8.h(frameLayout);
                frameLayout.setElevation(10.0f);
                urd.B(new ql2(3, null, 0), frameLayout);
                ik2Var3.invoke(frameLayout);
                linearLayout2.addView(frameLayout);
                az1 az1VarB = x87.b(linearLayout2.getContext());
                az1VarB.setId(j2a.l);
                az1VarB.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                urd.B(new ml2(3, null, 0), az1VarB);
                az1VarB.setElevation(10.0f);
                linearLayout2.addView(az1VarB);
                az1 az1Var6 = new az1(linearLayout2.getContext());
                az1Var6.setId(j2a.k);
                az1Var6.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
                if (chatScreen.M0()) {
                    ek8.g(az1Var6, new sy6(0, new up0(1, 2, true), 1), null);
                }
                linearLayout2.addView(az1Var6);
                break;
            case 4:
                ?? r15 = (ViewGroup) obj;
                k77[] k77VarArr5 = ChatScreen.n1;
                nea neaVar = new nea(r15.getContext(), 6);
                neaVar.setId(j2a.o);
                neaVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                neaVar.setForm(fea.c);
                neaVar.setTitle("");
                neaVar.setSubtitle("");
                neaVar.setLeftActions(new vda(new ik2(chatScreen, i2)));
                neaVar.setTitleClickListener(new gk2(chatScreen, 10));
                r15.addView(neaVar);
                raa raaVar = new raa(r15.getContext());
                raaVar.setId(j2a.m);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams4.setMarginEnd(a24.X(12 * dh4.c().getDisplayMetrics().density));
                layoutParams4.gravity = 8388629;
                raaVar.setLayoutParams(layoutParams4);
                raaVar.setShouldShowSearchIcon(false);
                raaVar.setListener(new pl2(chatScreen));
                raaVar.setSearchHint(d8.u(chatScreen.getContext(), chatScreen.L0().v() ? k2a.k : k2a.r));
                r15.addView(raaVar);
                break;
            case 5:
                z68 z68Var = chatScreen.X0;
                if (z68Var != null && z68Var.l && z68Var.g) {
                    int iC = z68Var.c();
                    View view2 = z68Var.b;
                    ViewGroup.LayoutParams layoutParams5 = view2.getLayoutParams();
                     = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : 0;
                    int i7 = iC + ( != 0 ? ((ViewGroup.MarginLayoutParams) ).bottomMargin : 0);
                    View view3 = z68Var.c;
                    if (view3.getPaddingBottom() != i7) {
                        z68Var.g = false;
                        AnimatorSet animatorSet = z68Var.i;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        view2.setTranslationY(0.0f);
                        view3.setPadding(view3.getPaddingLeft(), view3.getPaddingTop(), view3.getPaddingRight(), i7);
                        break;
                    }
                }
                break;
            default:
                k77[] k77VarArr6 = ChatScreen.n1;
                if (chatScreen.B0().v() == null) {
                    int i8 = e87.a;
                    if (e87.b(e87.c) && (messageWriteWidgetC0 = chatScreen.C0()) != null) {
                        messageWriteWidgetC0.m();
                    }
                    nn2 nn2VarL0 = chatScreen.L0();
                    MessageWriteWidget messageWriteWidgetC02 = chatScreen.C0();
                    nn2VarL0.z(messageWriteWidgetC02 != null ? messageWriteWidgetC02.p0().getText() : null, chatScreen.B0().w(), chatScreen.B0().u());
                    q65 q65Var = chatScreen.L0().b;
                    q65Var.a.f(q65Var);
                    h3c h3cVar = (h3c) chatScreen.N0.getValue();
                    if (!((Boolean) h3cVar.Y.getValue()).booleanValue()) {
                        ul2 ul2Var = ul2.c;
                        if (!ul2Var.P1().d() && (activityD = ((y3a) ul2Var.P1().a()).f().C().d()) != null) {
                            activityD.finish();
                            break;
                        }
                    } else {
                        taf.o(h3cVar.c, a3c.a);
                        break;
                    }
                } else {
                    chatScreen.N0(false);
                    break;
                }
                break;
        }
        return jueVar;
    }
}
